package pe.edu.cibertec.commondto.dto;

import java.time.LocalDate;

public class UsuarioRequestDTO{

    private String numeroDocumento;
    private String apellido;
    private String nombre;
    private LocalDate fechaNacimiento;
    private char sexo;
    private String telefono;
    private String correo;
    private String contrasenia;

    public UsuarioRequestDTO() {}

    public UsuarioRequestDTO(String numeroDocumento, String apeUsuario, String nomUsuario, LocalDate fecNac, char sexUsuario, String telUsuario, String corUsuario, String password) {
        this.numeroDocumento = numeroDocumento;
        this.apellido = apeUsuario;
        this.nombre = nomUsuario;
        this.fechaNacimiento = fecNac;
        this.sexo = sexUsuario;
        this.telefono = telUsuario;
        this.correo = corUsuario;
        this.contrasenia = password;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }
}
