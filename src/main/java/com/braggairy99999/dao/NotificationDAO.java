package com.braggairy99999.dao;

import java.util.List;

import com.braggairy99999.dao.GenericDAO;
import com.braggairy99999.domain.Notification;





public interface NotificationDAO extends GenericDAO<Notification, Integer> {
  
	List<Notification> findAll();
	






}


