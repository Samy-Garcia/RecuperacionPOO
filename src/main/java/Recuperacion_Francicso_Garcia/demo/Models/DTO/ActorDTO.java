package Recuperacion_Francicso_Garcia.demo.Models.DTO;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ActorDTO {
    private Long id;
    private String nombre;
    private Date fechaNacimiento;
    private String nacionalidad;
    private Long premiosOscar;
    private String sitioWeb;
}
