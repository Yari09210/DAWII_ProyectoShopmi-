package pe.edu.cibertec.serviceorder.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.serviceorder.model.EstadoPedido;
import pe.edu.cibertec.serviceorder.repository.EstadoPedidoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EstadoPedidoService {
    @Autowired
    private EstadoPedidoRepository repository;

    public List<EstadoPedido> findAll(){
        return repository.findAll();
    }

    public Optional<EstadoPedido> findById(Long id){
        return repository.findById(id);
    }

    public Optional<EstadoPedido> findByNomEstado(String nomEstado){
        return repository.findByNomEstadoIgnoreCase(nomEstado);
    }
}
