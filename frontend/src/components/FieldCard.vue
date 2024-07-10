<template>
  <div class="card">
    <div class="card-header">
      <h4>Nějakej field</h4>
    </div>
    <div class="card-body">
      <p>ID: {{ field.field_id }}</p>
      <p>Width: {{ field.width }}</p>
      <p>Length: {{ field.length }}</p>
    </div>
    <div class="card-footer">
      <button @click="reserveField">Reserve</button>
    </div>
  </div>
</template>

<script>
export default {
  props: {
    field: Object,
  },
  methods: {
    reserveField() {
      // Metoda pro rezervaci hřiště
      // Tady by měla být logika pro rezervaci hřiště, pravděpodobně nějaký api call
      alert(`Reservation requested for ${this.field.field_id}`);
    },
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