package pe.edu.cibertec.servicecatalog.mapper;

import pe.edu.cibertec.commondto.dto.MarcaRequestDTO;
import pe.edu.cibertec.commondto.dto.MarcaResponseDTO;
import pe.edu.cibertec.servicecatalog.entity.Marca;

public class MarcaMapper {

    public static Marca fromRequest(MarcaRequestDTO r) {
        Marca e = new Marca();
        e.setNombre(r.getNombremarca());
        e.setImg(r.getImgmarca());
        e.setEstado(r.isEstmarca());
        return e;
    }

    public static Marca fromRequest(MarcaRequestDTO r, String nombreImagen) {
        Marca e = new Marca();
        e.setNombre(r.getNombremarca());
        e.setImg(nombreImagen);
        e.setEstado(r.isEstmarca());
        return e;
    }

    public static MarcaResponseDTO toResponse(Marca e) {
        MarcaResponseDTO r = new MarcaResponseDTO();
        r.setCodmarca(e.getId());
        r.setImgmarca(e.getImg());
        r.setNombremarca(e.getNombre());
        r.setEstmarca(e.isEstado());
        return r;
    }
}
