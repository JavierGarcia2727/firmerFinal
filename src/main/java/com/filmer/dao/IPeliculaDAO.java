package com.filmer.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.filmer.entities.Pelicula;

@Repository
public interface IPeliculaDAO extends JpaRepository<Pelicula, Long>{

}
