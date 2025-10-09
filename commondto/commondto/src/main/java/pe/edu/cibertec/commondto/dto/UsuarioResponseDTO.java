package pe.edu.cibertec.commondto.dto;

import java.time.LocalDate;

public class UsuarioResponseDTO {

    private Long id;
    private String numeroDocumento;
    private String apellido;
    private String nombre;
    private LocalDate fechaNacimiento;
    private char sexo;
    private String telefono;
    private String nomRol;

    public UsuarioResponseDTO() {
    }

    public UsuarioResponseDTO(Long codUsuario, String numeroDocumento, String apeUsuario, String nomUsuario,
                              LocalDate fecNac, char sexUsuario, String telUsuario, String nomRol) {
        this.id = codUsuario;
        this.numeroDocumento = numeroDocumento;
        this.apellido = apeUsuario;
        this.nombre = nomUsuario;
        this.fechaNacimiento = fecNac;
        this.sexo = sexUsuario;
        this.telefono = telUsuario;
        this.nomRol = nomRol;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getNomRol() {
        return nomRol;
    }

    public void setNomRol(String nomRol) {
        this.nomRol = nomRol;
    }
}