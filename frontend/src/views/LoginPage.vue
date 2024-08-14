<template>
  <div>
    <form>
      <div class="form-group flex justify-center">
        <SelectButton  v-model="role" :options="options" option-label="name" aria-labelledby="basic"></SelectButton>
        <IconField>
           <InputIcon class="pi pi-user"></InputIcon>
            <InputText v-model="username" placeholder="Uživatelské jméno"></InputText>
        </IconField>
        <IconField>
          <InputIcon class="pi pi-envelope"></InputIcon>
          <InputText v-model="email" placeholder="E-mail"></InputText>
        </IconField>
        <Password v-model="password" toggle-mask placeholder="Heslo" weak-label="Slabé heslo" medium-label="Středně silné heslo" strong-label="Silné heslo"></Password>
        <Button label="Odeslat"></Button>
      </div>
    </form>
  </div>
</template>

<script>
  import Password from "primevue/password";
  import IconField from "primevue/iconfield";
  import InputIcon from "primevue/inputicon";
  import InputText from "primevue/inputtext";
  import SelectButton from "primevue/selectbutton";
  import Button from "primevue/button";

  export default {
    components:{
      Password,
      IconField,
      InputIcon,
      InputText,
      SelectButton,
      Button
    },
    data(){
      return{
        username: "",
        email:"",
        password: "",
        role: null,
        options: [
          {name: "Hráč", role: "player"},
          {name: "Majitel", role: "owner"}
        ]
      }
    }
  }
</script>

<style scoped>

</style>