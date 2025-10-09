package pe.edu.cibertec.commondto.dto;

public class RefreshRequestDTO {

    private String refreshToken;

    public RefreshRequestDTO(String refreshToken) {
        this.refreshToken = refreshToken;
    }

    public RefreshRequestDTO() {
    }

    public String getRefreshToken() {
        return refreshToken;
    }

    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
}
