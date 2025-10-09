package pe.edu.cibertec.serviceproduct.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.cibertec.serviceproduct.model.Producto;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByCodcategoria(Long codcategoria);
    List<Producto> findTop5ByOrderByPreuniAsc();
    List<Producto> findByCodproductoIn(List<Long> codproductos);
}
