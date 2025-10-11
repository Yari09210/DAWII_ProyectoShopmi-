package pe.edu.cibertec.commondto.dto;

public class CategoriaRequestDTO {
    private String nomcategoria;
    private String imgcategoria;
    private boolean estcategoria;
    private String imgActual;

    public String getNomcategoria() {
        return nomcategoria;
    }

    public void setNomcategoria(String nomcategoria) {
        this.nomcategoria = nomcategoria;
    }

    public String getImgcategoria() {
        return imgcategoria;
    }

    public void setImgcategoria(String imgcategoria) {
        this.imgcategoria = imgcategoria;
    }

    public boolean isEstcategoria() {
        return estcategoria;
    }

    public void setEstcategoria(boolean estcategoria) {
        this.estcategoria = estcategoria;
    }
    public Boolean getEstcategoria() {
        return estcategoria;
    }
}

