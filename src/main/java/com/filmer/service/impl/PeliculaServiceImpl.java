package com.filmer.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.filmer.dao.IPeliculaDAO;
import com.filmer.entities.Pelicula;
import com.filmer.service.IPeliculaService;
@Service
public class PeliculaServiceImpl implements IPeliculaService{

	
	@Autowired
	private IPeliculaDAO peliculaDAO;
	
	@Override
	public void save(Pelicula pelicula) {
		peliculaDAO.save(pelicula);
		
	}

}
