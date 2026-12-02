IF DB_ID('MecaTrackDB') IS NULL
CREATE DATABASE MecaTrackDB;
GO

USE MecaTrackDB;
GO

-- =============================================
-- 1. USUARIOS / DOCENTES
-- =============================================
CREATE TABLE Usuarios (
    IdUsuario INT IDENTITY(1,1) PRIMARY KEY,
    NombreCompleto NVARCHAR(150) NOT NULL,
    CorreoAcademico NVARCHAR(150) NOT NULL UNIQUE,
    PasswordHash NVARCHAR(255) NOT NULL,
    Departamento NVARCHAR(150) NULL,
    Rol NVARCHAR(50) NOT NULL DEFAULT 'Docente',
    CuentaVerificada BIT NOT NULL DEFAULT 1,
    FechaCreacion DATETIME2 NOT NULL DEFAULT SYSDATETIME()
);
GO

-- =============================================
-- 2. PERIODOS LECTIVOS
-- =============================================
CREATE TABLE PeriodosLectivos (
    IdPeriodo INT IDENTITY(1,1) PRIMARY KEY,
    NombrePeriodo NVARCHAR(80) NOT NULL UNIQUE, -- Ej. 'Enero - Mayo 2026'
    FechaInicio DATE NULL,
    FechaFin DATE NULL,
    Activo BIT NOT NULL DEFAULT 1
);
GO

-- =============================================
-- 3. MATERIAS Y GRUPOS
-- =============================================
CREATE TABLE MateriasGrupos (
    IdMateriaGrupo INT IDENTITY(1,1) PRIMARY KEY,
    IdUsuario INT NOT NULL,
    IdPeriodo INT NOT NULL,
    Carrera NVARCHAR(120) NOT NULL DEFAULT 'Ingeniería en Mecatrónica',
    NombreMateria NVARCHAR(120) NOT NULL,      -- Ej. 'Sistemas Embebidos'
    GrupoSemestre NVARCHAR(30) NOT NULL,       -- Ej. '7° A'
    CONSTRAINT FK_MateriasGrupos_Usuarios FOREIGN KEY (IdUsuario) REFERENCES Usuarios(IdUsuario),
    CONSTRAINT FK_MateriasGrupos_Periodos FOREIGN KEY (IdPeriodo) REFERENCES PeriodosLectivos(IdPeriodo)
);
GO

-- =============================================
-- 4. UNIDADES POR MATERIA
-- =============================================
CREATE TABLE UnidadesMateria (
    IdUnidad INT IDENTITY(1,1) PRIMARY KEY,
    IdMateriaGrupo INT NOT NULL,
    NumeroUnidad INT NOT NULL,                 -- 1, 2, 3...
    NombreTema NVARCHAR(150) NULL,             -- Ej. 'Comunicación serial', 'RTOS', 'Arquitecturas'
    CalificacionMinimaAprobatoria DECIMAL(5,2) NOT NULL DEFAULT 70.00,
    CONSTRAINT FK_UnidadesMateria_MateriasGrupos FOREIGN KEY (IdMateriaGrupo) REFERENCES MateriasGrupos(IdMateriaGrupo),
    CONSTRAINT UQ_Materia_Unidad UNIQUE (IdMateriaGrupo, NumeroUnidad)
);
GO

-- =============================================
-- 5. ALUMNOS
-- =============================================
CREATE TABLE Alumnos (
    IdAlumno INT IDENTITY(1,1) PRIMARY KEY,
    Matricula NVARCHAR(30) NOT NULL UNIQUE,    -- Ej. '261001'
    NombreCompleto NVARCHAR(150) NOT NULL,
    Carrera NVARCHAR(120) NOT NULL DEFAULT 'Ingeniería en Mecatrónica',
    Activo BIT NOT NULL DEFAULT 1,
    FechaRegistro DATETIME2 NOT NULL DEFAULT SYSDATETIME()
);
GO

-- =============================================
-- 6. TRAYECTORIA POR SEMESTRE (1° a 7°+, etc.)
-- =============================================
CREATE TABLE TrayectoriaSemestralAlumno (
    IdTrayectoria INT IDENTITY(1,1) PRIMARY KEY,
    IdAlumno INT NOT NULL,
    NumeroSemestre INT NOT NULL,               -- Ej. 1, 2, 3, 4, 5, 6, 7
    PromedioSemestre DECIMAL(5,2) NOT NULL,    -- Escala 0 a 100
    CONSTRAINT FK_Trayectoria_Alumnos FOREIGN KEY (IdAlumno) REFERENCES Alumnos(IdAlumno),
    CONSTRAINT UQ_Alumno_Semestre UNIQUE (IdAlumno, NumeroSemestre)
);
GO

-- =============================================
-- 7. INSCRIPCIÓN / RENDIMIENTO EN MATERIA-GRUPO
-- =============================================
CREATE TABLE InscripcionesMateria (
    IdInscripcion INT IDENTITY(1,1) PRIMARY KEY,
    IdAlumno INT NOT NULL,
    IdMateriaGrupo INT NOT NULL,
    TotalAsistencias INT NOT NULL DEFAULT 0,
    TotalAusencias INT NOT NULL DEFAULT 0,
    AsistenciaPorcentaje DECIMAL(5,2) NOT NULL DEFAULT 0, -- Ej. 88.00
    PromedioParcial DECIMAL(5,2) NULL,
    UnidadesReprobadas INT NOT NULL DEFAULT 0,
    NivelRiesgo NVARCHAR(20) NOT NULL DEFAULT 'Bajo',      -- 'Bajo', 'Medio', 'Alto'
    TendenciaDescendente BIT NOT NULL DEFAULT 0,
    UltimaActualizacion DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_Inscripciones_Alumnos FOREIGN KEY (IdAlumno) REFERENCES Alumnos(IdAlumno),
    CONSTRAINT FK_Inscripciones_MateriasGrupos FOREIGN KEY (IdMateriaGrupo) REFERENCES MateriasGrupos(IdMateriaGrupo),
    CONSTRAINT UQ_Alumno_MateriaGrupo UNIQUE (IdAlumno, IdMateriaGrupo),
    CONSTRAINT CHK_NivelRiesgo CHECK (NivelRiesgo IN ('Bajo', 'Medio', 'Alto'))
);
GO

-- =============================================
-- 8. CALIFICACIONES POR UNIDAD
-- =============================================
CREATE TABLE CalificacionesUnidad (
    IdCalificacion INT IDENTITY(1,1) PRIMARY KEY,
    IdInscripcion INT NOT NULL,
    IdUnidad INT NOT NULL,
    Calificacion DECIMAL(5,2) NOT NULL,
    Aprobada BIT NOT NULL DEFAULT 1,
    FechaActualizacion DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_Calificaciones_Inscripciones FOREIGN KEY (IdInscripcion) REFERENCES InscripcionesMateria(IdInscripcion),
    CONSTRAINT FK_Calificaciones_Unidades FOREIGN KEY (IdUnidad) REFERENCES UnidadesMateria(IdUnidad),
    CONSTRAINT UQ_Inscripcion_Unidad UNIQUE (IdInscripcion, IdUnidad),
    CONSTRAINT CHK_Calificacion_Rango CHECK (Calificacion >= 0 AND Calificacion <= 100)
);
GO

-- =============================================
-- 9. IMPORTACIONES DE ARCHIVOS (.XLSX / .CSV)
-- =============================================
CREATE TABLE ImportacionesDatos (
    IdImportacion INT IDENTITY(1,1) PRIMARY KEY,
    IdUsuario INT NOT NULL,
    IdMateriaGrupo INT NOT NULL,
    NombreArchivo NVARCHAR(255) NOT NULL,
    FormatoArchivo NVARCHAR(10) NOT NULL,      -- 'XLSX', 'CSV'
    EstadoImportacion NVARCHAR(30) NOT NULL DEFAULT 'Confirmada',
    RegistrosProcesados INT NOT NULL DEFAULT 0,
    FechaImportacion DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_Importaciones_Usuarios FOREIGN KEY (IdUsuario) REFERENCES Usuarios(IdUsuario),
    CONSTRAINT FK_Importaciones_MateriasGrupos FOREIGN KEY (IdMateriaGrupo) REFERENCES MateriasGrupos(IdMateriaGrupo),
    CONSTRAINT CHK_FormatoArchivo CHECK (FormatoArchivo IN ('XLSX', 'CSV'))
);
GO

-- =============================================
-- 10. ACCIONES PRIORITARIAS DEL PANEL
-- =============================================
CREATE TABLE AccionesPrioritarias (
    IdAccion INT IDENTITY(1,1) PRIMARY KEY,
    IdMateriaGrupo INT NOT NULL,
    IdInscripcion INT NULL,
    Titulo NVARCHAR(150) NOT NULL,
    Descripcion NVARCHAR(255) NULL,
    Severidad NVARCHAR(20) NOT NULL DEFAULT 'Media', -- 'Baja', 'Media', 'Alta'
    Resuelta BIT NOT NULL DEFAULT 0,
    FechaCreacion DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_Acciones_MateriasGrupos FOREIGN KEY (IdMateriaGrupo) REFERENCES MateriasGrupos(IdMateriaGrupo),
    CONSTRAINT FK_Acciones_Inscripciones FOREIGN KEY (IdInscripcion) REFERENCES InscripcionesMateria(IdInscripcion)
);
GO

-- =============================================
-- 11. ALERTAS DE RIESGO Y EVOLUCIÓN SEMANAL
-- =============================================
CREATE TABLE AlertasRiesgo (
    IdAlerta INT IDENTITY(1,1) PRIMARY KEY,
    IdInscripcion INT NOT NULL,
    IdUsuarioEmisor INT NULL,
    SemanaEvaluacion TINYINT NULL,             -- 1, 2, 3, 4 (para gráfica de evolución)
    NivelRiesgo NVARCHAR(20) NOT NULL,          -- 'Medio', 'Alto'
    FactorPrincipal NVARCHAR(80) NOT NULL,     -- 'Calificación baja', 'Asistencia crítica', 'Unidades reprobadas', 'Tendencia descendente'
    Recomendacion NVARCHAR(400) NULL,
    AlertaEnviada BIT NOT NULL DEFAULT 0,
    FechaAlerta DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_Alertas_Inscripciones FOREIGN KEY (IdInscripcion) REFERENCES InscripcionesMateria(IdInscripcion),
    CONSTRAINT FK_Alertas_Usuarios FOREIGN KEY (IdUsuarioEmisor) REFERENCES Usuarios(IdUsuario),
    CONSTRAINT CHK_Alertas_Nivel CHECK (NivelRiesgo IN ('Medio', 'Alto'))
);
GO

-- =============================================
-- 12. SEGUIMIENTOS Y CANALIZACIONES DEL ALUMNO
-- =============================================
CREATE TABLE SeguimientosAlumno (
    IdSeguimiento INT IDENTITY(1,1) PRIMARY KEY,
    IdInscripcion INT NOT NULL,
    IdUsuarioDocente INT NOT NULL,
    TipoSeguimiento NVARCHAR(80) NOT NULL DEFAULT 'Tutoría / Intervención', -- Ej. 'Canalización a Tutoría', 'Reforzamiento'
    Notas NVARCHAR(1000) NOT NULL,
    EstadoSeguimiento NVARCHAR(30) NOT NULL DEFAULT 'Abierto', -- 'Abierto', 'En proceso', 'Cerrado'
    FechaSeguimiento DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_Seguimientos_Inscripciones FOREIGN KEY (IdInscripcion) REFERENCES InscripcionesMateria(IdInscripcion),
    CONSTRAINT FK_Seguimientos_Docentes FOREIGN KEY (IdUsuarioDocente) REFERENCES Usuarios(IdUsuario)
);
GO

-- =============================================
-- 13. BITÁCORA DE REPORTES EXPORTADOS / PDF
-- =============================================
CREATE TABLE ReportesGenerados (
    IdReporte INT IDENTITY(1,1) PRIMARY KEY,
    IdUsuario INT NOT NULL,
    IdMateriaGrupo INT NULL,
    IdAlumno INT NULL,
    TipoReporte NVARCHAR(50) NOT NULL,         -- 'ReporteRiesgo', 'FichaAlumnoPDF'
    FechaGeneracion DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    CONSTRAINT FK_Reportes_Usuarios FOREIGN KEY (IdUsuario) REFERENCES Usuarios(IdUsuario),
    CONSTRAINT FK_Reportes_MateriasGrupos FOREIGN KEY (IdMateriaGrupo) REFERENCES MateriasGrupos(IdMateriaGrupo),
    CONSTRAINT FK_Reportes_Alumnos FOREIGN KEY (IdAlumno) REFERENCES Alumnos(IdAlumno)
);
GO

-- =============================================
-- ÍNDICES ÚTILES PARA BÚSQUEDAS Y FILTROS
-- =============================================
CREATE INDEX IX_Alumnos_NombreCompleto ON Alumnos(NombreCompleto);
CREATE INDEX IX_Inscripciones_Riesgo ON InscripcionesMateria(IdMateriaGrupo, NivelRiesgo);
CREATE INDEX IX_Alertas_Semana ON AlertasRiesgo(IdInscripcion, SemanaEvaluacion);
GO