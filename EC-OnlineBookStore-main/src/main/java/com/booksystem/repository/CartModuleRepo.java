package com.booksystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.booksystem.entity.BooksModule;
import com.booksystem.entity.CartModule;
import com.booksystem.entity.Customer;

public interface CartModuleRepo extends JpaRepository<CartModule, Long>{

	CartModule findByCustomerAndBooksModule(Customer customer, BooksModule booksModule);


}
