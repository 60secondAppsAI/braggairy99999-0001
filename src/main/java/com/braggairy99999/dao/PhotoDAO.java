package com.braggairy99999.dao;

import java.util.List;

import com.braggairy99999.dao.GenericDAO;
import com.braggairy99999.domain.Photo;





public interface PhotoDAO extends GenericDAO<Photo, Integer> {
  
	List<Photo> findAll();
	






}


