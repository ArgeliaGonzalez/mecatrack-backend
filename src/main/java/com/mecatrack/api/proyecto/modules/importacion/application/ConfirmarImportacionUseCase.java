package com.mecatrack.api.proyecto.modules.importacion.application;

import com.mecatrack.api.proyecto.modules.importacion.domain.model.FilaImportacionAlumno;
import com.mecatrack.api.proyecto.modules.importacion.domain.model.ImportacionRegistro;
import com.mecatrack.api.proyecto.modules.importacion.infrastructure.persistence.ImportacionRepository;
import com.mecatrack.api.proyecto.modules.importacion.infrastructure.rest.dto.ConfirmarImportacionRequest;
import com.mecatrack.api.proyecto.modules.importacion.infrastructure.rest.dto.ImportacionResponse;
import com.mecatrack.api.proyecto.modules.importacion.infrastructure.rest.mapper.ImportacionMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
public class ConfirmarImportacionUseCase {

    private final ImportacionRepository repository;
    private final ImportacionMapper mapper;

    public ConfirmarImportacionUseCase(ImportacionRepository repository, ImportacionMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public ImportacionResponse execute(ConfirmarImportacionRequest req) {
        String formato = req.formatoArchivo().trim().toUpperCase();
        if (!"XLSX".equals(formato) && !"CSV".equals(formato)) {
            throw new IllegalArgumentException("Formato no válido. Use XLSX o CSV.");
        }

        int procesados = 0;
        for (var filaReq : req.filas()) {
            FilaImportacionAlumno fila = mapper.toFilaDomain(filaReq);
            List<BigDecimal> unidades = Arrays.asList(
                    fila.getUnidad1(),
                    fila.getUnidad2(),
                    fila.getUnidad3(),
                    fila.getUnidad4(),
                    fila.getUnidad5(),
                    fila.getUnidad6()
            );

            List<BigDecimal> capturadas = unidades.stream()
                    .filter(Objects::nonNull)
                    .toList();

            BigDecimal promedio = capturadas.isEmpty()
                    ? BigDecimal.ZERO
                    : capturadas.stream()
                    .reduce(BigDecimal.ZERO, BigDecimal::add)
                    .divide(BigDecimal.valueOf(capturadas.size()), 2, RoundingMode.HALF_UP);

            int reprobadas = (int) capturadas.stream()
                    .filter(u -> u.compareTo(BigDecimal.valueOf(70)) < 0)
                    .count();

            String riesgo = calcularRiesgo(promedio, fila.getAsistenciaPorcentaje(), reprobadas);
            repository.upsertAlumnoCalificaciones(req.idMateriaGrupo(), fila, promedio, reprobadas, riesgo);
            procesados++;
        }

        ImportacionRegistro registro = repository.saveBitacora(
                req.idUsuario(),
                req.idMateriaGrupo(),
                req.nombreArchivo(),
                formato,
                "Confirmada",
                procesados
        );

        return mapper.toResponse(registro);
    }

    private String calcularRiesgo(BigDecimal promedio, BigDecimal asistencia, int reprobadas) {
        BigDecimal promSafe = promedio != null ? promedio : BigDecimal.ZERO;
        BigDecimal asistSafe = asistencia != null ? asistencia : BigDecimal.ZERO;

        if (reprobadas >= 2 || promSafe.compareTo(BigDecimal.valueOf(70)) < 0 || asistSafe.compareTo(BigDecimal.valueOf(75)) < 0) {
            return "Alto";
        }
        if (reprobadas == 1 || asistSafe.compareTo(BigDecimal.valueOf(80)) < 0 || promSafe.compareTo(BigDecimal.valueOf(80)) < 0) {
            return "Medio";
        }
        return "Bajo";
    }
}