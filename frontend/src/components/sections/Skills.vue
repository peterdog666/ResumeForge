<template>
  <div class="section">
    <div class="section-header">
      <h3>技能特长</h3>
    </div>

    <el-form label-position="top" size="small">
      <!-- 技能列表 -->
      <div class="subsection">
        <h4>专业技能</h4>
        <div v-for="(item, index) in localSkills.items" :key="'skill-' + index" class="skill-item">
          <el-row :gutter="10">
            <el-col :span="8">
              <el-input v-model="item.name" placeholder="技能名称" />
            </el-col>
            <el-col :span="6">
              <el-select v-model="item.level" placeholder="熟练度">
                <el-option label="精通" value="精通" />
                <el-option label="熟练" value="熟练" />
                <el-option label="了解" value="了解" />
              </el-select>
            </el-col>
            <el-col :span="8">
              <el-input v-model="item.category" placeholder="分类（如：编程语言）" />
            </el-col>
            <el-col :span="2">
              <el-button type="danger" size="small" link @click="removeSkill(index)">删除</el-button>
            </el-col>
          </el-row>
        </div>
        <el-button type="primary" size="small" @click="addSkill">添加技能</el-button>
      </div>

      <!-- 语言能力 -->
      <div class="subsection">
        <h4>语言能力</h4>
        <div v-for="(item, index) in localSkills.languages" :key="'lang-' + index" class="skill-item">
          <el-row :gutter="10">
            <el-col :span="10">
              <el-input v-model="item.language" placeholder="语言（如：英语）" />
            </el-col>
            <el-col :span="10">
              <el-input v-model="item.level" placeholder="等级（如：CET-6）" />
            </el-col>
            <el-col :span="4">
              <el-button type="danger" size="small" link @click="removeLanguage(index)">删除</el-button>
            </el-col>
          </el-row>
        </div>
        <el-button type="primary" size="small" @click="addLanguage">添加语言</el-button>
      </div>
    </el-form>
  </div>
</template>

<script setup>
import { reactive, watch } from 'vue'

const props = defineProps({
  data: {
    type: Object,
    default: () => ({ items: [], languages: [] })
  }
})

const emit = defineEmits(['update'])

const localSkills = reactive({
  items: props.data.items ? [...props.data.items] : [],
  languages: props.data.languages ? [...props.data.languages] : []
})

watch(localSkills, () => {
  emit('update', { ...localSkills })
}, { deep: true })

const addSkill = () => {
  localSkills.items.push({ name: '', level: '', category: '' })
}

const removeSkill = (index) => {
  localSkills.items.splice(index, 1)
}

const addLanguage = () => {
  localSkills.languages.push({ language: '', level: '' })
}

const removeLanguage = (index) => {
  localSkills.languages.splice(index, 1)
}
</script>

<style scoped>
.section { padding: 16px; }
.section-header h3 { font-size: 16px; font-weight: 600; color: #303133; margin-bottom: 16px; padding-bottom: 8px; border-bottom: 2px solid #409eff; }
.subsection { margin-bottom: 20px; }
.subsection h4 { font-size: 14px; font-weight: 500; color: #606266; margin-bottom: 12px; }
.skill-item { margin-bottom: 10px; }
</style>
