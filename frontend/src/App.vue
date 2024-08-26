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
  background-image: linear-gradient(131deg, rgba(247, 250, 247, 0.93) 0%, rgba(245, 255, 249, 0.96) 100%), url("./assets/images/pexels-mike-468229-1171084.jpg");
}

</style>