package pe.edu.cibertec.serviceorder.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.cibertec.serviceorder.model.DetallePedido;
import pe.edu.cibertec.serviceorder.repository.DetallePedidoRepository;
import java.util.List;

@Service
public class DetallePedidoService {

    @Autowired
    private DetallePedidoRepository detallePedidoRepository;

    public int getCantidadTotalByPedido(Long codPedido){
        List<DetallePedido> detallePedidos = detallePedidoRepository.findByIdCodpedido(codPedido);
        int total = 0;
        for (DetallePedido detalle : detallePedidos) {
            total += detalle.getCantidad();
        }
        return total;
    }

    public List<DetallePedido> obtenerDetallesPorPedido(Long codPedido){
        return detallePedidoRepository.findByIdCodpedido(codPedido);
    }

}
