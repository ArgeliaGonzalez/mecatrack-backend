package com.mecatrack.api.proyecto.modules.alumnos.domain.model;

import java.math.BigDecimal;

public class AlumnoResumen {
    private Integer idInscripcion;
    private Integer idAlumno;
    private String matricula;
    private String nombreCompleto;
    private String grupoSemestre;
    private BigDecimal asistenciaPorcentaje;
    private BigDecimal promedioParcial;
    private int unidadesReprobadas;
    private String nivelRiesgo;

    public AlumnoResumen(
            Integer idInscripcion,
            Integer idAlumno,
            String matricula,
            String nombreCompleto,
            String grupoSemestre,
            BigDecimal asistenciaPorcentaje,
            BigDecimal promedioParcial,
            int unidadesReprobadas,
            String nivelRiesgo
    ) {
        this.idInscripcion = idInscripcion;
        this.idAlumno = idAlumno;
        this.matricula = matricula;
        this.nombreCompleto = nombreCompleto;
        this.grupoSemestre = grupoSemestre;
        this.asistenciaPorcentaje = asistenciaPorcentaje;
        this.promedioParcial = promedioParcial;
        this.unidadesReprobadas = unidadesReprobadas;
        this.nivelRiesgo = nivelRiesgo;
    }

    public Integer getIdInscripcion() { return idInscripcion; }
    public Integer getIdAlumno() { return idAlumno; }
    public String getMatricula() { return matricula; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getGrupoSemestre() { return grupoSemestre; }
    public BigDecimal getAsistenciaPorcentaje() { return asistenciaPorcentaje; }
    public BigDecimal getPromedioParcial() { return promedioParcial; }
    public int getUnidadesReprobadas() { return unidadesReprobadas; }
    public String getNivelRiesgo() { return nivelRiesgo; }
}
