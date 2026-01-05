package com.springlearning.learning1.repositories;

import org.springframework.data.repository.CrudRepository;

import com.springlearning.learning1.domain.Author;

public interface AuthorRepository extends CrudRepository<Author, Long>{

}
