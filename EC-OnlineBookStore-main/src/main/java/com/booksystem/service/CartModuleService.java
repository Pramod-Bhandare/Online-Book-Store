package com.booksystem.service;

import com.booksystem.entity.CartModule;

public interface CartModuleService {

	public CartModule addToCart(Long custemerId, Long bookId, int quantity);

	public void deleteToCart(Long id);

}
