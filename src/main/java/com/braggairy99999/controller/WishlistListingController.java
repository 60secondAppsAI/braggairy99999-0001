package com.braggairy99999.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.braggairy99999.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.braggairy99999.domain.WishlistListing;
import com.braggairy99999.dto.WishlistListingDTO;
import com.braggairy99999.dto.WishlistListingSearchDTO;
import com.braggairy99999.dto.WishlistListingPageDTO;
import com.braggairy99999.service.WishlistListingService;
import com.braggairy99999.dto.common.RequestDTO;
import com.braggairy99999.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/wishlistListing")
@RestController
public class WishlistListingController {

	private final static Logger logger = LoggerFactory.getLogger(WishlistListingController.class);

	@Autowired
	WishlistListingService wishlistListingService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<WishlistListing> getAll() {

		List<WishlistListing> wishlistListings = wishlistListingService.findAll();
		
		return wishlistListings;	
	}

	@GetMapping(value = "/{wishlistListingId}")
	@ResponseBody
	public WishlistListingDTO getWishlistListing(@PathVariable Integer wishlistListingId) {
		
		return (wishlistListingService.getWishlistListingDTOById(wishlistListingId));
	}

 	@RequestMapping(value = "/addWishlistListing", method = RequestMethod.POST)
	public ResponseEntity<?> addWishlistListing(@RequestBody WishlistListingDTO wishlistListingDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = wishlistListingService.addWishlistListing(wishlistListingDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/wishlistListings")
	public ResponseEntity<WishlistListingPageDTO> getWishlistListings(WishlistListingSearchDTO wishlistListingSearchDTO) {
 
		return wishlistListingService.getWishlistListings(wishlistListingSearchDTO);
	}	

	@RequestMapping(value = "/updateWishlistListing", method = RequestMethod.POST)
	public ResponseEntity<?> updateWishlistListing(@RequestBody WishlistListingDTO wishlistListingDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = wishlistListingService.updateWishlistListing(wishlistListingDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
