package com.mecatrack.api.proyecto.modules.alumnos.application;

import com.mecatrack.api.proyecto.modules.alumnos.domain.model.AlumnoResumen;
import com.mecatrack.api.proyecto.modules.alumnos.infrastructure.persistence.AlumnoRepository;
import com.mecatrack.api.proyecto.modules.alumnos.infrastructure.rest.dto.AlumnoResumenResponse;
import com.mecatrack.api.proyecto.modules.alumnos.infrastructure.rest.dto.UpdateCalificacionesRequest;
import com.mecatrack.api.proyecto.modules.alumnos.infrastructure.rest.mapper.AlumnoMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
public class UpdateCalificacionesAlumnoUseCase {

    private final AlumnoRepository repository;
    private final AlumnoMapper mapper;

    public UpdateCalificacionesAlumnoUseCase(AlumnoRepository repository, AlumnoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public AlumnoResumenResponse execute(Integer idInscripcion, UpdateCalificacionesRequest req) {
        List<BigDecimal> unidades = List.of(req.unidad1(), req.unidad2(), req.unidad3());
        BigDecimal promedio = unidades.stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .divide(BigDecimal.valueOf(3), 2, RoundingMode.HALF_UP);

        int reprobadas = (int) unidades.stream()
                .filter(u -> u.compareTo(BigDecimal.valueOf(70)) < 0)
                .count();

        String riesgo;
        if (reprobadas >= 2 || promedio.compareTo(BigDecimal.valueOf(70)) < 0 || req.asistenciaPorcentaje().compareTo(BigDecimal.valueOf(75)) < 0) {
            riesgo = "Alto";
        } else if (reprobadas == 1 || req.asistenciaPorcentaje().compareTo(BigDecimal.valueOf(80)) < 0 || promedio.compareTo(BigDecimal.valueOf(80)) < 0) {
            riesgo = "Medio";
        } else {
            riesgo = "Bajo";
        }

        AlumnoResumen actualizado = repository.updateCalificaciones(
                idInscripcion,
                unidades,
                req.asistenciaPorcentaje(),
                promedio,
                reprobadas,
                riesgo
        ).orElseThrow(() -> new IllegalArgumentException("Inscripción no encontrada con ID: " + idInscripcion));

        return mapper.toResumenResponse(actualizado);
    }
}
