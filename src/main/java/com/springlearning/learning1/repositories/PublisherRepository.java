package com.springlearning.learning1.repositories;

import org.springframework.data.repository.CrudRepository;

import com.springlearning.learning1.domain.Publisher;

public interface PublisherRepository extends CrudRepository<Publisher, Long>{

}
