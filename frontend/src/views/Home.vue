<template>
  <div class="home-page">
    <div class="hero">
      <h1>📄 ResumeForge</h1>
      <p class="subtitle">零代码，5 分钟生成一份专业简历</p>
      <p class="desc">填写信息 → 选择模板 → 一键导出 PDF / Word</p>
    </div>

    <div class="templates">
      <h2>选择模板，开始制作</h2>
      <div class="template-grid">
        <div
          v-for="tpl in templates"
          :key="tpl.key"
          class="template-card"
          @click="startWithTemplate(tpl.key)"
        >
          <div class="template-preview" :class="tpl.key">
            <div class="mock-name">张 三</div>
            <div class="mock-line"></div>
            <div class="mock-line short"></div>
            <div class="mock-section"></div>
            <div class="mock-line"></div>
            <div class="mock-line short"></div>
          </div>
          <div class="template-info">
            <div class="template-name">{{ tpl.name }}</div>
            <div class="template-desc">{{ tpl.desc }}</div>
          </div>
          <el-button type="primary" size="small" class="use-btn">使用此模板</el-button>
        </div>
      </div>
    </div>

    <div class="features">
      <div class="feature-item" v-for="f in features" :key="f.icon">
        <span class="feature-icon">{{ f.icon }}</span>
        <div class="feature-text">
          <div class="feature-title">{{ f.title }}</div>
          <div class="feature-desc">{{ f.desc }}</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useResumeStore } from '../stores/resume.js'

const router = useRouter()
const store = useResumeStore()

const templates = [
  { key: 'classic', name: '🎩 经典模板', desc: '传统双栏布局，黑白配色，适合传统行业、金融、法律' },
  { key: 'modern', name: '🚀 现代模板', desc: '彩色侧边栏，视觉突出，适合互联网、科技公司' },
  { key: 'minimal', name: '✨ 简约模板', desc: '单栏极简风格，大量留白，适合设计师、创意行业' },
]

const features = [
  { icon: '🧩', title: '10 个简历模块', desc: '基本信息、教育、工作、项目、技能、证书等，自由开启/关闭' },
  { icon: '👁️', title: '实时预览', desc: '左侧填写，右侧实时看到简历效果，所见即所得' },
  { icon: '📄', title: 'PDF 导出', desc: '高质量 PDF，完美保留排版，直接发给 HR' },
  { icon: '📝', title: 'Word 导出', desc: '可编辑的 .docx 文件，方便后续修改' },
  { icon: '💾', title: '本地保存', desc: '数据自动保存到浏览器，关闭页面不丢失' },
  { icon: '🔒', title: '隐私安全', desc: '数据仅存本地，不上传服务器，完全私密' },
]

const startWithTemplate = (template) => {
  store.setTemplate(template)
  router.push('/editor')
}
</script>

<style scoped>
.home-page { min-height: 100vh; background: #f8faff; }
.hero {
  text-align: center; padding: 80px 20px 60px;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}
.hero h1 { font-size: 48px; margin: 0 0 12px; font-weight: 800; }
.subtitle { font-size: 22px; margin: 0 0 8px; opacity: 0.9; }
.desc { font-size: 15px; opacity: 0.75; margin: 0; }

.templates { padding: 60px 40px; max-width: 1000px; margin: 0 auto; }
.templates h2 { text-align: center; font-size: 24px; margin-bottom: 36px; color: #303133; }
.template-grid { display: flex; gap: 24px; justify-content: center; flex-wrap: wrap; }
.template-card {
  width: 280px; background: white; border-radius: 12px;
  box-shadow: 0 4px 16px rgba(0,0,0,0.08); overflow: hidden;
  cursor: pointer; transition: transform 0.2s, box-shadow 0.2s;
  display: flex; flex-direction: column;
}
.template-card:hover { transform: translateY(-4px); box-shadow: 0 8px 24px rgba(0,0,0,0.15); }
.template-preview {
  height: 180px; padding: 20px; display: flex; flex-direction: column;
  align-items: center; gap: 8px;
}
.template-preview.classic { background: #f9f9f9; }
.template-preview.modern { background: linear-gradient(135deg, #667eea22, #764ba222); }
.template-preview.minimal { background: #fafafa; }
.mock-name { font-size: 18px; font-weight: bold; color: #303133; }
.mock-line { height: 8px; background: #e4e7ed; border-radius: 4px; width: 80%; }
.mock-line.short { width: 50%; }
.mock-section { height: 2px; background: #409eff; width: 90%; margin: 4px 0; }
.template-info { padding: 16px 20px 8px; }
.template-name { font-size: 16px; font-weight: 600; color: #303133; margin-bottom: 6px; }
.template-desc { font-size: 13px; color: #909399; line-height: 1.5; }
.use-btn { margin: 12px 20px 20px; width: calc(100% - 40px); }

.features {
  display: flex; flex-wrap: wrap; gap: 24px;
  max-width: 1000px; margin: 0 auto; padding: 0 40px 80px;
  justify-content: center;
}
.feature-item { display: flex; gap: 14px; align-items: flex-start; width: 280px; }
.feature-icon { font-size: 28px; flex-shrink: 0; }
.feature-title { font-size: 15px; font-weight: 600; color: #303133; margin-bottom: 4px; }
.feature-desc { font-size: 13px; color: #909399; line-height: 1.5; }
</style>
