package pe.edu.cibertec.serviceorder.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class DetallePedidoId implements Serializable {

    @Column(name = "CODPEDIDO")
    private Long codpedido;

    @Column(name = "CODPRODUCTO")
    private Long codproducto;

    public DetallePedidoId() {}

    public DetallePedidoId(Long codpedido, Long codproducto) {
        this.codpedido = codpedido;
        this.codproducto = codproducto;
    }

    public Long getCodpedido() {
        return codpedido;
    }

    public void setCodpedido(Long codpedido) {
        this.codpedido = codpedido;
    }

    public Long getCodproducto() {
        return codproducto;
    }

    public void setCodproducto(Long codproducto) {
        this.codproducto = codproducto;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DetallePedidoId that = (DetallePedidoId) o;
        return Objects.equals(codpedido, that.codpedido) &&
                Objects.equals(codproducto, that.codproducto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codpedido, codproducto);
    }
}
