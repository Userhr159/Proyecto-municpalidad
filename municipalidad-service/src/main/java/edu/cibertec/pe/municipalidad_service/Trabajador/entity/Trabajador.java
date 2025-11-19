package edu.cibertec.pe.municipalidad_service.Trabajador.entity;

import edu.cibertec.pe.municipalidad_service.Area.entity.Area;
import jakarta.persistence.*; // Usa javax.persistence.* si estás en Spring Boot 2
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


@Data // Genera getters, setters, toString, equals y hashCode
@NoArgsConstructor // Genera un constructor vacío (requerido por JPA)
@AllArgsConstructor // Genera un constructor con todos los campos
@Entity
@Builder
@Table(name = "trabajador")
public class Trabajador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "apellido", nullable = false, length = 100)
    private String apellido;

    /**
     * Define la relación Muchos-a-Uno con la entidad Area.
     * 'FetchType.LAZY' es una buena práctica para no cargar el área
     * a menos que se acceda explícitamente a ella.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "area_id") // Especifica la columna FK en la tabla 'trabajador'
    private Area area;
}