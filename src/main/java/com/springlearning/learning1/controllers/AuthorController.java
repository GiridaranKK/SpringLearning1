package com.springlearning.learning1.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.springlearning.learning1.services.AuthorService;


@Controller
public class AuthorController {

	private final AuthorService authorService;

	public AuthorController(AuthorService authorService) {
		super();
		this.authorService = authorService;
	}
	
	@RequestMapping("/authors")
	public String findAllAuthor(Model model) {
		model.addAttribute("Authors", authorService.findall());
		return "authors";
		
	}
}
