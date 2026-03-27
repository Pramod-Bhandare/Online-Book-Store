package com.booksystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.booksystem.entity.Ratings;

public interface RatingsRepo extends JpaRepository<Ratings, Long>{

}
