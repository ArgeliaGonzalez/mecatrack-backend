package com.mecatrack.api.proyecto.modules.alumnos.domain.model;

import java.math.BigDecimal;
import java.util.List;

public class AlumnoFicha {
    private Integer idInscripcion;
    private Integer idAlumno;
    private String matricula;
    private String nombreCompleto;
    private String carrera;
    private String grupoSemestre;
    private String periodoNombre;
    private String nivelRiesgo;
    private BigDecimal promedioGeneral;
    private BigDecimal asistenciaPorcentaje;
    private int totalAsistencias;
    private int totalAusencias;
    private String recomendacionIntervencion;
    private List<TrayectoriaSemestre> trayectoria;

    public AlumnoFicha(
            Integer idInscripcion,
            Integer idAlumno,
            String matricula,
            String nombreCompleto,
            String carrera,
            String grupoSemestre,
            String periodoNombre,
            String nivelRiesgo,
            BigDecimal promedioGeneral,
            BigDecimal asistenciaPorcentaje,
            int totalAsistencias,
            int totalAusencias,
            String recomendacionIntervencion,
            List<TrayectoriaSemestre> trayectoria
    ) {
        this.idInscripcion = idInscripcion;
        this.idAlumno = idAlumno;
        this.matricula = matricula;
        this.nombreCompleto = nombreCompleto;
        this.carrera = carrera;
        this.grupoSemestre = grupoSemestre;
        this.periodoNombre = periodoNombre;
        this.nivelRiesgo = nivelRiesgo;
        this.promedioGeneral = promedioGeneral;
        this.asistenciaPorcentaje = asistenciaPorcentaje;
        this.totalAsistencias = totalAsistencias;
        this.totalAusencias = totalAusencias;
        this.recomendacionIntervencion = recomendacionIntervencion;
        this.trayectoria = trayectoria;
    }

    public Integer getIdInscripcion() { return idInscripcion; }
    public Integer getIdAlumno() { return idAlumno; }
    public String getMatricula() { return matricula; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getCarrera() { return carrera; }
    public String getGrupoSemestre() { return grupoSemestre; }
    public String getPeriodoNombre() { return periodoNombre; }
    public String getNivelRiesgo() { return nivelRiesgo; }
    public BigDecimal getPromedioGeneral() { return promedioGeneral; }
    public BigDecimal getAsistenciaPorcentaje() { return asistenciaPorcentaje; }
    public int getTotalAsistencias() { return totalAsistencias; }
    public int getTotalAusencias() { return totalAusencias; }
    public String getRecomendacionIntervencion() { return recomendacionIntervencion; }
    public List<TrayectoriaSemestre> getTrayectoria() { return trayectoria; }
}
