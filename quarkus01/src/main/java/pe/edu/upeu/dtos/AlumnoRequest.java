package pe.edu.upeu.dtos;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class AlumnoRequest {

    @NotNull(message = "El ID de escuela es obligatorio")
    private Long escuelaId;

    @NotBlank(message = "El DNI es obligatorio")
    @Size(min = 8, max = 8, message = "El DNI debe tener exactamente 8 caracteres")
    @Pattern(regexp = "\\d{8}", message = "El DNI debe contener solo dígitos")
    private String dni;

    @NotBlank(message = "Los apellidos son obligatorios")
    @Size(max = 40, message = "Los apellidos no pueden exceder 40 caracteres")
    private String apellidos;

    @NotBlank(message = "Los nombres son obligatorios")
    @Size(max = 40, message = "Los nombres no pueden exceder 40 caracteres")
    private String nombres;

    @Past(message = "La fecha de nacimiento debe ser en el pasado")
    private LocalDate fechaNac;

    @Size(max = 100, message = "La dirección no puede exceder 100 caracteres")
    private String direccion;

    @Size(min = 9, max = 9, message = "El teléfono debe tener exactamente 9 dígitos")
    @Pattern(regexp = "\\d{9}", message = "El teléfono debe contener solo dígitos")
    private String telefono;

    @Email(message = "El correo no tiene formato válido")
    @Size(max = 40, message = "El correo no puede exceder 40 caracteres")
    private String correo;

    // Getters y Setters
    public Long getEscuelaId() { return escuelaId; }
    public void setEscuelaId(Long escuelaId) { this.escuelaId = escuelaId; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }
    public LocalDate getFechaNac() { return fechaNac; }
    public void setFechaNac(LocalDate fechaNac) { this.fechaNac = fechaNac; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}
