<template>

<!--    <div class="fields-list">-->
<!--      <FieldCard v-for="field in fields" :key="field.field_id" :field="field" />-->
<!--    </div>-->

  <div class="sport-center-list-wrapper">
    <div class="p-card">
      <div class="p-card-header">
        <h2>Filtrování</h2>
      </div>
    </div>
    <div class="p-card sport-center-list">
      <SportCenterCard v-for="sport_center in sport_centers" :key="sport_center.sportCenterId" :sport_center="sport_center"/>
    </div>
  </div>
</template>

<script>
// import FieldCard from '@/components/SportCenterCard.vue';
import SportCenterService from "@/services/SportCenterService";
import SportCenterCard from "@/components/SportCenterCard.vue";

export default {
  components: {
    SportCenterCard
  },
  data() {
    return {
      sport_centers: [],
    };
  },
  methods: {
    fetchSportCenters(){
      SportCenterService.getAllSportCenters().then(response => {
        this.sport_centers = response.data;
        console.log(this.sport_centers);
      }).catch(error => {
            console.error("Error při fetchování dat: ", error)
        });
    },
  },
  created() {
    this.fetchSportCenters();
  }
};
</script>

<style scoped>

.sport-center-list-wrapper{
  padding-left:60px;
  padding-right:60px;
  padding-top:30px;
  display:flex;
  flex-direction:column;
  gap:40px
}

.sport-center-list {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 30px;
  padding:30px;
}
</style>