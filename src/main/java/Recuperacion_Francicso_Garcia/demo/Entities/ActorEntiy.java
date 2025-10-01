package Recuperacion_Francicso_Garcia.demo.Entities;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
@EqualsAndHashCode
@Table(name = "ACTORES")

public class ActorEntiy {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_actores_id")
    @SequenceGenerator(name = "seq_actores_id", sequenceName = "seq_actores_id", allocationSize = 1)
    @Column(name = "ID")
    private Long id;
    @Column(name = "NOMBRE")
    private String nombre;
    @Column(name = "FECHA_NACIMIENTO")
    private Date fechaNacimiento;
    @Column(name = "NACIONALIDAD")
    private String nacionalidad;
    @Column(name = "PREMIOS_OSCAR")
    private Long premiosOscar;
    @Column(name = "SITIO_WEB")
    private String sitioWeb;

}
