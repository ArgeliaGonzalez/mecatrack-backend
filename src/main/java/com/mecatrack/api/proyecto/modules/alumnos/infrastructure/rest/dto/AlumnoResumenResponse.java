package com.mecatrack.api.proyecto.modules.alumnos.infrastructure.rest.dto;

import java.math.BigDecimal;

public record AlumnoResumenResponse(
        Integer idInscripcion,
        Integer idAlumno,
        String matricula,
        String nombreCompleto,
        String grupoSemestre,
        BigDecimal asistenciaPorcentaje,
        BigDecimal promedioParcial,
        int unidadesReprobadas,
        String nivelRiesgo
) {}