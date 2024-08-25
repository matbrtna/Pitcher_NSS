<template>
  <div class="p-m-4">
    <h1>PitcherAAA - aplikace pro rezervaci fotbalových hřišť</h1>
    <p>This is the homepage of our football fields application.</p>
    <p v-if="isOwner">You are logged in as Field Owner.</p>
    <p v-else>You are logged in as Player.</p>
  </div>
</template>

<script>
export default {
  name: 'HomePage',
  data() {
    return {
      isOwner: true,
    };
  },
};
</script>

<style scoped>

</style>