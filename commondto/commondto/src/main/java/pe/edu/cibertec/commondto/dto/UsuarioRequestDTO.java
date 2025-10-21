package pe.edu.cibertec.commondto.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioRequestDTO{

    private String numeroDocumento;
    private String apellido;
    private String nombre;
    private LocalDate fechaNacimiento;
    private char sexo;
    private String telefono;
    private String correo;
    private String contrasenia;
}
