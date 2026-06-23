package com.filmer.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.filmer.entities.Actor;
import com.filmer.entities.Pelicula;
import com.filmer.service.IActorService;

@Controller
@RequestMapping("/actors")
//@SessionAttributes("peliParaActor")
@SessionAttributes("peliParaActor")
public class ActorController {
//	redirect:/actors/actors-form
	@Autowired
	private IActorService actorService;

	@GetMapping("/actors-form")
	public String actorsForm(Actor actor, Model model, @ModelAttribute("peliParaActor") Pelicula pelicula) {

		System.out.println("==================== xx =============== /actors-form ");

		model.addAttribute("actor", new Actor());
		model.addAttribute("film", pelicula);
		System.out.println("=====================  zzz ============== /actors-form "+pelicula);
		return "/admin/actorsForm";
	}


@PostMapping("/save")
	public String saveActors(Actor actor, RedirectAttributes redirect, Model model,
			@ModelAttribute("peliParaActor") Pelicula pelicula) {
	System.out.println("============== sxxx===================== /save ");
	
	actorService.saveActor(actor);
		
		redirect.addFlashAttribute("actorGuardado", "Actor guardado");
		
		return "redirect:/actors/actors-form";
	}
}