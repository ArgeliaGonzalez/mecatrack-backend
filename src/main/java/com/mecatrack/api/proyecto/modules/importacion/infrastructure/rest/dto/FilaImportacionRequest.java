package com.mecatrack.api.proyecto.modules.importacion.infrastructure.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record FilaImportacionRequest(
        @NotBlank String matricula,
        @NotBlank String nombreCompleto,
        @NotNull BigDecimal unidad1,
        @NotNull BigDecimal unidad2,
        @NotNull BigDecimal unidad3,
        @NotNull BigDecimal asistenciaPorcentaje
) {}
