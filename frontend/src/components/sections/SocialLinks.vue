<template>
  <div class="section">
    <div class="section-header">
      <h3>社交链接</h3>
    </div>

    <el-form label-position="top" size="small">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="GitHub">
            <el-input v-model="localLinks.github" placeholder="请输入GitHub地址" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="LinkedIn">
            <el-input v-model="localLinks.linkedin" placeholder="请输入LinkedIn地址" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="个人博客">
            <el-input v-model="localLinks.blog" placeholder="请输入博客地址" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="掘金">
            <el-input v-model="localLinks.juejin" placeholder="请输入掘金主页" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="Twitter">
            <el-input v-model="localLinks.twitter" placeholder="请输入Twitter地址" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="个人网站">
            <el-input v-model="localLinks.website" placeholder="请输入个人网站" />
          </el-form-item>
        </el-col>
      </el-row>
    </el-form>
  </div>
</template>

<script setup>
import { reactive, watch } from 'vue'

const props = defineProps({
  links: {
    type: Object,
    default: () => ({ github: '', linkedin: '', blog: '', juejin: '', twitter: '', website: '' })
  }
})

const emit = defineEmits(['update'])

const localLinks = reactive({ ...props.links })

watch(localLinks, () => {
  emit('update', { ...localLinks })
}, { deep: true })
</script>

<style scoped>
.section { padding: 16px; }
.section-header h3 { font-size: 16px; font-weight: 600; color: #303133; margin-bottom: 16px; padding-bottom: 8px; border-bottom: 2px solid #409eff; }
</style>
