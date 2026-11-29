package com.mecatrack.api.proyecto.modules.riesgos.infrastructure.rest.dto;

import java.math.BigDecimal;

public record AlumnoAtencionResponse(
        Integer idInscripcion,
        Integer idAlumno,
        String matricula,
        String nombreCompleto,
        String grupoSemestre,
        String nivelRiesgo,
        BigDecimal promedio,
        BigDecimal asistenciaPorcentaje,
        int unidadesReprobadas
) {}