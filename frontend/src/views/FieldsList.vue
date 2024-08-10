<template>
  <div>
    <h1>Fields List</h1>
    <div class="fields-list">
      <FieldCard v-for="field in fields" :key="field.field_id" :field="field" />
    </div>
  </div>
</template>

<script>
import FieldCard from '@/components/FieldCard.vue';
import FieldService from "@/services/FieldService";

export default {
  components: {
    FieldCard,
  },
  data() {
    return {
      fields: [],
    };
  },
  methods: {
    fetchFields(){
      FieldService.getAllFields().then(response => {
        this.fields = response.data;
        console.log(this.fields);
      }).catch(error => {
            console.error("Error při fetchování dat: ", error)
        });
    },
  },
  created() {
    this.fetchFields();
  }
};
</script>

<style scoped>
.fields-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 20px;
}
</style>