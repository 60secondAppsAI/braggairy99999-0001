package com.braggairy99999.dao;

import java.util.List;

import com.braggairy99999.dao.GenericDAO;
import com.braggairy99999.domain.Favorite;





public interface FavoriteDAO extends GenericDAO<Favorite, Integer> {
  
	List<Favorite> findAll();
	






}


