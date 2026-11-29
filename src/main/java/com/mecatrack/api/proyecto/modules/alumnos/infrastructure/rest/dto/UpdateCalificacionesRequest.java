package com.mecatrack.api.proyecto.modules.alumnos.infrastructure.rest.dto;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record UpdateCalificacionesRequest(
        @NotNull BigDecimal unidad1,
        @NotNull BigDecimal unidad2,
        @NotNull BigDecimal unidad3,
        @NotNull BigDecimal asistenciaPorcentaje
) {}