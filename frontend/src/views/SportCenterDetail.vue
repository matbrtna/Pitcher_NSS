<template>
  <div class="surface-section px-4 md:px-6 lg:px-8 mt-6">
    <div v-if="sport_center">
      <div class="overflow-hidden mb-5 background-image border-round" style="height: 300px"></div>
      <div class="text-900 font-bold text-4xl">Sportovní centrum Juliska</div>
      <div class="flex flex-row align-items-center mb-5">
        <i class="pi pi-map-marker mr-3"></i>
        <div class="flex flex-column">
          <p>{{ sport_center.address.street }}, {{ sport_center.address.houseNumber }}
            {{ sport_center.address.postalCode }} {{ sport_center.address.city }}</p>
        </div>
      </div>
      <h3>Rezervace</h3>
      <div class="flex align-items-center justify-content-center w-full min-h-full">
        <FieldReservation class="w-full" :fields="sport_center.fields"></FieldReservation>
      </div>
    </div>

    <div v-else>
      <p>Loading...</p>
    </div>
  </div>
</template>

<script>

import FieldReservation from "@/components/FieldReservation.vue";
import SportCenterService from "@/services/SportCenterService";

export default {
  components: {
    FieldReservation
  },
  data() {
    return {
      sport_center: null
    };
  },
  created() {
    const sportCenterId = this.$route.params.id;
    this.fetchSportCenterById(sportCenterId);
  },
  methods: {
    fetchSportCenterById(sportCenterId) {
      SportCenterService.getSportCenterById(sportCenterId)
          .then(response => {
            this.sport_center = response.data;
            console.log("Fetchnuté sportovní centrum:", response.data)
          })
          .catch(error => {
            console.error("Error při fetchování sportovního centra:", error)
          })
    }
  }
}

</script>

<style scoped>
.background-image {
  background-image: url('@/assets/images/pexels-mike-468229-1171084.jpg');
  background-size: cover;
  background-position: center;
  width: 100%;
}

</style>