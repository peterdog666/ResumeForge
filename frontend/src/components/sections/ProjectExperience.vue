<template>
  <div class="section">
    <div class="section-header">
      <h3>项目经历</h3>
      <el-button type="primary" size="small" @click="addProject">添加</el-button>
    </div>

    <div v-if="items.length === 0" class="empty-tip">
      暂无项目经历，点击添加
    </div>

    <div v-for="(item, index) in items" :key="index" class="item-card">
      <div class="item-header">
        <span>项目 {{ index + 1 }}</span>
        <el-button type="danger" size="small" link @click="removeProject(index)">删除</el-button>
      </div>

      <el-form label-position="top" size="small">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="项目名称">
              <el-input v-model="item.projectName" placeholder="请输入项目名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="担任角色">
              <el-input v-model="item.role" placeholder="如：后端开发" />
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

        <el-form-item label="技术栈">
          <el-input v-model="item.techStack" placeholder="如：Vue3, Spring Boot, MySQL" />
        </el-form-item>

        <el-form-item label="项目描述">
          <el-input v-model="item.description" type="textarea" :rows="3" placeholder="请描述项目背景、你的职责和技术实现" />
        </el-form-item>

        <el-form-item label="项目成果">
          <el-input v-model="item.results" type="textarea" :rows="2" placeholder="请描述项目取得的成果和业绩" />
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
const props = defineProps({
  items: { type: Array, default: () => [] }
})

const emit = defineEmits(['update'])

const addProject = () => {
  emit('update', [
    ...props.items,
    { projectName: '', role: '', startDate: '', endDate: '', techStack: '', description: '', results: '' }
  ])
}

const removeProject = (index) => {
  emit('update', props.items.filter((_, i) => i !== index))
}
</script>

<style scoped>
.section { padding: 16px; }
.section-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 16px; }
.section-header h3 { font-size: 16px; font-weight: 600; color: #303133; margin: 0; padding-bottom: 8px; border-bottom: 2px solid #409eff; flex: 1; }
.empty-tip { text-align: center; color: #909399; padding: 20px; }
.item-card { background: #fafafa; border: 1px solid #ebeef5; border-radius: 4px; padding: 16px; margin-bottom: 16px; }
.item-header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 12px; font-weight: 500; color: #303133; }
</style>
