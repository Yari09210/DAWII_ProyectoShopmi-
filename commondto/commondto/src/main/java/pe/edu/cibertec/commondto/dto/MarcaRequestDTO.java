package pe.edu.cibertec.commondto.dto;


public class MarcaRequestDTO {
    private String nombremarca;
    private String imgmarca;
    private boolean estmarca;

    public String getNombremarca() {
        return nombremarca;
    }

    public void setNombremarca(String nombremarca) {
        this.nombremarca = nombremarca;
    }

    public String getImgmarca() {
        return imgmarca;
    }

    public void setImgmarca(String imgmarca) {
        this.imgmarca = imgmarca;
    }

    public boolean isEstmarca() {
        return estmarca;
    }

    public void setEstmarca(boolean estmarca) {
        this.estmarca = estmarca;
    }
}

