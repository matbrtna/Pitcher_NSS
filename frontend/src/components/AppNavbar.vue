<template>
<!--  <Menubar :model="items" class="navbar-custom">-->
<!--    <template #start>-->
<!--      <img src="@/assets/logo.png" alt="Logo" class="navbar-logo" />-->
<!--    </template>-->
<!--    <template #end>-->
<!--      <div v-if="loggedIn" class="user-profile">-->
<!--        <img :src="userProfileImage" alt="Profile" class="profile-picture" />-->
<!--        <router-link :to="`/profile/${userId}`" class="profile-link">{{ userName }}</router-link>-->
<!--      </div>-->
<!--      <button v-if="!loggedIn" @click="login">Přihlásit se</button>-->
<!--      <Button v-else @click="logout" icon="pi pi-sign-out" severity="success" rounded aria-label="Sign Out" size="small"/>-->
<!--    </template>-->
<!--  </Menubar>-->

  <div class="surface-overlay px-6 shadow-2 flex justify-content-between relative" style="min-height:84px">
    <img src="../assets/logo.png" alt="logo" class="mr-0 lg:mr-6 align-self-center w-12rem">
    <ul class="list-none p-0 m-0 flex select-none flex-column lg:flex-row">
      <li>
        <router-link to="/"
                     class="no-underline flex px-6 h-full lf:px-3 lg:py-2 align-items-center text-600 border-left-2 lg:border-bottom-2 lg:border-left-none border-transparent hover:border-primary-500 font-medium cursor-pointer transition-colors transition-duration-150 p-ripple">
          <i class="pi pi-home mr-2"></i>
          Domů
        </router-link>
      </li>
      <li>
        <router-link to="/sport-centers"
                     class="no-underline flex px-6 h-full lf:px-3 lg:py-2 align-items-center text-600 border-left-2 lg:border-bottom-2 lg:border-left-none border-transparent hover:border-primary-500 font-medium cursor-pointer transition-colors transition-duration-150 p-ripple">
          <i class="pi pi-map-marker mr-2"></i>
          Sportovní centra
        </router-link>
      </li>
    </ul>
    <ul class="list-none p-0 m-0 flex select-none flex-column lg:flex-row border-top-1 surface-border lg:border-top-none align-items-center">
      <li class="border-top-1 surface-border lg:border-top-none mr-2">
        <router-link :to="`/profile/${userId}`" class="flex px-6 p-3 h-full lg:px-3 lg:py-2 align-items-center text-600 font-medium cursor-pointer p-ripple no-underline">
          <div class="block">
            <div class="text-900 font-medium">{{userName}}</div>
            <div class="text-600 font-medium text-sm text-right">{{userRole}}</div>
          </div>
          <img :src="userProfileImage" alt="profile_picture" class="mr-3 ml-3 lg:mr-0 border-circle w-2rem h-2rem border-1 border-primary">
        </router-link>
      </li>
      <li>
        <Button class="p-button-outlined" label="Odhlásit se" type="button" @click="logout"/>
      </li>
    </ul>

  </div>
</template>

<script>
// import  Menubar  from 'primevue/menubar';
// import { useRouter } from 'vue-router';
import Button from "primevue/button";

export default {
  name: 'AppNavbar',
  components: {
    // Menubar,
    Button
  },
  setup() {
    // const router = useRouter();

    const loggedIn = true;
    const userId = '123';
    const userName = 'John Doe';
    const userRole = 'Owner'
    const userProfileImage = require('@/assets/logo.png');

    // const items = [
    //   {
    //     label: 'Domů',
    //     icon: 'pi pi-home',
    //     command: () => router.push('/'),
    //   },
    //   {
    //     label: 'Sportovní centra',
    //     icon: 'pi pi-map-marker',
    //     command: () => router.push('/sport-centers'),
    //   },
    // ];

    const login = () => {
      console.log('Přihlášení uživatele...');
    };

    const logout = () => {
      console.log('Odhlášení uživatele...');
    };

    return {
      // items,
      loggedIn,
      userId,
      userName,
      userRole,
      userProfileImage,
      login,
      logout,
    };
  },
};
</script>

<style scoped>


</style>