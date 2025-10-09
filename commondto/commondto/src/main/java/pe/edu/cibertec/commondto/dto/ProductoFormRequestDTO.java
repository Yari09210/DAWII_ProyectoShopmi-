package pe.edu.cibertec.commondto.dto;

import org.springframework.web.multipart.MultipartFile;

public class ProductoFormRequestDTO {

    private Long codProducto;
    private String nomProducto;
    private String descripcion;
    private Double preUni;
    private Integer stock;
    private Boolean estProducto;
    private Long codCategoria;
    private Long codMarca;
    private MultipartFile imgProducto; // Archivo subido
    private String imgActual;

    public ProductoFormRequestDTO(Long codProducto, String nomProducto, String descripcion, Double preUni, Integer stock, Boolean estProducto, Long codCategoria, Long codMarca, MultipartFile imgProducto, String imgActual) {
        this.codProducto = codProducto;
        this.nomProducto = nomProducto;
        this.descripcion = descripcion;
        this.preUni = preUni;
        this.stock = stock;
        this.estProducto = estProducto;
        this.codCategoria = codCategoria;
        this.codMarca = codMarca;
        this.imgProducto = imgProducto;
        this.imgActual = imgActual;
    }

    public ProductoFormRequestDTO() {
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

    public MultipartFile getImgProducto() {
        return imgProducto;
    }

    public void setImgProducto(MultipartFile imgProducto) {
        this.imgProducto = imgProducto;
    }

    public String getImgActual() {
        return imgActual;
    }

    public void setImgActual(String imgActual) {
        this.imgActual = imgActual;
    }
}
