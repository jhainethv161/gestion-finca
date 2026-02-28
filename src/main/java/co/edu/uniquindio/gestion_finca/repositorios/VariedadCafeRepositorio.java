package co.edu.uniquindio.gestion_finca.repositorios;

import co.edu.uniquindio.gestion_finca.entidades.VariedadCafe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VariedadCafeRepositorio extends JpaRepository<VariedadCafe, Long> {

}
