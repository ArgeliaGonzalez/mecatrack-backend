package com.mecatrack.api.proyecto.modules.alumnos.application;

import com.mecatrack.api.proyecto.modules.alumnos.domain.model.AlumnoResumen;
import com.mecatrack.api.proyecto.modules.alumnos.infrastructure.persistence.AlumnoRepository;
import com.mecatrack.api.proyecto.modules.alumnos.infrastructure.rest.dto.AddAlumnoManualRequest;
import com.mecatrack.api.proyecto.modules.alumnos.infrastructure.rest.dto.AlumnoResumenResponse;
import com.mecatrack.api.proyecto.modules.alumnos.infrastructure.rest.mapper.AlumnoMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class AddAlumnoManualUseCase {

    private final AlumnoRepository repository;
    private final AlumnoMapper mapper;

    public AddAlumnoManualUseCase(AlumnoRepository repository, AlumnoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public AlumnoResumenResponse execute(AddAlumnoManualRequest req) {
        List<BigDecimal> unidades = List.of(req.unidad1(), req.unidad2(), req.unidad3());
        BigDecimal promedio = unidades.stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(3), 2, RoundingMode.HALF_UP);

        int reprobadas = (int) unidades.stream()
                .filter(u -> u.compareTo(BigDecimal.valueOf(70)) < 0)
                .count();

        String riesgo = calcularRiesgo(promedio, req.asistenciaPorcentaje(), reprobadas);

        AlumnoResumen guardado = repository.insertManual(
                req.matricula(),
                req.nombreCompleto(),
                req.idMateriaGrupo(),
                unidades,
                req.asistenciaPorcentaje(),
                promedio,
                reprobadas,
                riesgo
        );
        return mapper.toResumenResponse(guardado);
    }

    private String calcularRiesgo(BigDecimal promedio, BigDecimal asistencia, int reprobadas) {
        if (reprobadas >= 2 || promedio.compareTo(BigDecimal.valueOf(70)) < 0 || asistencia.compareTo(BigDecimal.valueOf(75)) < 0) {
            return "Alto";
        }
        if (reprobadas == 1 || asistencia.compareTo(BigDecimal.valueOf(80)) < 0 || promedio.compareTo(BigDecimal.valueOf(80)) < 0) {
            return "Medio";
        }
        return "Bajo";
    }
}
