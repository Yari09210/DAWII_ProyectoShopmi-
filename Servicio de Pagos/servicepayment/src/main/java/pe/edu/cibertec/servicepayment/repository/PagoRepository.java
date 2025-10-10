package pe.edu.cibertec.servicepayment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.cibertec.servicepayment.model.Pago;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Long> {
}
