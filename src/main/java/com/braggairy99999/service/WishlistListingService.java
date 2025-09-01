package com.braggairy99999.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.braggairy99999.domain.WishlistListing;
import com.braggairy99999.dto.WishlistListingDTO;
import com.braggairy99999.dto.WishlistListingSearchDTO;
import com.braggairy99999.dto.WishlistListingPageDTO;
import com.braggairy99999.dto.WishlistListingConvertCriteriaDTO;
import com.braggairy99999.service.GenericService;
import com.braggairy99999.dto.common.RequestDTO;
import com.braggairy99999.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface WishlistListingService extends GenericService<WishlistListing, Integer> {

	List<WishlistListing> findAll();

	ResultDTO addWishlistListing(WishlistListingDTO wishlistListingDTO, RequestDTO requestDTO);

	ResultDTO updateWishlistListing(WishlistListingDTO wishlistListingDTO, RequestDTO requestDTO);

    Page<WishlistListing> getAllWishlistListings(Pageable pageable);

    Page<WishlistListing> getAllWishlistListings(Specification<WishlistListing> spec, Pageable pageable);

	ResponseEntity<WishlistListingPageDTO> getWishlistListings(WishlistListingSearchDTO wishlistListingSearchDTO);
	
	List<WishlistListingDTO> convertWishlistListingsToWishlistListingDTOs(List<WishlistListing> wishlistListings, WishlistListingConvertCriteriaDTO convertCriteria);

	WishlistListingDTO getWishlistListingDTOById(Integer wishlistListingId);







}





