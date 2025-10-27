package pe.edu.cibertec.servicecatalog.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.cibertec.servicecatalog.entity.Marca;

import java.util.Optional;

public interface MarcaRepository extends JpaRepository<Marca, Long> {
    boolean existsByNombre(String nombre);
    Optional<Marca> findByNombre(String nombreMarca);
}
