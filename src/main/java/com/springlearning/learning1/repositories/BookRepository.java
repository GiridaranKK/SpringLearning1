package com.springlearning.learning1.repositories;

import org.springframework.data.repository.CrudRepository;

import com.springlearning.learning1.domain.Book;

public interface BookRepository extends CrudRepository<Book, Long>{

}
