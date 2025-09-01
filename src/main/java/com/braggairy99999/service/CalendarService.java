package com.braggairy99999.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy99999.domain.Calendar;
import com.braggairy99999.dto.CalendarDTO;
import com.braggairy99999.dto.CalendarSearchDTO;
import com.braggairy99999.dto.CalendarPageDTO;
import com.braggairy99999.dto.CalendarConvertCriteriaDTO;
import com.braggairy99999.service.GenericService;
import com.braggairy99999.dto.common.RequestDTO;
import com.braggairy99999.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CalendarService extends GenericService<Calendar, Integer> {

	List<Calendar> findAll();

	ResultDTO addCalendar(CalendarDTO calendarDTO, RequestDTO requestDTO);

	ResultDTO updateCalendar(CalendarDTO calendarDTO, RequestDTO requestDTO);

    Page<Calendar> getAllCalendars(Pageable pageable);

    Page<Calendar> getAllCalendars(Specification<Calendar> spec, Pageable pageable);

	ResponseEntity<CalendarPageDTO> getCalendars(CalendarSearchDTO calendarSearchDTO);
	
	List<CalendarDTO> convertCalendarsToCalendarDTOs(List<Calendar> calendars, CalendarConvertCriteriaDTO convertCriteria);

	CalendarDTO getCalendarDTOById(Integer calendarId);







}





