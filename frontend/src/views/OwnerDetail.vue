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
    <Divider/>
  </div>
  <div class="profile-container">
    <div v-if="owner">
      <!-- Username -->
      <div class="field">
        <label>Username:</label>
        <span>{{ owner.username }}</span>
      </div>

      <!-- Email -->
      <div class="field">
        <label>Email:</label>
        <span>{{ owner.email }}</span>
      </div>
    </div>
    <Divider/>
    <h3>Má sportovní centra:</h3>
    <div>
      Tady budou listed jako accordion
    </div>
    <Button label="Založit sportovní centrum" icon="pi pi-plus" icon-pos="right" @click="visible = true"/>
    <Dialog v-model:visible="visible" modal header="Založit sportovní centrum">
      <span class="p-text-secondary block mb-5">Update your information.</span>
      <div class="flex align-items-center gap-3 mb-3">
        <label for="sc_name" class="font-semibold w-6rem">Název sportovního centra</label>
        <InputText id="sc_name" class="flex-auto" autocomplete="off"/>
      </div>
      <div class="flex align-items-center gap-3 mb-5">
        <label for="city" class="font-semibold w-6rem">Město</label>
        <InputText id="city" class="flex-auto" autocomplete="off"/>
      </div>
      <div class="flex align-items-center gap-3 mb-5">
        <label for="street" class="font-semibold w-6rem">Ulice</label>
        <InputText id="street" class="flex-auto" autocomplete="off"/>
      </div>
      <div class="flex align-items-center gap-3 mb-5">
        <label for="house_number" class="font-semibold w-6rem">Číslo popisné</label>
        <InputText id="house_number" class="flex-auto" autocomplete="off"/>
      </div>
      <div class="flex align-items-center gap-3 mb-5">
        <label for="zip" class="font-semibold w-6rem">PSČ</label>
        <InputText id="zip" class="flex-auto" autocomplete="off"/>
      </div>
      <div class="flex justify-content-end gap-2">
        <Button type="button" label="Zrušit" severity="secondary" @click="visible = false"></Button>
        <Button type="button" label="Uložit" @click="visible = false"></Button>
      </div>
    </Dialog>
  </div>
</template>

<script>
import UserService from "@/services/UserService";
import Button from "primevue/button";
import Divider from "primevue/divider";
import Dialog from "primevue/dialog";

export default {
  components: {
    Button,
    Divider,
    Dialog
  },
  data() {
    return {
      owner: null,
      visible: false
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
        this.owner = response.data;
      } catch (error) {
        console.error("Error při fetchování uživatele:", error);
      }
    },
    // async updateProfile() {
    //   try {
    //     await UserService.updatePlayerProfile(this.player.user_id, {
    //       firstName: this.editFirstName,
    //       lastName: this.editLastName
    //     });
    //     this.$toast.add({severity: 'success', summary: 'Success', detail: 'Profile updated.'});
    //     this.editFirstNameMode = false;
    //     this.editLastNameMode = false;
    //     // Update the player data in local state
    //     this.player.firstName = this.editFirstName;
    //     this.player.lastName = this.editLastName;
    //   } catch (error) {
    //     console.error("Error při aktualizaci profilu:", error);
    //     this.$toast.add({severity: 'error', summary: 'Error', detail: 'Failed to update profile.'});
    //   }
    // }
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
