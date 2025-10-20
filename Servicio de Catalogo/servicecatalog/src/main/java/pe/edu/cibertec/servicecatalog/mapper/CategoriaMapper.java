package pe.edu.cibertec.servicecatalog.mapper;

import pe.edu.cibertec.commondto.dto.CategoriaRequestDTO;
import pe.edu.cibertec.commondto.dto.CategoriaResponseDTO;
import pe.edu.cibertec.servicecatalog.entity.Categoria;

public class CategoriaMapper {

    public static CategoriaResponseDTO toResponse(Categoria e) {
        CategoriaResponseDTO r = new CategoriaResponseDTO();
        r.setCodcategoria(e.getId());
        r.setImgcategoria(e.getImg());
        r.setNomcategoria(e.getNombre());
        r.setEstcategoria(e.isEstado());
        return r;
    }

    public static Categoria fromRequest(CategoriaRequestDTO r) {
        Categoria e = new Categoria();
        e.setNombre(r.getNomcategoria());
        e.setImg(r.getImgcategoria());
        e.setEstado(r.isEstcategoria());
        return e;
    }

    public static Categoria fromRequest(CategoriaRequestDTO r, String nombreImagen) {
        Categoria e = new Categoria();
        e.setNombre(r.getNomcategoria());
        e.setImg(nombreImagen);
        e.setEstado(r.isEstcategoria());
        return e;
    }
}
