<template>
  <div class="section">
    <div class="section-header">
      <h3>兴趣爱好</h3>
    </div>
    <el-form label-position="top" size="small">
      <el-form-item label="兴趣爱好">
        <el-input v-model="localHobbies" type="textarea" :rows="3" placeholder="请输入你的兴趣爱好，如：阅读、摄影、旅行、编程等" />
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'
const props = defineProps({ hobbies: { type: String, default: '' } })
const emit = defineEmits(['update'])
const localHobbies = ref(props.hobbies)
watch(localHobbies, (newVal) => emit('update', newVal))
</script>

<style scoped>
.section { padding: 16px; }
.section-header h3 { font-size: 16px; font-weight: 600; color: #303133; margin-bottom: 16px; padding-bottom: 8px; border-bottom: 2px solid #409eff; }
</style>
