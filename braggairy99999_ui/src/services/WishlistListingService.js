import http from "../http-common"; 

class WishlistListingService {
  getAllWishlistListings(searchDTO) {
    console.log(searchDTO)
    return this.getRequest(`/wishlistListing/wishlistListings`, searchDTO);
  }
 

  get(wishlistListingId) {
    return this.getRequest(`/wishlistListing/${wishlistListingId}`, null);
  }

  findByField(matchData) {
    return this.getRequest(`/wishlistListing?field=${matchData}`, null);
  }

  addWishlistListing(data) {
    return http.post("/wishlistListing/addWishlistListing", data);
  }

  update(data) {
  	return http.post("/wishlistListing/updateWishlistListing", data);
  }
  
  uploadImage(data,wishlistListingId) {
  	return http.postForm("/wishlistListing/uploadImage/"+wishlistListingId, data);
  }




	postRequest(url, data) {
		return http.post(url, data);
      };

	getRequest(url, params) {
        return http.get(url, {
        	params: params
        });
    };

}

export default new WishlistListingService();
