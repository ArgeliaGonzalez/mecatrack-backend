package com.mecatrack.api.proyecto.modules.importacion.domain.model;

import java.math.BigDecimal;

public class FilaImportacionAlumno {
    private String matricula;
    private String nombreCompleto;
    private BigDecimal unidad1;
    private BigDecimal unidad2;
    private BigDecimal unidad3;
    private BigDecimal asistenciaPorcentaje;

    public FilaImportacionAlumno(
            String matricula,
            String nombreCompleto,
            BigDecimal unidad1,
            BigDecimal unidad2,
            BigDecimal unidad3,
            BigDecimal asistenciaPorcentaje
    ) {
        this.matricula = matricula;
        this.nombreCompleto = nombreCompleto;
        this.unidad1 = unidad1;
        this.unidad2 = unidad2;
        this.unidad3 = unidad3;
        this.asistenciaPorcentaje = asistenciaPorcentaje;
    }

    public String getMatricula() { return matricula; }
    public String getNombreCompleto() { return nombreCompleto; }
    public BigDecimal getUnidad1() { return unidad1; }
    public BigDecimal getUnidad2() { return unidad2; }
    public BigDecimal getUnidad3() { return unidad3; }
    public BigDecimal getAsistenciaPorcentaje() { return asistenciaPorcentaje; }
}