package pe.edu.cibertec.serviceproduct.mapper;

import pe.edu.cibertec.commondto.dto.ProductoRequestDTO;
import pe.edu.cibertec.commondto.dto.ProductoResponseDTO;
import pe.edu.cibertec.serviceproduct.model.Producto;

public class ProductoMapper {

    public static ProductoResponseDTO entityToResponseDTO(Producto producto, String nomCategoria, String nombreMarca) {
        ProductoResponseDTO dto = new ProductoResponseDTO();
        dto.setCodProducto(producto.getCodproducto());
        dto.setImgProducto(producto.getImgproducto());
        dto.setNomProducto(producto.getNomproducto());
        dto.setDescripcion(producto.getDescripcion());
        dto.setPreUni(producto.getPreuni());
        dto.setStock(producto.getStock());
        dto.setEstProducto(producto.isEstproducto());
        dto.setNomCategoria(nomCategoria);
        dto.setNombreMarca(nombreMarca);
        return dto;
    }

    public static Producto requestDTOToEntity(ProductoRequestDTO productoForm, String nombreArchivo) {
        return requestDTOToEntity(productoForm, nombreArchivo, null);
    }

    public static Producto requestDTOToEntity(ProductoRequestDTO productoForm, String nombreArchivo, Long codProducto){
        Producto producto = new Producto();
        if (codProducto != null) {
            producto.setCodproducto(codProducto);
        }
        producto.setNomproducto(productoForm.getNomProducto());
        producto.setDescripcion(productoForm.getDescripcion());
        producto.setPreuni(productoForm.getPreUni());
        producto.setStock(productoForm.getStock());
        producto.setEstproducto(productoForm.getEstProducto());
        producto.setCodcategoria(productoForm.getCodCategoria());
        producto.setCodmarca(productoForm.getCodMarca());
        producto.setImgproducto(nombreArchivo);
        return producto;
    }
}
