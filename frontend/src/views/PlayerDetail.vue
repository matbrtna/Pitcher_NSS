<template>
  <div class="p-fluid">
    <div class="p-card">
      <h2>Player Details</h2>
<!--      <p>Name: {{ player.username }}</p>-->
<!--      <p>Email: {{ player.email }}</p>-->

<!--      <h3>Edit Profile</h3>-->
<!--      <form @submit.prevent="updatePlayer">-->
<!--        <div class="p-field">-->
<!--          <label for="username">Username</label>-->
<!--          <InputText id="username" v-model="player.username" placeholder="Username" />-->
<!--        </div>-->

<!--        <div class="p-field">-->
<!--          <label for="email">Email</label>-->
<!--          <InputText id="email" v-model="player.email" placeholder="Email" />-->
<!--        </div>-->

<!--        <Button label="Save" icon="pi pi-check" type="submit" />-->
<!--      </form>-->
    </div>
  </div>
</template>

<script>
// import { ref, onMounted } from 'vue';
// import { useRoute } from 'vue-router';
// import { usePlayerStore } from '@/store/playerStore'; // Adjust the path as needed
// import InputText from 'primevue/inputtext';
// import Button from 'primevue/button';

export default {
  // components: {
  //   InputText,
  //   Button,
  // },
};
</script>

<style scoped>
.p-card {
  padding: 2rem;
  margin: 2rem 0;
  border-radius: 0.5rem;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}
.p-field {
  margin-bottom: 1rem;
}
</style>
