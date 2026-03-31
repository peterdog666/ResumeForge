<template>
  <div class="section">
    <div class="section-header">
      <h3>基本信息</h3>
    </div>
    
    <el-form label-position="top" size="small">
      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="姓名" required>
            <el-input v-model="formData.name" placeholder="请输入姓名" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="性别">
            <el-select v-model="formData.gender" placeholder="请选择性别">
              <el-option label="男" value="男" />
              <el-option label="女" value="女" />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="年龄">
            <el-input v-model="formData.age" placeholder="请输入年龄" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="所在城市">
            <el-input v-model="formData.city" placeholder="如：北京" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="12">
          <el-form-item label="电话">
            <el-input v-model="formData.phone" placeholder="请输入手机号" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="邮箱">
            <el-input v-model="formData.email" placeholder="请输入邮箱" />
          </el-form-item>
        </el-col>
      </el-row>

      <div class="subsection">
        <h4>求职意向</h4>
        <el-row :gutter="20">
          <el-col :span="24">
            <el-form-item label="期望职位">
              <el-input v-model="formData.targetPosition" placeholder="如：高级Java开发工程师" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="期望薪资">
              <el-input v-model="formData.expectedSalary" placeholder="如：20K-30K" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="到岗时间">
              <el-select v-model="formData.availability" placeholder="请选择">
                <el-option label="随时" value="随时" />
                <el-option label="一周内" value="一周内" />
                <el-option label="一个月内" value="一个月内" />
                <el-option label="三个月内" value="三个月内" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
      </div>
    </el-form>
  </div>
</template>

<script setup>
import { reactive, watch } from 'vue'

const props = defineProps({
  data: {
    type: Object,
    required: true
  }
})

const emit = defineEmits(['update'])

const formData = reactive({
  name: props.data.name || '',
  gender: props.data.gender || '',
  age: props.data.age || '',
  phone: props.data.phone || '',
  email: props.data.email || '',
  city: props.data.city || '',
  targetPosition: props.data.targetPosition || '',
  expectedSalary: props.data.expectedSalary || '',
  availability: props.data.availability || ''
})

watch(formData, () => {
  emit('update', { ...formData })
}, { deep: true })
</script>

<style scoped>
.section {
  padding: 16px;
}

.section-header h3 {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 16px;
  padding-bottom: 8px;
  border-bottom: 2px solid #409eff;
}

.subsection {
  margin-top: 20px;
  padding-top: 16px;
  border-top: 1px dashed #dcdfe6;
}

.subsection h4 {
  font-size: 14px;
  font-weight: 500;
  color: #606266;
  margin-bottom: 12px;
}
</style>
