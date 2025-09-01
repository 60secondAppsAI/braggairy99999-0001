package com.braggairy99999.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.braggairy99999.dao.GenericDAO;
import com.braggairy99999.service.GenericService;
import com.braggairy99999.service.impl.GenericServiceImpl;
import com.braggairy99999.dao.WishlistListingDAO;
import com.braggairy99999.domain.WishlistListing;
import com.braggairy99999.dto.WishlistListingDTO;
import com.braggairy99999.dto.WishlistListingSearchDTO;
import com.braggairy99999.dto.WishlistListingPageDTO;
import com.braggairy99999.dto.WishlistListingConvertCriteriaDTO;
import com.braggairy99999.dto.common.RequestDTO;
import com.braggairy99999.dto.common.ResultDTO;
import com.braggairy99999.service.WishlistListingService;
import com.braggairy99999.util.ControllerUtils;





@Service
public class WishlistListingServiceImpl extends GenericServiceImpl<WishlistListing, Integer> implements WishlistListingService {

    private final static Logger logger = LoggerFactory.getLogger(WishlistListingServiceImpl.class);

	@Autowired
	WishlistListingDAO wishlistListingDao;

	


	@Override
	public GenericDAO<WishlistListing, Integer> getDAO() {
		return (GenericDAO<WishlistListing, Integer>) wishlistListingDao;
	}
	
	public List<WishlistListing> findAll () {
		List<WishlistListing> wishlistListings = wishlistListingDao.findAll();
		
		return wishlistListings;	
		
	}

	public ResultDTO addWishlistListing(WishlistListingDTO wishlistListingDTO, RequestDTO requestDTO) {

		WishlistListing wishlistListing = new WishlistListing();

		wishlistListing.setWishlistListingId(wishlistListingDTO.getWishlistListingId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		wishlistListing = wishlistListingDao.save(wishlistListing);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<WishlistListing> getAllWishlistListings(Pageable pageable) {
		return wishlistListingDao.findAll(pageable);
	}

	public Page<WishlistListing> getAllWishlistListings(Specification<WishlistListing> spec, Pageable pageable) {
		return wishlistListingDao.findAll(spec, pageable);
	}

	public ResponseEntity<WishlistListingPageDTO> getWishlistListings(WishlistListingSearchDTO wishlistListingSearchDTO) {
	
			Integer wishlistListingId = wishlistListingSearchDTO.getWishlistListingId(); 
 			String sortBy = wishlistListingSearchDTO.getSortBy();
			String sortOrder = wishlistListingSearchDTO.getSortOrder();
			String searchQuery = wishlistListingSearchDTO.getSearchQuery();
			Integer page = wishlistListingSearchDTO.getPage();
			Integer size = wishlistListingSearchDTO.getSize();

	        Specification<WishlistListing> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, wishlistListingId, "wishlistListingId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<WishlistListing> wishlistListings = this.getAllWishlistListings(spec, pageable);
		
		//System.out.println(String.valueOf(wishlistListings.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(wishlistListings.getTotalPages()));
		
		List<WishlistListing> wishlistListingsList = wishlistListings.getContent();
		
		WishlistListingConvertCriteriaDTO convertCriteria = new WishlistListingConvertCriteriaDTO();
		List<WishlistListingDTO> wishlistListingDTOs = this.convertWishlistListingsToWishlistListingDTOs(wishlistListingsList,convertCriteria);
		
		WishlistListingPageDTO wishlistListingPageDTO = new WishlistListingPageDTO();
		wishlistListingPageDTO.setWishlistListings(wishlistListingDTOs);
		wishlistListingPageDTO.setTotalElements(wishlistListings.getTotalElements());
		return ResponseEntity.ok(wishlistListingPageDTO);
	}

	public List<WishlistListingDTO> convertWishlistListingsToWishlistListingDTOs(List<WishlistListing> wishlistListings, WishlistListingConvertCriteriaDTO convertCriteria) {
		
		List<WishlistListingDTO> wishlistListingDTOs = new ArrayList<WishlistListingDTO>();
		
		for (WishlistListing wishlistListing : wishlistListings) {
			wishlistListingDTOs.add(convertWishlistListingToWishlistListingDTO(wishlistListing,convertCriteria));
		}
		
		return wishlistListingDTOs;

	}
	
	public WishlistListingDTO convertWishlistListingToWishlistListingDTO(WishlistListing wishlistListing, WishlistListingConvertCriteriaDTO convertCriteria) {
		
		WishlistListingDTO wishlistListingDTO = new WishlistListingDTO();
		
		wishlistListingDTO.setWishlistListingId(wishlistListing.getWishlistListingId());

	

		
		return wishlistListingDTO;
	}

	public ResultDTO updateWishlistListing(WishlistListingDTO wishlistListingDTO, RequestDTO requestDTO) {
		
		WishlistListing wishlistListing = wishlistListingDao.getById(wishlistListingDTO.getWishlistListingId());

		wishlistListing.setWishlistListingId(ControllerUtils.setValue(wishlistListing.getWishlistListingId(), wishlistListingDTO.getWishlistListingId()));



        wishlistListing = wishlistListingDao.save(wishlistListing);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public WishlistListingDTO getWishlistListingDTOById(Integer wishlistListingId) {
	
		WishlistListing wishlistListing = wishlistListingDao.getById(wishlistListingId);
			
		
		WishlistListingConvertCriteriaDTO convertCriteria = new WishlistListingConvertCriteriaDTO();
		return(this.convertWishlistListingToWishlistListingDTO(wishlistListing,convertCriteria));
	}







}
