package com.braggairy99999.dao;

import java.util.List;

import com.braggairy99999.dao.GenericDAO;
import com.braggairy99999.domain.Payment;





public interface PaymentDAO extends GenericDAO<Payment, Integer> {
  
	List<Payment> findAll();
	






}


