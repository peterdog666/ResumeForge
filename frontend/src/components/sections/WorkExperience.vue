<template>
  <div class="section">
    <div class="section-header">
      <h3>工作经历</h3>
      <el-button type="primary" size="small" @click="addWork">添加</el-button>
    </div>

    <div v-if="items.length === 0" class="empty-tip">
      暂无工作经历，点击添加
    </div>

    <div v-for="(item, index) in items" :key="index" class="item-card">
      <div class="item-header">
        <span>工作经历 {{ index + 1 }}</span>
        <el-button type="danger" size="small" link @click="removeWork(index)">删除</el-button>
      </div>

      <el-form label-position="top" size="small">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="公司名称">
              <el-input v-model="item.companyName" placeholder="请输入公司名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="职位">
              <el-input v-model="item.position" placeholder="请输入职位" />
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
              <el-date-picker v-model="item.endDate" type="month" placeholder="选择结束时间（留空表示至今）" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="工作描述">
          <el-input v-model="item.description" type="textarea" :rows="3" placeholder="请描述工作内容和职责" />
        </el-form-item>

        <el-form-item label="主要成就">
          <el-input v-model="item.achievements" type="textarea" :rows="2" placeholder="请描述主要成就和贡献" />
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

const addWork = () => {
  emit('update', [
    ...props.items,
    { companyName: '', position: '', startDate: '', endDate: '', description: '', achievements: '' }
  ])
}

const removeWork = (index) => {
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
