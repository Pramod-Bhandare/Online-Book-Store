package com.booksystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.booksystem.entity.BooksExcelFile;

public interface BooksExcelFileRepo  extends JpaRepository<BooksExcelFile, Long>{

}
