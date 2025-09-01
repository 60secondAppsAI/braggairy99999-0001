<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card class="card-plain">
          <!-- <template slot="header">
            <h4 class="card-title">Table on Plain Background</h4>
            <p class="category">Here is a subtitle for this table</p>
          </template>-->
          <div class="table-full-width text-left">
            <wishlistListing-table
            v-if="wishlistListings && wishlistListings.length > 0"
				:title="table1.title"
				:sub-title="table1.subTitle"
				:wishlistListings="wishlistListings"
				:totalElements="totalElements"
				:page="page"
				:columns="table1.columns"
 				@get-all-wishlist-listings="getAllWishlistListings"
             >

            </wishlistListing-table>
          </div>
        </card>
      </div>

    </div>
  </div>
</template>
<script>
import { Card } from "@/components/Card";

import WishlistListingTable from "@/components/WishlistListingTable";
import WishlistListingService from "../services/WishlistListingService";

const tableColumns = [];
const tableData = [
];

export default {
  components: {
    Card,
    WishlistListingTable,
  },
  data() {
    return {
      wishlistListings: [],
	  totalElements: 0,
      page: 0,
      searchQuery: '',     
      table1: {
        title: "Simple Table",
        columns: [...tableColumns],
        data: [...tableData],
      },
    };
  },
  methods: {
    async getAllWishlistListings(sortBy='wishlistListingId',sortOrder='desc',page="0",size="10") {
      try {
        try {
			const searchDTO = {
				sortBy: sortBy, 
				sortOrder: sortOrder, 
				searchQuery: this.searchQuery,
				page: page, 
				size: size
			};
	        let response = await WishlistListingService.getAllWishlistListings(searchDTO);
	        if (!response.data.empty) {
		        if (response.data.wishlistListings.length) {
					this.wishlistListings = response.data.wishlistListings;
				}
      			this.totalElements = response.data.totalElements;
      			this.page = response.data.page;
	        }
        } catch (error) {
          console.error("Error fetching wishlistListings:", error);
        }
        
      } catch (error) {
        console.error("Error fetching wishlistListing details:", error);
      }
    },
  },
  mounted() {
    this.getAllWishlistListings();
  },
  created() {
    this.$root.$on('searchQueryForWishlistListingsChanged', (searchQuery) => {
    	this.searchQuery = searchQuery;
    	this.getAllWishlistListings();
    }),
    this.$root.$on('selectedPageSizeChanged', (selectedPageSizeChanged) => {
    	this.pageSize = selectedPageSizeChanged;
    	this.page = 0;
    	this.getAllWishlistListings('wishlistListingId', 'desc', this.page, this.pageSize);
    })
  }
};
</script>
<style></style>
