package com.booksystem.service;

import java.util.List;

import com.booksystem.entity.BooksModule;

public interface BooksService {

	BooksModule custmerSaveBooks(BooksModule booksModule);

	List<BooksModule> custmergetAllBooks();

	BooksModule getByCustmerBookid(Long id);

}
