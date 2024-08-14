<!-- App.vue -->
<template>
  <div id="app">
    <Navbar />
    <router-view />
  </div>
</template>

<script>
import Navbar from './components/AppNavbar.vue';

export default {
  name: 'App',
  components: {
    Navbar,
  },
};
</script>

<style scoped>
:deep(.p-selectbutton .p-button.p-highlight::before){
  background: #10b981;
  border-color: #10b981;
}

:deep(.p-selectbutton .p-button.p-highlight > .p-button-label){
  color:#ffffff;
}

:deep(.p-menubar-end){
  display:flex;
  flex-direction:row;
  gap:20px
}

:deep(.p-menubar){
  border-radius:0;
}
</style>

<style>

body{
  margin:0;
  background-image: linear-gradient(131deg, #22C55EDE 0%, #4CD07DDE 100%), url("./assets/images/pexels-mike-468229-1171084.jpg");
}

</style>