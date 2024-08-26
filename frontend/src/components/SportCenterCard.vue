<template>
  <div class="card">
    <div class="card-header">
      <h4>Nějakej sport center</h4>
    </div>
    <div class="card-body">
      <p>ID: {{ sport_center.sportCenterId }}</p>
      <p>Hodnocení: Nejde fetchnout zatím</p>
      <p>Počet hřišť: {{ sport_center.fields.length }}</p>
      <p>Chtělo by to ukládat i název centra</p>
    </div>
    <div class="card-footer">
      <button>Zobrazit</button>
    </div>
  </div>
</template>

<script>
export default {
  props: {
    sport_center: Object,
  },
};
</script>

<style scoped>
.card {
  border: 1px solid #ccc;
  border-radius: 5px;
  padding: 10px;
  margin-bottom: 10px;
  background-color: #f0f0f0;
}

.card-header {
  font-size: 1.2rem;
  font-weight: bold;
}

.card-body {
  margin-top: 10px;
}

.card-footer {
  margin-top: 10px;
  text-align: right;
}
</style>