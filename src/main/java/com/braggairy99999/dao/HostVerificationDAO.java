package com.braggairy99999.dao;

import java.util.List;

import com.braggairy99999.dao.GenericDAO;
import com.braggairy99999.domain.HostVerification;





public interface HostVerificationDAO extends GenericDAO<HostVerification, Integer> {
  
	List<HostVerification> findAll();
	






}


