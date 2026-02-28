package co.edu.uniquindio.gestion_finca.entidades;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@Table(name = "VARIEDAD_CAFE")
@AllArgsConstructor
@NoArgsConstructor
public class VariedadCafe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "ORIGEN")
    private String origen;

    @Column(name = "ALTITUD_OPTIMA")
    private int altitidOptima;

}
