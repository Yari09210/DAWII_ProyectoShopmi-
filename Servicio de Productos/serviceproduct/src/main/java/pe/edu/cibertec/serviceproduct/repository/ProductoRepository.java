package pe.edu.cibertec.serviceproduct.repository;

import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import pe.edu.cibertec.serviceproduct.model.Producto;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    @Query("""
                SELECT p FROM Producto p
                WHERE p.codcategoria = :codCategoria
                AND (:codMarca IS NULL OR p.codmarca = :codMarca)
                AND (:descripcion IS NULL OR LOWER(p.descripcion) LIKE LOWER(CONCAT('%', :descripcion, '%')))
                AND (:precioMin IS NULL OR p.preuni >= :precioMin)
                AND (:precioMax IS NULL OR p.preuni <= :precioMax)
                ORDER BY p.preuni ASC
            """) //Consulta JPQL
    List<Producto> filtrarProductosPorCategoria(
            @Param("codCategoria") Long codCategoria,
            @Param("codMarca") Long codMarca,
            @Param("descripcion") String descripcion,
            @Param("precioMin") Double precioMin,
            @Param("precioMax") Double precioMax
    );
    List<Producto> findTop5ByOrderByPreuniAsc();
    Optional<Producto> findByNomproductoIgnoreCase(String nomProducto);
}
