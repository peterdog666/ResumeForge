<template>
  <div class="section">
    <div class="section-header">
      <h3>自我评价</h3>
    </div>

    <el-form label-position="top" size="small">
      <el-form-item label="自我评价内容">
        <el-input v-model="localText" type="textarea" :rows="6" placeholder="请输入自我评价内容，可以分段描述你的优势、工作风格、职业目标等" />
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'

const props = defineProps({
  text: { type: String, default: '' }
})

const emit = defineEmits(['update'])

const localText = ref(props.text)

watch(localText, (newVal) => {
  emit('update', newVal)
})
</script>

<style scoped>
.section { padding: 16px; }
.section-header h3 { font-size: 16px; font-weight: 600; color: #303133; margin-bottom: 16px; padding-bottom: 8px; border-bottom: 2px solid #409eff; }
</style>
