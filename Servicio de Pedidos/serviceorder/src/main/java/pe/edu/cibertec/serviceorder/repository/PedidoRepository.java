package pe.edu.cibertec.serviceorder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.cibertec.serviceorder.model.Pedido;

import java.util.List;
import java.util.Optional;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByCodusuarioOrderByFecpedDesc(Long codUsuario);
    List<Pedido> findAllByOrderByFecpedDesc();
}
