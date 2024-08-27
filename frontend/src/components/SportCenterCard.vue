<template>
  <div class="shadow-2 p-4 surface-card border-round">
    <img src="../assets/images/pexels-mike-468229-1171084.jpg" alt="thumbnail" class="w-full mb-3">
    <div class="flex justify-content-between mb-3">
      <span class="font-bold text-xl text-primary uppercase">Sportovní centrum Juliska</span>
      <span>
        <i class="pi pi-star-fill text-yellow-500 mr-1"></i>
        <span class="font-medium">5.0</span>
      </span>
    </div>
    <div class="mb-3">
        <i class="pi pi-map-marker mr-1"></i>
        <span class="font-medium">Na Julisce 341</span>
    </div>
    <div class="flex justify-content-between mb-3">
      <span class="font-medium">Počet hřišť: {{sport_center.fields.length}}</span>
      <span class="font-medium">Od 150 Kč / hod</span>
    </div>
    <div>
      <RouterLink
          :to="`/sport-centers/${sport_center.sportCenterId}`"
          class="w-full"
      >
        <Button label="Zobrazit více" class="w-full" />
      </RouterLink>
    </div>
  </div>
</template>

<script>
import Button from "primevue/button";

export default {
  props: {
    sport_center: Object,
  },
  components: {
    Button
  },
};
</script>

<style scoped>
</style>