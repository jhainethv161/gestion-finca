package co.edu.uniquindio.gestion_finca.controladores;

import co.edu.uniquindio.gestion_finca.dto.VariedadCafeDto;
import co.edu.uniquindio.gestion_finca.servicios.GestionFincaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/finca")
public class GestionFincaController {

    @Autowired
    GestionFincaService gestionFincaService;

    @PostMapping
    public ResponseEntity<Void> guardarVariedadCafe(@RequestBody VariedadCafeDto variedadCafeDto) {
        gestionFincaService.guardarVariedadCafe(variedadCafeDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<VariedadCafeDto>> obtenerVariedadesCafe() {
        List<VariedadCafeDto> variedadesCafeDto = gestionFincaService.obtenerVariedadesCafe();
        return ResponseEntity.status(HttpStatus.OK).body(variedadesCafeDto);
    }
}
