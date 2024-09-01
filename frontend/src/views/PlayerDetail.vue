<template>
  <div class="surface-section px-4 py-5 md:px-6 lg:px-8">
    <ul class="list-none p-0 m-0 flex align-items-center font-medium mb-3">
      <li>
        <router-link to="/" class="no-underline">
          <a class="text-500 no-underline line-height-3 cursor-pointer">Domů</a>
        </router-link>
      </li>
      <li class="px-2">
        <i class="pi pi-angle-right text-500 line-height-3"></i>
      </li>
      <li>
        <span class="text-900 line-height-3">Profil</span>
      </li>
    </ul>
    <div class="flex align-items-start flex-column lg:justify-content-between lg:flex-row">
      <div>
        <div class="font-medium text-3xl text-900">Profil</div>
      </div>
    </div>
  </div>
    <Divider/>
  <div class="profile-container">
    <div v-if="player">
      <!-- Username -->
      <div class="field">
        <label>Username:</label>
        <span>{{ player.username }}</span>
      </div>

      <!-- Email -->
      <div class="field">
        <label>Email:</label>
        <span>{{ player.email }}</span>
      </div>

      <!-- First Name -->
      <div class="field">
        <label>First Name:</label>
        <div class="editable">
          <input
              v-if="editFirstNameMode"
              v-model="editFirstName"
              placeholder="Enter first name"
              @blur="editFirstNameMode = false"
          />
          <span v-else>{{ player.firstName || "Nastavit jméno" }}</span>
          <i v-if="!editFirstNameMode" class="pi pi-pencil" @click="editFirstNameMode = true"></i>
        </div>
      </div>

      <!-- Last Name -->
      <div class="field">
        <label>Last Name:</label>
        <div class="editable">
          <input
              v-if="editLastNameMode"
              v-model="editLastName"
              placeholder="Enter last name"
              @blur="editLastNameMode = false"
          />
          <span v-else>{{ player.lastName || "Nastavit příjmení" }}</span>
          <i v-if="!editLastNameMode" class="pi pi-pencil" @click="editLastNameMode = true"></i>
        </div>
      </div>

      <!-- Save Button -->
      <Button v-if="editFirstNameMode || editLastNameMode" label="Save" @click="updateProfile" />

      <!-- Reservations -->
      <div v-if="player.reservations && player.reservations.length">
        <h3>Rezervace</h3>
        <ul>
          <li v-for="reservation in player.reservations" :key="reservation.id">
            {{ reservation.details }}
          </li>
        </ul>
      </div>
    </div>
  </div>
</template>

<script>
import UserService from "@/services/UserService";
import Button from "primevue/button";

export default {
  components: {
    Button
  },
  data() {
    return {
      player: null,
      editFirstName: '',
      editLastName: '',
      editFirstNameMode: false,
      editLastNameMode: false
    };
  },
  created() {
    const userId = this.$route.params.id;
    this.fetchUserById(userId);
  },
  methods: {
    async fetchUserById(userId) {
      try {
        const response = await UserService.getUserById(userId);
        this.player = response.data;
        this.editFirstName = this.player.firstName || '';
        this.editLastName = this.player.lastName || '';
      } catch (error) {
        console.error("Error při fetchování uživatele:", error);
      }
    },
    async updateProfile() {
      try {
        await UserService.updatePlayerProfile(this.player.user_id, {
          firstName: this.editFirstName,
          lastName: this.editLastName
        });
        this.$toast.add({severity: 'success', summary: 'Success', detail: 'Profile updated.'});
        this.editFirstNameMode = false;
        this.editLastNameMode = false;
        // Update the player data in local state
        this.player.firstName = this.editFirstName;
        this.player.lastName = this.editLastName;
      } catch (error) {
        console.error("Error při aktualizaci profilu:", error);
        this.$toast.add({severity: 'error', summary: 'Error', detail: 'Failed to update profile.'});
      }
    }
  }
};
</script>

<style scoped>
.profile-container {
  max-width: 600px;
  margin: auto;
}

.field {
  margin-bottom: 1em;
}

.editable {
  display: flex;
  align-items: center;
}

.editable input {
  margin-right: 0.5em;
}

.pi-pencil {
  cursor: pointer;
  color: #007bff;
}
</style>
