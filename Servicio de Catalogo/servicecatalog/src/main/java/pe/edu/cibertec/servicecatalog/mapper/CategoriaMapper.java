package pe.edu.cibertec.servicecatalog.mapper;

import pe.edu.cibertec.servicecatalog.dto.CategoriaResponseDTO;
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
}
