package com.booksystem.service;

import java.util.List;

import com.booksystem.entity.Ratings;
import com.booksystem.model.RatingsDto;

public interface RatingService {


	public Ratings createRatingRivews(RatingsDto ratingsDto);

	public List<Ratings> getByAllReview();

}
