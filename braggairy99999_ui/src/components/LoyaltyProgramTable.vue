
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Loyalty Programs</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalLoyaltyPrograms = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalLoyaltyPrograms">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add LoyaltyProgram</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="LoyaltyProgramId" type="text" placeholder="Enter LoyaltyProgramId" v-model="loyaltyProgramToAdd.loyaltyProgramId"></base-input>
  <base-input label="Points" type="text" placeholder="Enter Points" v-model="loyaltyProgramToAdd.points"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">LoyaltyPrograms</span>
          <span>({{this.totalElements}})</span>
          <span><a-pagination
				      :current="pagination.current"
				      :total="pagination.total"
				      :pageSize="pagination.pageSize"
				      @change="onTableChange"
				      show-size-changer
				      :pageSizeOptions="['5','10', '20', '30', '40']"
				      @showSizeChange="handleSizeChange"
				    /></span>
</div>
			<div class="toggle-view">
				<base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
			</div>

          <!-- Conditionally render the view based on the 'isTableView' flag -->
          <div v-if="isTableView">
            <!-- Render the existing Table View -->
            <a-table :columns="columnsBound" :data-source="loyaltyPrograms" :row-key="record => record.LoyaltyProgramId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="loyaltyProgramId" slot-scope="dataIndex">
	              	<router-link  :to="`/loyaltyProgram/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
	              </template>



             <template slot="lastModified" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="createdOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="endedOn" slot-scope="dataIndex">
              	{{ formatTime(dataIndex) }}
              </template>
              <template slot="blackOutStartDate" slot-scope="dataIndex">
              	{{ formatDate(dataIndex) }}
              </template>
            </a-table>
          </div>
          <div v-else>
            <!-- Render the Picture View  -->
            <LoyaltyProgramPictureView :loyaltyPrograms="loyaltyPrograms" />
          </div>

        </card>
      </div>
    </div>

  </div>
</template>

<script>
import Modal from "@/components/Modal";
import BaseButton from "@/components/BaseButton";
import BaseInput from "@/components/BaseInput";
import NotificationTemplate from "@/pages/Notifications/NotificationTemplate";
import { Card } from "@/components/Card";
import LoyaltyProgramService from "../services/LoyaltyProgramService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import LoyaltyProgramPictureView from './LoyaltyProgramPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const loyaltyProgramsColumns = [
  "loyaltyProgramId",
  "loyaltyProgramId"
]

export default {
  props: {
    loyaltyPrograms: {
      type: Array,
      required: true,
    },
    totalElements: {
      type: Number,
      required: true,
    },
    page: {
      type: Number,
      required: true,
    },
  },
  components: {
    Card,
    Modal,
    BaseButton,
    BaseInput,
    Table,

    Pagination,
    LoyaltyProgramPictureView
  },

  data() {
    return {
      modalLoyaltyPrograms: false,
        isTableView: false,

      columns: [
        {
          title: 'Loyalty Program Id',
		dataIndex: 'loyaltyProgramId',
          visible: true,
          scopedSlots: { customRender: 'loyaltyProgramId' },
          sorter: true
          //sorter: (a, b) => a.loyaltyProgramId - b.loyaltyProgramId,
          //sorter: (a, b) => a.loyaltyProgramId.localeCompare(b.loyaltyProgramId),
        },
        {
          title: 'Points',
		dataIndex: 'points',
          visible: true,
          scopedSlots: { customRender: 'points' },
          sorter: true
          //sorter: (a, b) => a.points - b.points,
          //sorter: (a, b) => a.points.localeCompare(b.points),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} loyaltyPrograms`,
			},

			loyaltyPrograms: [],
			loyaltyProgramToAdd: {},

			loyaltyProgramsTable: {
				columns: [...loyaltyProgramsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'loyaltyProgramId',           // Column to sort by
			sortOrder: 'desc',     // Sort order (asc or desc)
			searchQuery: '',      // Search query
			searchLoading: false, // Initialize searchLoading property

			requestPageSize: null,
			requestPage: null,
		};
	},

	watch: {
		searchQuery: {
			handler: "handleSearchQueryChanged", // Call the fetchData method when searchQuery changes
			immediate: true, // Trigger immediately when the component is mounted
		},
		page(newPage) {
			this.pagination.current = newPage;
		},
		totalElements(newTotal) {
			this.pagination.total = newTotal;
		},
		pageSize(newSize) {
			this.pagination.pageSize = newSize;
		},
	},

	methods: {

		formatDate,
		formatTime,
	    formatCurrency,
		onTableChange,
		handleSizeChange,
		toggleView,
		initializeColumns,
  
		handleSearchQueryChanged() {
			console.log("handleSearchQueryChanged CALLED FROM @search")
			this.$root.$emit('searchQueryForLoyaltyProgramsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderLoyaltyProgramsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let loyaltyProgramsTableData = [];
			for (let i = 0; i < this.loyaltyPrograms.length; i++) {
				loyaltyProgramsTableData.push({
					id: i,
					loyaltyProgramId: this.loyaltyPrograms[i].loyaltyProgramId,
					loyaltyProgramId: this.loyaltyPrograms[i].loyaltyProgramId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-loyalty-programs', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
		},

	    routingToUserDetail(id) {
	      this.$router.push({ name: 'UserDetail', params: { userId: id.toString() }})
	    },
	    routingToListingDetail(id) {
	      this.$router.push({ name: 'ListingDetail', params: { listingId: id.toString() }})
	    },
	    routingToBookingDetail(id) {
	      this.$router.push({ name: 'BookingDetail', params: { bookingId: id.toString() }})
	    },
	    routingToPaymentDetail(id) {
	      this.$router.push({ name: 'PaymentDetail', params: { paymentId: id.toString() }})
	    },
	    routingToReviewDetail(id) {
	      this.$router.push({ name: 'ReviewDetail', params: { reviewId: id.toString() }})
	    },
	    routingToAmenityDetail(id) {
	      this.$router.push({ name: 'AmenityDetail', params: { amenityId: id.toString() }})
	    },
	    routingToLocationDetail(id) {
	      this.$router.push({ name: 'LocationDetail', params: { locationId: id.toString() }})
	    },
	    routingToMessageDetail(id) {
	      this.$router.push({ name: 'MessageDetail', params: { messageId: id.toString() }})
	    },
	    routingToWishlistDetail(id) {
	      this.$router.push({ name: 'WishlistDetail', params: { wishlistId: id.toString() }})
	    },
	    routingToWishlistListingDetail(id) {
	      this.$router.push({ name: 'WishlistListingDetail', params: { wishlistListingId: id.toString() }})
	    },
	    routingToCalendarDetail(id) {
	      this.$router.push({ name: 'CalendarDetail', params: { calendarId: id.toString() }})
	    },
	    routingToHostVerificationDetail(id) {
	      this.$router.push({ name: 'HostVerificationDetail', params: { hostVerificationId: id.toString() }})
	    },
	    routingToPhotoDetail(id) {
	      this.$router.push({ name: 'PhotoDetail', params: { photoId: id.toString() }})
	    },
	    routingToDiscountDetail(id) {
	      this.$router.push({ name: 'DiscountDetail', params: { discountId: id.toString() }})
	    },
	    routingToComplaintDetail(id) {
	      this.$router.push({ name: 'ComplaintDetail', params: { complaintId: id.toString() }})
	    },
	    routingToSupportTicketDetail(id) {
	      this.$router.push({ name: 'SupportTicketDetail', params: { supportTicketId: id.toString() }})
	    },
	    routingToNotificationDetail(id) {
	      this.$router.push({ name: 'NotificationDetail', params: { notificationId: id.toString() }})
	    },
	    routingToLoyaltyProgramDetail(id) {
	      this.$router.push({ name: 'LoyaltyProgramDetail', params: { loyaltyProgramId: id.toString() }})
	    },
	    routingToFavoriteDetail(id) {
	      this.$router.push({ name: 'FavoriteDetail', params: { favoriteId: id.toString() }})
	    },
	    routingToHostReviewDetail(id) {
	      this.$router.push({ name: 'HostReviewDetail', params: { hostReviewId: id.toString() }})
	    },
    
		async handleAddSubmitted() {
	      this.modalLoyaltyPrograms = false;
	
	      const currentDate = new Date().getTime();
	      this.loyaltyProgramToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.loyaltyProgramToAdd);
	      console.log(jsonData);
	      
	      const res = await LoyaltyProgramService.addLoyaltyProgram(jsonData);
	
	      if (res.status === 200) {
	        this.$notify({
	          component: NotificationTemplate,
	          icon: "tim-icons icon-bell-55",
	          type: "success",
	          timeout: 3000,
	        });
	      }
		},
	},
	computed: {
	    columnsBound() {
	      return buildColumnsBound(this.columns, this.sortBy, this.sortOrder);
	    }
	},
	mounted() {
	  	this.initializeColumns();
	    this.renderLoyaltyProgramsTable();
	}
};
</script>

<style>
.modal-dialog {
  margin-top: -300px;
}
.ant-table-row  {
	text-align: center;
}
.ant-table-thead th span {
	text-align: center;
	width: 100%
}
.ant-table-fixed td span {
    text-align: center;
}

.table-title {
	font-size: 1.75rem;
	font-weight: bold;
	font-style: italic;
	color: rgb(52, 152, 219); 
	text-align: left;
	padding: 0px 15px;
}

.loyaltyProgram-link {
	color: #11ba81;
}

</style>
