<template>
  <div class="section">
    <div class="section-header">
      <h3>教育经历</h3>
      <el-button type="primary" size="small" @click="addEducation">添加</el-button>
    </div>

    <div v-if="items.length === 0" class="empty-tip">
      暂无教育经历，点击添加
    </div>

    <div v-for="(item, index) in items" :key="index" class="item-card">
      <div class="item-header">
        <span>教育经历 {{ index + 1 }}</span>
        <el-button type="danger" size="small" link @click="removeEducation(index)">删除</el-button>
      </div>

      <el-form label-position="top" size="small">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="学校名称">
              <el-input v-model="item.schoolName" placeholder="请输入学校名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="学历">
              <el-select v-model="item.degree" placeholder="请选择学历">
                <el-option label="博士" value="博士" />
                <el-option label="硕士" value="硕士" />
                <el-option label="本科" value="本科" />
                <el-option label="大专" value="大专" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="专业">
              <el-input v-model="item.major" placeholder="请输入专业" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="GPA/排名">
              <el-input v-model="item.gpa" placeholder="如：3.8/4.0 或 专业前10%" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="开始时间">
              <el-date-picker v-model="item.startDate" type="month" placeholder="选择开始时间" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="结束时间">
              <el-date-picker v-model="item.endDate" type="month" placeholder="选择结束时间" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="主修课程">
          <el-input v-model="item.courses" type="textarea" :rows="2" placeholder="请输入主修课程，多个课程用逗号分隔" />
        </el-form-item>

        <el-form-item label="获奖情况">
          <el-input v-model="item.awards" type="textarea" :rows="2" placeholder="请输入获奖情况" />
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
const props = defineProps({
  items: {
    type: Array,
    default: () => []
  }
})

const emit = defineEmits(['update'])

const addEducation = () => {
  emit('update', [
    ...props.items,
    {
      schoolName: '',
      degree: '',
      major: '',
      startDate: '',
      endDate: '',
      gpa: '',
      courses: '',
      awards: ''
    }
  ])
}

const removeEducation = (index) => {
  const newItems = props.items.filter((_, i) => i !== index)
  emit('update', newItems)
}
</script>

<style scoped>
.section {
  padding: 16px;
}

.section-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 16px;
}

.section-header h3 {
  font-size: 16px;
  font-weight: 600;
  color: #303133;
  margin: 0;
  padding-bottom: 8px;
  border-bottom: 2px solid #409eff;
  flex: 1;
}

.empty-tip {
  text-align: center;
  color: #909399;
  padding: 20px;
}

.item-card {
  background: #fafafa;
  border: 1px solid #ebeef5;
  border-radius: 4px;
  padding: 16px;
  margin-bottom: 16px;
}

.item-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
  font-weight: 500;
  color: #303133;
}
</style>
