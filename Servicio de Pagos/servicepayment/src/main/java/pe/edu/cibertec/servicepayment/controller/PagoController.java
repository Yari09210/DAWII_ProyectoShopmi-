package pe.edu.cibertec.servicepayment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.cibertec.commondto.dto.PagoRequestDTO;
import pe.edu.cibertec.servicepayment.mapper.PagoMapper;
import pe.edu.cibertec.servicepayment.model.Pago;
import pe.edu.cibertec.servicepayment.service.PagoService;

@RestController
@RequestMapping("/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @PostMapping("/realizarPago")
    @PreAuthorize("hasAnyRole('CLIENTE')")
    public ResponseEntity<String> realizarPago(@RequestBody PagoRequestDTO pagoRequestDTO){
        Pago pago = PagoMapper.requestDTOToEntity(pagoRequestDTO);
        Pago pagoRealizado = pagoService.save(pago);
        return ResponseEntity.ok("Su pago se encuentra en estado: " + pagoRealizado.getEstadoPago());
    }

}
