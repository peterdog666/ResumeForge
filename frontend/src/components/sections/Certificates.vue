<template>
  <div class="section">
    <div class="section-header">
      <h3>证书资质</h3>
      <el-button type="primary" size="small" @click="addCert">添加</el-button>
    </div>

    <div v-if="items.length === 0" class="empty-tip">
      暂无证书资质，点击添加
    </div>

    <div v-for="(item, index) in items" :key="index" class="item-card">
      <div class="item-header">
        <span>证书 {{ index + 1 }}</span>
        <el-button type="danger" size="small" link @click="removeCert(index)">删除</el-button>
      </div>

      <el-form label-position="top" size="small">
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="证书名称">
              <el-input v-model="item.certName" placeholder="请输入证书名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="获取时间">
              <el-date-picker v-model="item.date" type="month" placeholder="选择时间" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="颁发机构">
              <el-input v-model="item.organization" placeholder="请输入颁发机构" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="证书编号">
              <el-input v-model="item.certNumber" placeholder="请输入证书编号" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
    </div>
  </div>
</template>

<script setup>
const props = defineProps({ items: { type: Array, default: () => [] } })
const emit = defineEmits(['update'])

const addCert = () => {
  emit('update', [...props.items, { certName: '', organization: '', date: '', certNumber: '' }])
}

const removeCert = (index) => {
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
