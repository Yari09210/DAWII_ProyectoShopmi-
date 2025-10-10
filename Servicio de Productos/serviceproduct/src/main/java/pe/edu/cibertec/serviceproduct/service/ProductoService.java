package pe.edu.cibertec.serviceproduct.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.serviceproduct.model.Producto;
import pe.edu.cibertec.serviceproduct.repository.ProductoRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    public List<Producto> obtenerProductos(){
        return productoRepository.findAll();
    }

    public List<Producto> obtenerProductosPorCategoria(Long codCategoria){
        return productoRepository.findByCodcategoria(codCategoria);
    }

    public List<Producto> obtenerTop5ProductosMasBaratos(){
        return productoRepository.findTop5ByOrderByPreuniAsc();
    }

    public Producto guardarProducto(Producto producto) {
        producto.setFechacreacion(LocalDateTime.now());
        return productoRepository.save(producto);
    }

    public Optional<Producto> buscarProductoPorId(Long id){
        return productoRepository.findById(id);
    }

    public List<Producto> buscarProductosPorId(List<Long> ids){
        return productoRepository.findByCodproductoIn(ids);
    }

    public Producto actualizarProducto(Long id, Producto producto){
        Optional<Producto> productoexist = productoRepository.findById(id);
        return productoexist.map(producto1 -> {
            producto1.actualizarProducto(producto);
            producto1.setFechaactualiza(LocalDateTime.now());
            return productoRepository.save(producto1);
        }).orElse(null);
    }

    public boolean cambiarEstadoProducto(Long id){
        return productoRepository.findById(id).map(producto -> {
                if(producto.isEstproducto()) {
                    producto.setEstproducto(false);
                } else {
                   producto.setEstproducto(true);
                }
                producto.setFechaactualiza(LocalDateTime.now());
                productoRepository.save(producto);
                return true;
        }).orElse(false);
    }

    public boolean actualizarStockProducto(Long id, int cantidad){
        Producto producto = productoRepository.findById(id).orElse(null);
        if(producto == null){
            return false;
        }
        producto.setStock(producto.getStock() - cantidad);
        productoRepository.save(producto);
        return true;
    }
}
