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

    <Divider />
    <div class="mt-5 grid">
      <div class="surface-section col-1 flex flex-column mr-4" v-if="player">
        <Avatar icon="pi pi-user" class="mr-2" size="xlarge" shape="circle" />
        <div class="text-900 font-medium mt-4">{{ player.username }}</div>
        <div class="text-700 font-medium mt-1">{{ player.email }}</div>
      </div>
      <div class="surface-section col-5" v-if="player">
        <div class="flex flex-row justify-content-between mb-4">
          <div class="font-medium text-3xl text-900 ">Informace o uživateli</div>
          <Button label="Uložit" @click="updateProfile" />
        </div>

        <ul class="list-none p-0 m-0">
          <!-- First Name -->
          <li class="flex align-items-center py-3 px-2 border-top-1 surface-border flex-wrap">
            <div class="text-500 w-6 md:w-2 font-medium">Jméno</div>
            <div class="text-900 w-full md:w-8 md:flex-order-0 flex-order-1 ml-8">
              <input
                  v-model="editFirstName"
                  placeholder="Nastavit jméno"
                  class="borderless-input"
              />
            </div>
          </li>

          <!-- Last Name -->
          <li class="flex align-items-center py-3 px-2 border-top-1 surface-border flex-wrap">
            <div class="text-500 w-6 md:w-2 font-medium">Příjmení</div>
            <div class="text-900 w-full md:w-8 md:flex-order-0 flex-order-1 ml-8">
              <input
                  v-model="editLastName"
                  placeholder="Nastavit příjmení"
                  class="borderless-input"
              />
            </div>
          </li>

          <!-- Phone Number -->
          <li class="flex align-items-center py-3 px-2 border-top-1 surface-border flex-wrap">
            <div class="text-500 w-6 md:w-2 font-medium">Telefonní číslo</div>
            <div class="text-900 w-full md:w-8 md:flex-order-0 flex-order-1 ml-8">
              <input
                  v-model="editPhoneNumber"
                  placeholder="Nastavit telefon"
                  class="borderless-input"
              />
            </div>
          </li>

          <!-- Mail Address -->
          <li class="flex align-items-center py-3 px-2 border-top-1 surface-border flex-wrap">
            <div class="text-500 w-6 md:w-2 font-medium">Email</div>
            <div class="text-900 w-full md:w-8 md:flex-order-0 flex-order-1 ml-8">
              <input
                  v-model="editMailAddress"
                  placeholder="Nastavit email"
                  class="borderless-input"
              />
            </div>
          </li>

          <!-- Bank Account -->
          <li class="flex align-items-center py-3 px-2 border-top-1 surface-border flex-wrap">
            <div class="text-500 w-6 md:w-2 font-medium">Bankovní účet</div>
            <div class="text-900 w-full md:w-8 md:flex-order-0 flex-order-1 ml-8">
              <input
                  v-model="editBankAccount"
                  placeholder="Nastavit účet"
                  class="borderless-input"
              />
            </div>
          </li>
        </ul>
      </div>
      <div class="surface-section col-5">
        <!-- Formulář pro založení sportovního centra a hřiště -->
        <div class="flex flex-column">
          <div class="font-medium text-3xl text-900 mb-4">Založit sportovní centrum a hřiště</div>

          <!-- Název sportovního centra -->
          <div class="field">
            <label for="centerName" class="block text-500 font-medium mb-2">Název centra</label>
            <input v-model="centerName" id="centerName" type="text" placeholder="Nastavit název centra" class="borderless-input" />
          </div>

          <!-- Adresa centra -->
          <div class="field">
            <label for="centerAddress" class="block text-500 font-medium mb-2">Adresa centra</label>
            <input v-model="centerAddress" id="centerAddress" type="text" placeholder="Nastavit adresu centra" class="borderless-input" />
          </div>

          <!-- Typ sportoviště -->
          <div class="field">
            <label for="fieldType" class="block text-500 font-medium mb-2">Typ hřiště</label>
            <input v-model="fieldType" id="fieldType" type="text" placeholder="Nastavit typ hřiště" class="borderless-input" />
          </div>

          <!-- Počet hřišť -->
          <div class="field">
            <label for="fieldCount" class="block text-500 font-medium mb-2">Počet hřišť</label>
            <input v-model="fieldCount" id="fieldCount" type="number" placeholder="Nastavit počet hřišť" class="borderless-input" />
          </div>

          <!-- Tlačítko pro odeslání -->
          <Button label="Založit centrum" class="mt-4" @click="createCenter" />
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import UserService from "@/services/UserService";
import Button from "primevue/button";
import Divider from "primevue/divider";

export default {
  components: {
    Button,
    Divider,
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
