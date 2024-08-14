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
      <div class="p-card-body">
        <p>Obsah</p>
      </div>
    </div>
  </div>
</template>

<script>
// import FieldCard from '@/components/FieldCard.vue';
import FieldService from "@/services/FieldService";

export default {
  components: {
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

.sport-center-list-wrapper{
  margin:60px;
  display:flex;
  flex-direction:column;
  gap:40px
}

.sport-center-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 20px;
}
</style>