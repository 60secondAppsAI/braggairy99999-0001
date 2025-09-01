package com.braggairy99999.dao;

import java.util.List;

import com.braggairy99999.dao.GenericDAO;
import com.braggairy99999.domain.Complaint;





public interface ComplaintDAO extends GenericDAO<Complaint, Integer> {
  
	List<Complaint> findAll();
	






}


