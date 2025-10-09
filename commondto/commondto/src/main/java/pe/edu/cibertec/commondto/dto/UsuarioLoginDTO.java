package pe.edu.cibertec.commondto.dto;

public class UsuarioLoginDTO {

    private String correo;
    private String contrasenia;

    public UsuarioLoginDTO() {}

    public UsuarioLoginDTO(String email, String password) {
        this.correo = email;
        this.contrasenia = password;
    }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getContrasenia() { return contrasenia; }
    public void setContrasenia(String contrasenia) { this.contrasenia = contrasenia; }
}
