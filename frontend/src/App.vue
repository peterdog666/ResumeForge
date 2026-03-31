<template>
  <div id="app">
    <router-view />
  </div>
</template>

<script setup>
// Root App component - just renders the router view
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

#app {
  width: 100%;
  min-height: 100vh;
  font-family: 'PingFang SC', 'Microsoft YaHei', 'Helvetica Neue', Arial, sans-serif;
}

body {
  background-color: #f5f5f5;
}
</style>
