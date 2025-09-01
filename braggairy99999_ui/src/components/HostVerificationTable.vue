
<template>
  <div class="content">
    <div class="row">
      <div class="col-12">
        <card>
          <template slot="header">
            <div class="row justify-content-between align-items-between mx-3">

              <h5 class="card-title">Host Verifications</h5>
              
              <div>
                  <base-button class="btn btn-primary" @click="modalHostVerifications = true">Add</base-button>
	              <base-button class="btn btn-primary" @click="toggleView">Toggle View</base-button>
              </div>
              
              <modal :show.sync="modalHostVerifications">
                <template slot="header">
                  <h5 class="modal-title" id="exampleModalLabel">Add HostVerification</h5>
                </template>
                <div>
                  <form @submit.prevent>
  <base-input label="HostVerificationId" type="text" placeholder="Enter HostVerificationId" v-model="hostVerificationToAdd.hostVerificationId"></base-input>
  <base-input label="DocumentType" type="text" placeholder="Enter DocumentType" v-model="hostVerificationToAdd.documentType"></base-input>
  <base-input label="Verified" type="text" placeholder="Enter Verified" v-model="hostVerificationToAdd.verified"></base-input>
                  </form>
                </div>
                <template slot="footer">
                  <base-button type="primary" @click="handleAddSubmitted()">Save</base-button>
                </template>
              </modal>
            </div>
          </template>
<div>
          <span class="table-title">HostVerifications</span>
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
            <a-table :columns="columnsBound" :data-source="hostVerifications" :row-key="record => record.HostVerificationId" :pagination="false"
              :loading="searchLoading" @change="onTableChange" :scroll="{ x: 'max-content' }">

	              <template slot="hostVerificationId" slot-scope="dataIndex">
	              	<router-link  :to="`/hostVerification/${dataIndex}`"><a >{{ dataIndex }}</a></router-link>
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
            <HostVerificationPictureView :hostVerifications="hostVerifications" />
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
import HostVerificationService from "../services/HostVerificationService";
import { ASelect, ASelectOption, AButton, Table, Pagination } from "ant-design-vue";
import HostVerificationPictureView from './HostVerificationPictureView.vue';
import { formatDate, formatTime, formatCurrency, buildColumnsBound, toggleView, onTableChange, handleSizeChange, initializeColumns } from "@/utils/tvHelpers";


const hostVerificationsColumns = [
  "hostVerificationId",
  "hostVerificationId"
]

export default {
  props: {
    hostVerifications: {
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
    HostVerificationPictureView
  },

  data() {
    return {
      modalHostVerifications: false,
        isTableView: false,

      columns: [
        {
          title: 'Host Verification Id',
		dataIndex: 'hostVerificationId',
          visible: true,
          scopedSlots: { customRender: 'hostVerificationId' },
          sorter: true
          //sorter: (a, b) => a.hostVerificationId - b.hostVerificationId,
          //sorter: (a, b) => a.hostVerificationId.localeCompare(b.hostVerificationId),
        },
        {
          title: 'Document Type',
		dataIndex: 'documentType',
          visible: true,
          scopedSlots: { customRender: 'documentType' },
          sorter: true
          //sorter: (a, b) => a.documentType - b.documentType,
          //sorter: (a, b) => a.documentType.localeCompare(b.documentType),
        },
        {
          title: 'Verified',
		dataIndex: 'verified',
          visible: true,
          scopedSlots: { customRender: 'verified' },
          sorter: true
          //sorter: (a, b) => a.verified - b.verified,
          //sorter: (a, b) => a.verified.localeCompare(b.verified),
        },
      ],
			pagination: {
				current: 1,
				pageSize: 10,
				total: 0,
				showSizeChanger: true,
				showQuickJumper: true,
				showTotal: (total) => `Total ${total} hostVerifications`,
			},

			hostVerifications: [],
			hostVerificationToAdd: {},

			hostVerificationsTable: {
				columns: [...hostVerificationsColumns],
				data: [],
			},

			// New properties for sorting and searching
			sortBy: 'hostVerificationId',           // Column to sort by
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
			this.$root.$emit('searchQueryForHostVerificationsChanged', this.searchQuery);
		},
		onSearch(value) {
			console.log(value);
			this.searchQuery = value; // Update searchQuery when the user types
		},

		async renderHostVerificationsTable() {
			this.searchLoading = true; // Set searchLoading to true while fetching data
			this.searchLoading = false;
			
			this.pagination.total = this.totalElements;
			this.pagination.current = this.page;
			
			let hostVerificationsTableData = [];
			for (let i = 0; i < this.hostVerifications.length; i++) {
				hostVerificationsTableData.push({
					id: i,
					hostVerificationId: this.hostVerifications[i].hostVerificationId,
					hostVerificationId: this.hostVerifications[i].hostVerificationId,
				});
			}
			this.searchLoading = false;
		},

		async emitPageRequest() {
			this.$emit('get-all-host-verifications', this.sortBy, this.sortOrder, this.requestPage, this.requestPageSize);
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
	      this.modalHostVerifications = false;
	
	      const currentDate = new Date().getTime();
	      this.hostVerificationToAdd.created = currentDate;
	
	      const jsonData = JSON.stringify(this.hostVerificationToAdd);
	      console.log(jsonData);
	      
	      const res = await HostVerificationService.addHostVerification(jsonData);
	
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
	    this.renderHostVerificationsTable();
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

.hostVerification-link {
	color: #11ba81;
}

</style>
