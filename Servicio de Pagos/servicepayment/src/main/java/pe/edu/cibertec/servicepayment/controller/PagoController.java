package pe.edu.cibertec.servicepayment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.edu.cibertec.servicepayment.dto.ApiResultado;
import pe.edu.cibertec.servicepayment.dto.PagoRequestDTO;
import pe.edu.cibertec.servicepayment.dto.PagoResponseDTO;
import pe.edu.cibertec.servicepayment.service.PagoService;

@RestController
@RequestMapping("/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @PostMapping("/realizarPago")
    @PreAuthorize("hasRole('CLIENTE')")
    public ResponseEntity<ApiResultado> realizarPago(@RequestBody PagoRequestDTO pagoRequestDTO) {
        try {
            PagoResponseDTO pagoProcesado = pagoService.save(pagoRequestDTO);
            ApiResultado resultado = ApiResultado.builder()
                    .status(HttpStatus.OK.value())
                    .message("Pago realizado para pedido " + pagoProcesado.getCodPedido())
                    .data(pagoProcesado)
                    .build();
            return ResponseEntity.ok(resultado);
        } catch (Exception e) {
            ApiResultado error = ApiResultado.builder()
                    .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                    .message("Error en el proceso de pago: " + e.getMessage())
                    .data(null)
                    .build();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

}
