<template>
  <div class="login-wrapper">
    <form>
      <div class="p-card form-group flex justify-center">
        <SelectButton  v-model="role" :options="options" option-value="role" option-label="name" aria-labelledby="basic"></SelectButton>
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
        role: "player",
        options: [
          {name: "Hráč", role: "player"},
          {name: "Majitel", role: "owner"}
        ]
      }
    }
  }
</script>

<style scoped>
  .login-wrapper{
    display:flex;
    justify-content:center;
    align-items:center;
    height:90vh
  }

  .form-group{
    display:flex;
    flex-direction:column;
    justify-content: space-between;
    align-items: center;
    gap: 20px;
    padding:40px;
  }
</style>