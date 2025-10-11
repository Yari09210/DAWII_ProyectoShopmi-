package pe.edu.cibertec.commondto.dto;

public class MarcaResponseDTO {

    private long codmarca;
    private String imgmarca;
    private String nombremarca;
    private boolean estmarca;

    public MarcaResponseDTO(long codmarca, String imgmarca, String nombremarca, boolean estmarca) {
        this.codmarca = codmarca;
        this.imgmarca = imgmarca;
        this.nombremarca = nombremarca;
        this.estmarca = estmarca;
    }

    public MarcaResponseDTO() {
    }

    public long getCodmarca() {
        return codmarca;
    }

    public void setCodmarca(long codmarca) {
        this.codmarca = codmarca;
    }

    public String getImgmarca() {
        return imgmarca;
    }

    public void setImgmarca(String imgmarca) {
        this.imgmarca = imgmarca;
    }

    public String getNombremarca() {
        return nombremarca;
    }

    public void setNombremarca(String nombremarca) {
        this.nombremarca = nombremarca;
    }

    public boolean isEstmarca() {
        return estmarca;
    }

    public void setEstmarca(boolean estmarca) {
        this.estmarca = estmarca;
    }
}

