package app.zona_fit.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data // de lombok para que cree getters y setters
@NoArgsConstructor // lombok crea el constructor sin argumentos
@AllArgsConstructor // con argumentos
@ToString // toString() generado por lombok
@EqualsAndHashCode // equas() y hashCode() generado por lombok
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Recomendado usar para valores autoincrementables
    private Integer id;
    private String nombre;
    private String apellido;
    private Integer membresia;
}
