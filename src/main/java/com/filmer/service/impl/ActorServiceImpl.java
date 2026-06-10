package com.filmer.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.filmer.dao.IActorDAO;
import com.filmer.entities.Actor;
import com.filmer.service.IActorService;

@Service
public class ActorServiceImpl implements IActorService{

	@Autowired
	private IActorDAO actorDao;
	
	
	@Override
	public Void saveActor(Actor actor) {
		actorDao.save(actor);
		return null;
	}

}
