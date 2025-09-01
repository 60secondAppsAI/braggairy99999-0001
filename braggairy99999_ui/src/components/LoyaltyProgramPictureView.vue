<template> 


    <div>
        <div class="row card-container">
            <div class="col loyaltyProgram-card" v-for="loyaltyProgram in loyaltyPrograms" :key="loyaltyProgram.loyaltyProgramId">
                <div class="loyaltyProgram-info">
                
                         <div class="loyaltyProgram-image">
                            <img :src="require('@/assets/a01.png')" alt="LoyaltyProgram image" class="loyaltyProgram-img" />
                        </div>

        		<div class="loyaltyProgram-name"><a :href="'#loyaltyProgram/' +  loyaltyProgram.loyaltyProgramId"  target="_blank" class="loyaltyProgram-link">{{ loyaltyProgram.points }}</a></div>
		  	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        loyaltyPrograms: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.loyaltyProgram-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.loyaltyProgram-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.loyaltyProgram-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.loyaltyProgram-info {
    margin-top: 0px;
}

.loyaltyProgram-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.loyaltyProgram-details p {
    margin-top: 0px;
    text-align: left;
}

.loyaltyProgram-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.loyaltyProgram-image {
	height: 200px;

}

.loyaltyProgram-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
