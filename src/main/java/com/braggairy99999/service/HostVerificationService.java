package com.braggairy99999.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy99999.domain.HostVerification;
import com.braggairy99999.dto.HostVerificationDTO;
import com.braggairy99999.dto.HostVerificationSearchDTO;
import com.braggairy99999.dto.HostVerificationPageDTO;
import com.braggairy99999.dto.HostVerificationConvertCriteriaDTO;
import com.braggairy99999.service.GenericService;
import com.braggairy99999.dto.common.RequestDTO;
import com.braggairy99999.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HostVerificationService extends GenericService<HostVerification, Integer> {

	List<HostVerification> findAll();

	ResultDTO addHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO);

	ResultDTO updateHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO);

    Page<HostVerification> getAllHostVerifications(Pageable pageable);

    Page<HostVerification> getAllHostVerifications(Specification<HostVerification> spec, Pageable pageable);

	ResponseEntity<HostVerificationPageDTO> getHostVerifications(HostVerificationSearchDTO hostVerificationSearchDTO);
	
	List<HostVerificationDTO> convertHostVerificationsToHostVerificationDTOs(List<HostVerification> hostVerifications, HostVerificationConvertCriteriaDTO convertCriteria);

	HostVerificationDTO getHostVerificationDTOById(Integer hostVerificationId);







}





