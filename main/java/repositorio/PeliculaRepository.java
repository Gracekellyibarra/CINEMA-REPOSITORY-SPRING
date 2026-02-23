package repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Modelo.Pelicula;

@Repository("PeliculaRepository")
public interface PeliculaRepository extends JpaRepository<Pelicula, Integer> {

}
