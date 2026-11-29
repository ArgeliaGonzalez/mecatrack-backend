package com.mecatrack.api.proyecto.modules.alumnos.infrastructure.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record AddAlumnoManualRequest(
        @NotBlank String matricula,
        @NotBlank String nombreCompleto,
        @NotNull Integer idMateriaGrupo,
        @NotNull BigDecimal unidad1,
        @NotNull BigDecimal unidad2,
        @NotNull BigDecimal unidad3,
        @NotNull BigDecimal asistenciaPorcentaje
) {}
