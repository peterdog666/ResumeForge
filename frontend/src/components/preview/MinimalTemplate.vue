<template>
  <div class="minimal-template">
    <!-- 头部 -->
    <div class="header">
      <div class="name">{{ basicInfo.name || '请填写姓名' }}</div>
      <div class="target" v-if="basicInfo.targetPosition">{{ basicInfo.targetPosition }}</div>
      <div class="contacts">
        <span v-if="basicInfo.phone">📱 {{ basicInfo.phone }}</span>
        <span v-if="basicInfo.email">✉️ {{ basicInfo.email }}</span>
        <span v-if="basicInfo.city">📍 {{ basicInfo.city }}</span>
        <span v-if="basicInfo.expectedSalary">💰 {{ basicInfo.expectedSalary }}</span>
      </div>
    </div>

    <!-- 自我评价 -->
    <div v-if="enabledSections.includes('selfEvaluation') && selfEvaluation" class="section">
      <div class="section-title">关于我</div>
      <p class="summary">{{ selfEvaluation }}</p>
    </div>

    <!-- 工作经历 -->
    <div v-if="enabledSections.includes('work') && workExperiences.length" class="section">
      <div class="section-title">工作经历</div>
      <div v-for="work in workExperiences" :key="work._id" class="item">
        <div class="item-header">
          <div class="left">
            <span class="company">{{ work.companyName }}</span>
            <span class="position">{{ work.position }}</span>
          </div>
          <span class="date">{{ work.startDate }} — {{ work.endDate || '至今' }}</span>
        </div>
        <div v-if="work.description" class="desc" v-html="work.description"></div>
        <div v-if="work.achievements" class="achievements">✦ {{ work.achievements }}</div>
      </div>
    </div>

    <!-- 项目经历 -->
    <div v-if="enabledSections.includes('project') && projectExperiences.length" class="section">
      <div class="section-title">项目经历</div>
      <div v-for="proj in projectExperiences" :key="proj._id" class="item">
        <div class="item-header">
          <div class="left">
            <span class="company">{{ proj.projectName }}</span>
            <span class="position" v-if="proj.role">{{ proj.role }}</span>
          </div>
          <span class="date">{{ proj.startDate }} — {{ proj.endDate || '至今' }}</span>
        </div>
        <div v-if="proj.techStack" class="tech-stack">技术栈：{{ proj.techStack }}</div>
        <div v-if="proj.description" class="desc">{{ proj.description }}</div>
        <div v-if="proj.outcome" class="achievements">✦ {{ proj.outcome }}</div>
      </div>
    </div>

    <!-- 教育经历 -->
    <div v-if="enabledSections.includes('education') && educations.length" class="section">
      <div class="section-title">教育背景</div>
      <div v-for="edu in educations" :key="edu._id" class="item">
        <div class="item-header">
          <div class="left">
            <span class="company">{{ edu.schoolName }}</span>
            <span class="position">{{ edu.degree }} · {{ edu.major }}</span>
          </div>
          <span class="date">{{ edu.startDate }} — {{ edu.endDate || '至今' }}</span>
        </div>
        <div v-if="edu.gpa" class="desc">GPA/排名：{{ edu.gpa }}</div>
      </div>
    </div>

    <!-- 技能 -->
    <div v-if="enabledSections.includes('skills') && (skills.items?.length || skills.languages?.length)" class="section">
      <div class="section-title">技能</div>
      <div class="skills-grid">
        <div v-for="skill in skills.items" :key="skill.name" class="skill-tag">
          {{ skill.name }}
          <span class="level">{{ skill.level }}</span>
        </div>
      </div>
      <div v-if="skills.languages?.length" class="languages">
        <span v-for="lang in skills.languages" :key="lang.name">
          {{ lang.name }} ({{ lang.level }})
        </span>
      </div>
    </div>

    <!-- 证书 -->
    <div v-if="enabledSections.includes('certificates') && certificates.length" class="section">
      <div class="section-title">证书资质</div>
      <div class="cert-list">
        <div v-for="cert in certificates" :key="cert._id" class="cert-item">
          <span class="cert-name">{{ cert.name }}</span>
          <span class="cert-org">{{ cert.issuer }}</span>
          <span class="cert-date">{{ cert.date }}</span>
        </div>
      </div>
    </div>

    <!-- 荣誉奖项 -->
    <div v-if="enabledSections.includes('awards') && awards.length" class="section">
      <div class="section-title">荣誉奖项</div>
      <div v-for="award in awards" :key="award._id" class="cert-item">
        <span class="cert-name">{{ award.name }}</span>
        <span class="cert-org">{{ award.issuer }}</span>
        <span class="cert-date">{{ award.date }}</span>
      </div>
    </div>

    <!-- 社交链接 -->
    <div v-if="enabledSections.includes('socialLinks') && hasSocialLinks" class="section">
      <div class="section-title">社交链接</div>
      <div class="social-links">
        <span v-if="socialLinks.github">GitHub: {{ socialLinks.github }}</span>
        <span v-if="socialLinks.blog">Blog: {{ socialLinks.blog }}</span>
        <span v-if="socialLinks.linkedin">LinkedIn: {{ socialLinks.linkedin }}</span>
        <span v-if="socialLinks.juejin">掘金: {{ socialLinks.juejin }}</span>
      </div>
    </div>

    <!-- 兴趣爱好 -->
    <div v-if="enabledSections.includes('hobbies') && hobbies" class="section">
      <div class="section-title">兴趣爱好</div>
      <p>{{ hobbies }}</p>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  basicInfo: { type: Object, default: () => ({}) },
  educations: { type: Array, default: () => [] },
  workExperiences: { type: Array, default: () => [] },
  projectExperiences: { type: Array, default: () => [] },
  skills: { type: Object, default: () => ({ items: [], languages: [] }) },
  awards: { type: Array, default: () => [] },
  selfEvaluation: { type: String, default: '' },
  certificates: { type: Array, default: () => [] },
  hobbies: { type: String, default: '' },
  socialLinks: { type: Object, default: () => ({}) },
  enabledSections: { type: Array, default: () => [] }
})

const hasSocialLinks = computed(() =>
  Object.values(props.socialLinks).some(v => v)
)
</script>

<style scoped>
.minimal-template {
  font-family: 'Georgia', serif;
  max-width: 800px;
  margin: 0 auto;
  padding: 40px;
  color: #2c2c2c;
  background: #fff;
  line-height: 1.7;
}
.header { text-align: center; margin-bottom: 32px; border-bottom: 1px solid #e0e0e0; padding-bottom: 24px; }
.name { font-size: 32px; font-weight: 300; letter-spacing: 4px; text-transform: uppercase; margin-bottom: 6px; }
.target { font-size: 14px; color: #888; letter-spacing: 2px; margin-bottom: 12px; }
.contacts { display: flex; justify-content: center; gap: 20px; font-size: 13px; color: #666; flex-wrap: wrap; }
.section { margin-bottom: 28px; }
.section-title {
  font-size: 11px; letter-spacing: 3px; text-transform: uppercase;
  color: #999; border-bottom: 1px solid #f0f0f0;
  padding-bottom: 6px; margin-bottom: 16px;
}
.summary { color: #555; font-size: 14px; }
.item { margin-bottom: 18px; }
.item-header { display: flex; justify-content: space-between; align-items: baseline; margin-bottom: 6px; }
.left { display: flex; gap: 12px; align-items: baseline; }
.company { font-weight: 600; font-size: 15px; }
.position { font-size: 13px; color: #777; }
.date { font-size: 12px; color: #aaa; white-space: nowrap; }
.tech-stack { font-size: 12px; color: #888; margin-bottom: 4px; }
.desc { font-size: 13px; color: #555; margin-bottom: 4px; }
.achievements { font-size: 13px; color: #555; }
.skills-grid { display: flex; flex-wrap: wrap; gap: 8px; margin-bottom: 8px; }
.skill-tag { font-size: 12px; color: #555; background: #f8f8f8; padding: 3px 10px; border-radius: 2px; }
.level { color: #aaa; margin-left: 4px; font-size: 11px; }
.languages { font-size: 13px; color: #666; display: flex; gap: 16px; flex-wrap: wrap; }
.cert-list { display: flex; flex-direction: column; gap: 6px; }
.cert-item { display: flex; gap: 16px; font-size: 13px; }
.cert-name { font-weight: 500; }
.cert-org { color: #888; }
.cert-date { color: #aaa; margin-left: auto; }
.social-links { display: flex; flex-wrap: wrap; gap: 16px; font-size: 13px; color: #666; }
</style>
