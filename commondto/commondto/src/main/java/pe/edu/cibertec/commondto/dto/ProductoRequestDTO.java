package pe.edu.cibertec.commondto.dto;

public class ProductoRequestDTO {

    private Long codProducto;
    private String nomProducto;
    private String descripcion;
    private Double preUni;
    private Integer stock;
    private Boolean estProducto;
    private Long codCategoria;
    private Long codMarca;
    private String imgActual;

    public ProductoRequestDTO(Long codProducto, String nomProducto, String descripcion, Double preUni, Integer stock, Boolean estProducto, Long codCategoria, Long codMarca, String imgActual) {
        this.codProducto = codProducto;
        this.nomProducto = nomProducto;
        this.descripcion = descripcion;
        this.preUni = preUni;
        this.stock = stock;
        this.estProducto = estProducto;
        this.codCategoria = codCategoria;
        this.codMarca = codMarca;
        this.imgActual = imgActual;
    }

    public ProductoRequestDTO() {
    }

    public Long getCodProducto() {
        return codProducto;
    }

    public void setCodProducto(Long codProducto) {
        this.codProducto = codProducto;
    }

    public String getNomProducto() {
        return nomProducto;
    }

    public void setNomProducto(String nomProducto) {
        this.nomProducto = nomProducto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPreUni() {
        return preUni;
    }

    public void setPreUni(Double preUni) {
        this.preUni = preUni;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Boolean getEstProducto() {
        return estProducto;
    }

    public void setEstProducto(Boolean estProducto) {
        this.estProducto = estProducto;
    }

    public Long getCodCategoria() {
        return codCategoria;
    }

    public void setCodCategoria(Long codCategoria) {
        this.codCategoria = codCategoria;
    }

    public Long getCodMarca() {
        return codMarca;
    }

    public void setCodMarca(Long codMarca) {
        this.codMarca = codMarca;
    }

    public String getImgActual() {
        return imgActual;
    }

    public void setImgActual(String imgActual) {
        this.imgActual = imgActual;
    }
}
