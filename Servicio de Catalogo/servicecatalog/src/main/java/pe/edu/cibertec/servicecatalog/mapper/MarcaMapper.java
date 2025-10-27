package pe.edu.cibertec.servicecatalog.mapper;

import pe.edu.cibertec.servicecatalog.dto.MarcaResponseDTO;
import pe.edu.cibertec.servicecatalog.entity.Marca;

public class MarcaMapper {

    public static MarcaResponseDTO toResponse(Marca e) {
        MarcaResponseDTO r = new MarcaResponseDTO();
        r.setCodmarca(e.getId());
        r.setImgmarca(e.getImg());
        r.setNombremarca(e.getNombre());
        r.setEstmarca(e.isEstado());
        return r;
    }
}
