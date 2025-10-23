package pe.edu.cibertec.serviceorder.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.serviceorder.dto.DetallePedidoResponseDTO;
import pe.edu.cibertec.serviceorder.mapper.DetallePedidoMapper;
import pe.edu.cibertec.serviceorder.model.DetallePedido;
import pe.edu.cibertec.serviceorder.repository.DetallePedidoRepository;
import java.util.List;

@Service
public class DetallePedidoService {

    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    public List<DetallePedidoResponseDTO> obtenerDetallesPorPedido(Long codPedido){
        List<DetallePedido> listaDetalles = detallePedidoRepository.findByIdCodpedido(codPedido);
        return DetallePedidoMapper.entityToResponseDto(listaDetalles);
    }

}
