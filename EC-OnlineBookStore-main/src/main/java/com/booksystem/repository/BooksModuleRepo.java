package com.booksystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.booksystem.entity.BooksModule;

public interface BooksModuleRepo extends JpaRepository<BooksModule, Long>{

}
