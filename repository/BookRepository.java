package com.library.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.library.entity.AddBookDetails;

public interface BookRepository extends JpaRepository<AddBookDetails, Integer>{

}
