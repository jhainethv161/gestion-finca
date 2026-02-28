package co.edu.uniquindio.gestion_finca.servicios;

import co.edu.uniquindio.gestion_finca.dto.VariedadCafeDto;
import co.edu.uniquindio.gestion_finca.entidades.VariedadCafe;
import co.edu.uniquindio.gestion_finca.repositorios.VariedadCafeRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GestionFincaService {

    @Autowired
    VariedadCafeRepositorio variedadCafeRepositorio;

    public void guardarVariedadCafe(VariedadCafeDto variedadCafeDto) {
        VariedadCafe variedadCafe = VariedadCafe.builder()
                .nombre(variedadCafeDto.getNombre())
                .origen(variedadCafeDto.getOrigen())
                .altitidOptima(variedadCafeDto.getAltitudOptima())
                .build();

        variedadCafeRepositorio.save(variedadCafe);
    }

    public List<VariedadCafeDto> obtenerVariedadesCafe() {

        List<VariedadCafe> variedadesCafe = variedadCafeRepositorio.findAll();

        return variedadesCafe.stream().map(varidadCafe -> VariedadCafeDto.builder()
                .nombre(varidadCafe.getNombre())
                .origen(varidadCafe.getOrigen())
                .altitudOptima(varidadCafe.getAltitidOptima())
                .build()).toList();
    }

}
