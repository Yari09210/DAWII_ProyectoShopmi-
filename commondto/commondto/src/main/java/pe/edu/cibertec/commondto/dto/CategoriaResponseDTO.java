package pe.edu.cibertec.commondto.dto;
public class CategoriaResponseDTO {

    private long codcategoria;
    private String imgcategoria;
    private String nomcategoria;
    private boolean estcategoria;

    public CategoriaResponseDTO(long codcategoria, String imgcategoria, String nomcategoria, boolean estcategoria) {
        this.codcategoria = codcategoria;
        this.imgcategoria = imgcategoria;
        this.nomcategoria = nomcategoria;
        this.estcategoria = estcategoria;
    }

    public CategoriaResponseDTO() {
    }

    public long getCodcategoria() {
        return codcategoria;
    }

    public void setCodcategoria(long codcategoria) {
        this.codcategoria = codcategoria;
    }

    public String getImgcategoria() {
        return imgcategoria;
    }

    public void setImgcategoria(String imgcategoria) {
        this.imgcategoria = imgcategoria;
    }

    public String getNomcategoria() {
        return nomcategoria;
    }

    public void setNomcategoria(String nomcategoria) {
        this.nomcategoria = nomcategoria;
    }

    public boolean isEstcategoria() {
        return estcategoria;
    }

    public void setEstcategoria(boolean estcategoria) {
        this.estcategoria = estcategoria;
    }
}

