<template>
  <div class="editor-page">
    <!-- 顶部导航栏 -->
    <div class="top-bar">
      <div class="logo">📄 ResumeForge</div>
      <div class="actions">
        <el-select v-model="store.resumeData.template" size="small" style="width:130px" @change="store.saveToStorage()">
          <el-option label="🎩 经典模板" value="classic" />
          <el-option label="🚀 现代模板" value="modern" />
          <el-option label="✨ 简约模板" value="minimal" />
        </el-select>
        <el-button size="small" @click="handleReset" plain>重置</el-button>
        <el-button size="small" type="primary" :loading="exportingPdf" @click="handleExportPdf">
          导出 PDF
        </el-button>
        <el-button size="small" type="success" :loading="exportingWord" @click="handleExportWord">
          导出 Word
        </el-button>
      </div>
    </div>

    <div class="main-content">
      <!-- 左侧：模块开关 + 填写区 -->
      <div class="left-panel">
        <!-- 模块开关 -->
        <el-card class="section-switches" shadow="never">
          <div class="switches-title">选择展示模块</div>
          <div class="switches-grid">
            <el-check-tag
              v-for="sec in allSections"
              :key="sec.key"
              :checked="store.isSectionEnabled(sec.key)"
              @change="store.toggleSection(sec.key)"
              :disabled="sec.key === 'basicInfo'"
            >
              {{ sec.label }}
            </el-check-tag>
          </div>
        </el-card>

        <!-- 各模块填写 -->
        <div class="sections-form">
          <BasicInfo />
          <Education v-if="store.isSectionEnabled('education')" />
          <WorkExperience v-if="store.isSectionEnabled('work')" />
          <ProjectExperience v-if="store.isSectionEnabled('project')" />
          <Skills v-if="store.isSectionEnabled('skills')" />
          <Awards v-if="store.isSectionEnabled('awards')" />
          <SelfEvaluation v-if="store.isSectionEnabled('selfEvaluation')" />
          <Certificates v-if="store.isSectionEnabled('certificates')" />
          <Hobbies v-if="store.isSectionEnabled('hobbies')" />
          <SocialLinks v-if="store.isSectionEnabled('socialLinks')" />
        </div>
      </div>

      <!-- 右侧：实时预览 -->
      <div class="right-panel">
        <div class="preview-header">实时预览</div>
        <div class="preview-container">
          <div class="preview-paper">
            <ClassicTemplate v-if="store.resumeData.template === 'classic'" v-bind="templateProps" />
            <ModernTemplate v-else-if="store.resumeData.template === 'modern'" v-bind="templateProps" />
            <MinimalTemplate v-else v-bind="templateProps" />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useResumeStore } from '../stores/resume.js'
import { exportPdf, exportWord } from '../api/index.js'

// 模块组件
import BasicInfo from '../components/sections/BasicInfo.vue'
import Education from '../components/sections/Education.vue'
import WorkExperience from '../components/sections/WorkExperience.vue'
import ProjectExperience from '../components/sections/ProjectExperience.vue'
import Skills from '../components/sections/Skills.vue'
import Awards from '../components/sections/Awards.vue'
import SelfEvaluation from '../components/sections/SelfEvaluation.vue'
import Certificates from '../components/sections/Certificates.vue'
import Hobbies from '../components/sections/Hobbies.vue'
import SocialLinks from '../components/sections/SocialLinks.vue'

// 预览模板
import ClassicTemplate from '../components/preview/ClassicTemplate.vue'
import ModernTemplate from '../components/preview/ModernTemplate.vue'
import MinimalTemplate from '../components/preview/MinimalTemplate.vue'

const store = useResumeStore()
store.loadFromStorage()

const exportingPdf = ref(false)
const exportingWord = ref(false)

const allSections = [
  { key: 'basicInfo', label: '基本信息' },
  { key: 'education', label: '教育经历' },
  { key: 'work', label: '工作经历' },
  { key: 'project', label: '项目经历' },
  { key: 'skills', label: '技能特长' },
  { key: 'awards', label: '荣誉奖项' },
  { key: 'selfEvaluation', label: '自我评价' },
  { key: 'certificates', label: '证书资质' },
  { key: 'hobbies', label: '兴趣爱好' },
  { key: 'socialLinks', label: '社交链接' },
]

const templateProps = computed(() => ({
  basicInfo: store.resumeData.basicInfo,
  educations: store.resumeData.educations,
  workExperiences: store.resumeData.workExperiences,
  projectExperiences: store.resumeData.projectExperiences,
  skills: store.resumeData.skills,
  awards: store.resumeData.awards,
  selfEvaluation: store.resumeData.selfEvaluation,
  certificates: store.resumeData.certificates,
  hobbies: store.resumeData.hobbies,
  socialLinks: store.resumeData.socialLinks,
  enabledSections: store.resumeData.enabledSections,
}))

const handleExportPdf = async () => {
  if (!store.resumeData.basicInfo.name) {
    ElMessage.warning('请先填写姓名')
    return
  }
  exportingPdf.value = true
  try {
    const blob = await exportPdf(store.resumeData)
    const url = URL.createObjectURL(blob)
    const a = document.createElement('a')
    a.href = url
    a.download = `${store.resumeData.basicInfo.name}_简历.pdf`
    a.click()
    URL.revokeObjectURL(url)
    ElMessage.success('PDF 导出成功')
  } catch (e) {
    ElMessage.error('导出失败，请检查后端服务')
  } finally {
    exportingPdf.value = false
  }
}

const handleExportWord = async () => {
  if (!store.resumeData.basicInfo.name) {
    ElMessage.warning('请先填写姓名')
    return
  }
  exportingWord.value = true
  try {
    const blob = await exportWord(store.resumeData)
    const url = URL.createObjectURL(blob)
    const a = document.createElement('a')
    a.href = url
    a.download = `${store.resumeData.basicInfo.name}_简历.docx`
    a.click()
    URL.revokeObjectURL(url)
    ElMessage.success('Word 导出成功')
  } catch (e) {
    ElMessage.error('导出失败，请检查后端服务')
  } finally {
    exportingWord.value = false
  }
}

const handleReset = async () => {
  await ElMessageBox.confirm('确定要重置所有简历数据吗？', '提示', { type: 'warning' })
  store.resetResume()
  ElMessage.success('已重置')
}
</script>

<style scoped>
.editor-page { display: flex; flex-direction: column; height: 100vh; background: #f0f2f5; }
.top-bar {
  display: flex; align-items: center; justify-content: space-between;
  padding: 0 24px; height: 56px; background: #fff;
  box-shadow: 0 1px 4px rgba(0,0,0,0.1); z-index: 10;
}
.logo { font-size: 18px; font-weight: 700; color: #409eff; }
.actions { display: flex; gap: 10px; align-items: center; }
.main-content { display: flex; flex: 1; overflow: hidden; gap: 0; }

/* 左侧 */
.left-panel { width: 420px; overflow-y: auto; padding: 16px; flex-shrink: 0; }
.section-switches { margin-bottom: 12px; }
.switches-title { font-size: 13px; color: #909399; margin-bottom: 10px; }
.switches-grid { display: flex; flex-wrap: wrap; gap: 8px; }
.sections-form { display: flex; flex-direction: column; gap: 12px; }

/* 右侧预览 */
.right-panel { flex: 1; overflow-y: auto; padding: 16px; background: #e8eaed; }
.preview-header { text-align: center; font-size: 13px; color: #909399; margin-bottom: 12px; }
.preview-container { display: flex; justify-content: center; }
.preview-paper {
  width: 794px; min-height: 1123px;
  background: #fff;
  box-shadow: 0 4px 20px rgba(0,0,0,0.15);
  transform-origin: top center;
  transform: scale(0.85);
  margin-bottom: -120px;
}
</style>
