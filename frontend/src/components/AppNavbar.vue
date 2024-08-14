<template>
  <Menubar :model="items" class="navbar-custom">
    <template #start>
      <img src="@/assets/logo.png" alt="Logo" class="navbar-logo" />
    </template>
    <template #end>
      <div v-if="loggedIn" class="user-profile">
        <img :src="userProfileImage" alt="Profile" class="profile-picture" />
        <router-link :to="`/profile/${userId}`" class="profile-link">{{ userName }}</router-link>
      </div>
      <button v-if="!loggedIn" @click="login">Přihlásit se</button>
      <Button v-else @click="logout" icon="pi pi-sign-out" severity="success" rounded aria-label="Sign Out" size="small"/>
    </template>
  </Menubar>
</template>

<script>
import  Menubar  from 'primevue/menubar';
import { useRouter } from 'vue-router';
import Button from "primevue/button";

export default {
  name: 'AppNavbar',
  components: {
    Menubar,
    Button
  },
  setup() {
    const router = useRouter();

    const loggedIn = true;
    const userId = '123';
    const userName = 'John Doe';
    const userProfileImage = require('@/assets/logo.png');

    const items = [
      {
        label: 'Home',
        icon: 'pi pi-home',
        command: () => router.push('/'),
      },
      {
        label: 'Fields',
        icon: 'pi pi-map-marker',
        command: () => router.push('/fields'),
      },
      {
        label: 'Add Field',
        icon: 'pi pi-plus-circle',
        command: () => router.push('/fields/add-field'),
      },
    ];

    const login = () => {
      console.log('Přihlášení uživatele...');
    };

    const logout = () => {
      console.log('Odhlášení uživatele...');
    };

    return {
      items,
      loggedIn,
      userId,
      userName,
      userProfileImage,
      login,
      logout,
    };
  },
};
</script>

<style scoped>
/* Scoped styles for AppNavbar.vue */


.navbar-logo {
  height: 40px;
  margin-right: 1rem;
}

.user-profile {
  display: flex;
  align-items: center;
}

.profile-picture {
  width: 30px;
  height: 30px;
  border-radius: 50%;
  margin-right: 0.5rem;
}

.profile-link {
  color: #4caf50;
  text-decoration: none;
  font-weight: bold;
}
</style>