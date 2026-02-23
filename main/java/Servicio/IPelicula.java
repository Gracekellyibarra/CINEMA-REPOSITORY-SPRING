package Servicio;

import java.util.List;

import Modelo.Pelicula;

public interface IPelicula {
	
	Pelicula save(Pelicula p);
	
	List<Pelicula> getAllPelicula();
	
	Pelicula getPeliculaById(Integer id);
	
	void deletePeliculaById(long id);

    public Pelicula getPeliculaById(Long id);
	

}
