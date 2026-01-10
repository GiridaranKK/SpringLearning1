package com.springlearning.learning1.services;

import org.springframework.stereotype.Service;

import com.springlearning.learning1.domain.Author;
import com.springlearning.learning1.repositories.AuthorRepository;

@Service
public class AuthorServiceImpl implements AuthorService{
	
	private final AuthorRepository authorRepository;

	public AuthorServiceImpl(AuthorRepository authorRepository) {
		super();
		this.authorRepository = authorRepository;
	}

	@Override
	public Iterable<Author> findall() {
		return authorRepository.findAll();
	}

}
