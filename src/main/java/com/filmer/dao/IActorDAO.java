package com.filmer.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.filmer.entities.Actor;

public interface IActorDAO extends JpaRepository<Actor, Long>{

}
