package com.braggairy99999.dao;

import java.util.List;

import com.braggairy99999.dao.GenericDAO;
import com.braggairy99999.domain.Wishlist;





public interface WishlistDAO extends GenericDAO<Wishlist, Integer> {
  
	List<Wishlist> findAll();
	






}


