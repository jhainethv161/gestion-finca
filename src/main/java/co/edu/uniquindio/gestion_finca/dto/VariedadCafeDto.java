package co.edu.uniquindio.gestion_finca.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VariedadCafeDto {

    private String nombre;
    private String origen;
    private int altitudOptima;

}
