package com.springlearning.learning1.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.springlearning.learning1.services.BookService;

@Controller
public class BookController {

	private final BookService bookService;

	public BookController(BookService bookService) {
		super();
		this.bookService = bookService;
	}
	
	@RequestMapping("/books")
	public String getBooks(Model model) {
		model.addAttribute("Books", bookService.findAll());
		return "books";
		
	}
}
