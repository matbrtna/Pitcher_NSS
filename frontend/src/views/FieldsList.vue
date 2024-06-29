<template>
  <div>
    <h1>Fields List</h1>
    <div class="fields-list">
      <FieldCard v-for="field in fields" :key="field.id" :field="field" />
    </div>
  </div>
</template>

<script>
import FieldCard from '@/components/FieldCard.vue';

export default {
  components: {
    FieldCard,
  },
  data() {
    return {
      fields: [
        {
          id: 1,
          name: 'Field 1',
          description: 'Lorem ipsum dolor sit amet, consectetur adipiscing elit.',
          location: 'City A',
          capacity: 100,
        },
        {
          id: 2,
          name: 'Field 2',
          description: 'Pellentesque habitant morbi tristique senectus et netus et malesuada fames ac turpis egestas.',
          location: 'City B',
          capacity: 80,
        },
        // Další hřiště...
      ],
    };
  },
};
</script>

<style scoped>
.fields-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 20px;
}
</style>