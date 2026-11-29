package com.mecatrack.api.proyecto.modules.importacion.infrastructure.rest.mapper;

import com.mecatrack.api.proyecto.modules.importacion.domain.model.FilaImportacionAlumno;
import com.mecatrack.api.proyecto.modules.importacion.domain.model.ImportacionRegistro;
import com.mecatrack.api.proyecto.modules.importacion.domain.model.PreviewImportacion;
import com.mecatrack.api.proyecto.modules.importacion.infrastructure.rest.dto.FilaImportacionRequest;
import com.mecatrack.api.proyecto.modules.importacion.infrastructure.rest.dto.ImportacionResponse;
import com.mecatrack.api.proyecto.modules.importacion.infrastructure.rest.dto.PreviewImportacionResponse;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ImportacionMapper {

    public FilaImportacionAlumno toFilaDomain(FilaImportacionRequest req) {
        return new FilaImportacionAlumno(
                req.matricula().trim(),
                req.nombreCompleto().trim(),
                req.unidad1(),
                req.unidad2(),
                req.unidad3(),
                req.asistenciaPorcentaje()
        );
    }

    public FilaImportacionRequest toFilaRequest(FilaImportacionAlumno f) {
        return new FilaImportacionRequest(
                f.getMatricula(),
                f.getNombreCompleto(),
                f.getUnidad1(),
                f.getUnidad2(),
                f.getUnidad3(),
                f.getAsistenciaPorcentaje()
        );
    }

    public ImportacionResponse toResponse(ImportacionRegistro reg) {
        return new ImportacionResponse(
                reg.getIdImportacion(),
                reg.getIdUsuario(),
                reg.getIdMateriaGrupo(),
                reg.getNombreArchivo(),
                reg.getFormatoArchivo(),
                reg.getEstadoImportacion(),
                reg.getRegistrosProcesados(),
                reg.getFechaImportacion()
        );
    }

    public PreviewImportacionResponse toPreviewResponse(PreviewImportacion p) {
        List<FilaImportacionRequest> filasDto = p.getFilas().stream()
                .map(this::toFilaRequest)
                .toList();

        return new PreviewImportacionResponse(
                p.getNombreArchivo(),
                p.getFormatoArchivo(),
                p.getColumnasDetectadas(),
                p.getTotalFilasValidas(),
                p.getAdvertencias(),
                filasDto
        );
    }
}
