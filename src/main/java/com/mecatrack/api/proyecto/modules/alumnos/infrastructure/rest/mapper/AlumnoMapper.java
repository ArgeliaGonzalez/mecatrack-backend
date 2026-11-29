package com.mecatrack.api.proyecto.modules.alumnos.infrastructure.rest.mapper;

import com.mecatrack.api.proyecto.modules.alumnos.domain.model.AlumnoFicha;
import com.mecatrack.api.proyecto.modules.alumnos.domain.model.AlumnoResumen;
import com.mecatrack.api.proyecto.modules.alumnos.infrastructure.rest.dto.AlumnoFichaResponse;
import com.mecatrack.api.proyecto.modules.alumnos.infrastructure.rest.dto.AlumnoResumenResponse;
import com.mecatrack.api.proyecto.modules.alumnos.infrastructure.rest.dto.TrayectoriaSemestreResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AlumnoMapper {

    public AlumnoResumenResponse toResumenResponse(AlumnoResumen domain) {
        return new AlumnoResumenResponse(
                domain.getIdInscripcion(),
                domain.getIdAlumno(),
                domain.getMatricula(),
                domain.getNombreCompleto(),
                domain.getGrupoSemestre(),
                domain.getAsistenciaPorcentaje(),
                domain.getPromedioParcial(),
                domain.getUnidadesReprobadas(),
                domain.getNivelRiesgo()
        );
    }

    public AlumnoFichaResponse toFichaResponse(AlumnoFicha domain) {
        List<TrayectoriaSemestreResponse> trayDto = domain.getTrayectoria().stream()
                .map(t -> new TrayectoriaSemestreResponse(t.getNumeroSemestre(), t.getPromedioSemestre()))
                .toList();

        return new AlumnoFichaResponse(
                domain.getIdInscripcion(),
                domain.getIdAlumno(),
                domain.getMatricula(),
                domain.getNombreCompleto(),
                domain.getCarrera(),
                domain.getGrupoSemestre(),
                domain.getPeriodoNombre(),
                domain.getNivelRiesgo(),
                domain.getPromedioGeneral(),
                domain.getAsistenciaPorcentaje(),
                domain.getTotalAsistencias(),
                domain.getTotalAusencias(),
                domain.getRecomendacionIntervencion(),
                trayDto
        );
    }
}