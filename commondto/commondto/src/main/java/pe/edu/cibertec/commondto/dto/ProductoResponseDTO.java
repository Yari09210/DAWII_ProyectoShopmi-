package pe.edu.cibertec.commondto.dto;

public class ProductoResponseDTO {

    private Long codProducto;
    private String imgProducto;
    private String nomProducto;
    private String descripcion;
    private double preUni;
    private int stock;
    private boolean estProducto;
    private String nomCategoria;
    private String nombreMarca;

    // Constructor vacío
    public ProductoResponseDTO() {
    }

    // Constructor con todos los campos
    public ProductoResponseDTO(Long codProducto, String imgProducto, String nomProducto, String descripcion,
                               double preUni, int stock, boolean estProducto, String nomCategoria, String nombreMarca) {
        this.codProducto = codProducto;
        this.imgProducto = imgProducto;
        this.nomProducto = nomProducto;
        this.descripcion = descripcion;
        this.preUni = preUni;
        this.stock = stock;
        this.estProducto = estProducto;
        this.nomCategoria = nomCategoria;
        this.nombreMarca = nombreMarca;
    }

    // Getters y Setters
    public Long getCodProducto() {
        return codProducto;
    }

    public void setCodProducto(Long codProducto) {
        this.codProducto = codProducto;
    }

    public String getImgProducto() {
        return imgProducto;
    }

    public void setImgProducto(String imgProducto) {
        this.imgProducto = imgProducto;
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

    public double getPreUni() {
        return preUni;
    }

    public void setPreUni(double preUni) {
        this.preUni = preUni;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public boolean isEstProducto() {
        return estProducto;
    }

    public void setEstProducto(boolean estProducto) {
        this.estProducto = estProducto;
    }

    public String getNomCategoria() {
        return nomCategoria;
    }

    public void setNomCategoria(String nomCategoria) {
        this.nomCategoria = nomCategoria;
    }

    public String getNombreMarca() {
        return nombreMarca;
    }

    public void setNombreMarca(String nombreMarca) {
        this.nombreMarca = nombreMarca;
    }
}
