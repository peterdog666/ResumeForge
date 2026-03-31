<template>
  <div class="modern-template">
    <div class="main-layout">
      <!-- 左侧边栏 -->
      <div class="sidebar">
        <div class="name">{{ basicInfo.name || '请填写姓名' }}</div>
        
        <div class="contact-info">
          <div v-if="basicInfo.phone">📱 {{ basicInfo.phone }}</div>
          <div v-if="basicInfo.email">✉ {{ basicInfo.email }}</div>
          <div v-if="basicInfo.city">📍 {{ basicInfo.city }}</div>
        </div>

        <div v-if="basicInfo.targetPosition" class="sidebar-section">
          <div class="sidebar-title">求职意向</div>
          <div class="sidebar-content">{{ basicInfo.targetPosition }}</div>
        </div>

        <div v-if="enabledSections.includes('skills') && skills" class="sidebar-section">
          <div class="sidebar-title">技能特长</div>
          <div v-for="skill in skills.items" :key="skill._id" class="skill-item">
            • {{ skill.name }} <span class="level">({{ skill.level }})</span>
          </div>
          <div v-if="skills.languages" v-for="lang in skills.languages" :key="lang._id" class="skill-item">
            • {{ lang.language }}: {{ lang.level }}
          </div>
        </div>

        <div v-if="enabledSections.includes('socialLinks') && socialLinks" class="sidebar-section">
          <div class="sidebar-title">社交链接</div>
          <div v-if="socialLinks.github" class="link-item">GitHub</div>
          <div v-if="socialLinks.linkedin" class="link-item">LinkedIn</div>
        </div>
      </div>

      <!-- 右侧内容 -->
      <div class="content">
        <!-- 教育经历 -->
        <div v-if="enabledSections.includes('education') && educations.length" class="section">
          <div class="section-title">教育经历</div>
          <div v-for="edu in educations" :key="edu._id" class="item">
            <div class="item-header">
              <strong>{{ edu.schoolName }}</strong>
              <span>{{ edu.degree }} | {{ edu.major }}</span>
            </div>
            <div v-if="edu.startDate" class="date">{{ edu.startDate }} - {{ edu.endDate || '至今' }}</div>
            <div v-if="edu.gpa" class="item-content">GPA/排名: {{ edu.gpa }}</div>
          </div>
        </div>

        <!-- 工作经历 -->
        <div v-if="enabledSections.includes('work') && workExperiences.length" class="section">
          <div class="section-title">工作经历</div>
          <div v-for="work in workExperiences" :key="work._id" class="item">
            <div class="item-header">
              <strong>{{ work.companyName }}</strong>
              <span>{{ work.position }}</span>
            </div>
            <div v-if="work.startDate" class="date">{{ work.startDate }} - {{ work.endDate || '至今' }}</div>
            <div v-if="work.description" class="item-content">{{ work.description }}</div>
            <div v-if="work.achievements" class="item-content">成就: {{ work.achievements }}</div>
          </div>
        </div>

        <!-- 项目经历 -->
        <div v-if="enabledSections.includes('project') && projectExperiences.length" class="section">
          <div class="section-title">项目经历</div>
          <div v-for="proj in projectExperiences" :key="proj._id" class="item">
            <div class="item-header">
              <strong>{{ proj.projectName }}</strong>
              <span>{{ proj.role }}</span>
            </div>
            <div v-if="proj.startDate" class="date">{{ proj.startDate }} - {{ proj.endDate }}</div>
            <div v-if="proj.techStack" class="item-tech">技术栈: {{ proj.techStack }}</div>
            <div v-if="proj.description" class="item-content">{{ proj.description }}</div>
          </div>
        </div>

        <!-- 荣誉奖项 -->
        <div v-if="enabledSections.includes('awards') && awards.length" class="section">
          <div class="section-title">荣誉奖项</div>
          <div v-for="award in awards" :key="award._id" class="item">
            {{ award.awardName }} <span v-if="award.date">| {{ award.date }}</span>
          </div>
        </div>

        <!-- 自我评价 -->
        <div v-if="enabledSections.includes('selfEvaluation') && selfEvaluation" class="section">
          <div class="section-title">自我评价</div>
          <div class="item-content">{{ selfEvaluation }}</div>
        </div>

        <!-- 证书资质 -->
        <div v-if="enabledSections.includes('certificates') && certificates.length" class="section">
          <div class="section-title">证书资质</div>
          <div v-for="cert in certificates" :key="cert._id" class="item">
            {{ cert.certName }} <span v-if="cert.date">| {{ cert.date }}</span>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
defineProps({
  basicInfo: { type: Object, default: () => ({}) },
  educations: { type: Array, default: () => [] },
  workExperiences: { type: Array, default: () => [] },
  projectExperiences: { type: Array, default: () => [] },
  skills: { type: Object, default: null },
  awards: { type: Array, default: () => [] },
  selfEvaluation: { type: String, default: '' },
  certificates: { type: Array, default: () => [] },
  hobbies: { type: String, default: '' },
  socialLinks: { type: Object, default: null },
  enabledSections: { type: Array, default: () => [] }
})
</script>

<style scoped>
.modern-template {
  background: #fff;
  font-family: 'PingFang SC', 'Microsoft YaHei', Arial, sans-serif;
  font-size: 12px;
  color: #333;
  line-height: 1.6;
}

.main-layout {
  display: flex;
  min-height: 100%;
}

.sidebar {
  width: 200px;
  background: #2962FF;
  color: #fff;
  padding: 25px 15px;
  flex-shrink: 0;
}

.name {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 15px;
  text-align: center;
}

.contact-info {
  font-size: 11px;
  margin-bottom: 15px;
}

.contact-info div {
  margin-bottom: 5px;
}

.sidebar-section {
  margin-bottom: 15px;
}

.sidebar-title {
  font-size: 13px;
  font-weight: bold;
  margin-bottom: 8px;
  border-bottom: 1px solid rgba(255,255,255,0.3);
  padding-bottom: 5px;
}

.sidebar-content {
  font-size: 11px;
}

.skill-item {
  font-size: 11px;
  margin-bottom: 4px;
}

.level {
  opacity: 0.8;
  font-size: 10px;
}

.link-item {
  font-size: 11px;
  margin-bottom: 3px;
}

.content {
  flex: 1;
  padding: 25px 20px;
}

.section {
  margin-bottom: 18px;
}

.section-title {
  font-size: 13px;
  font-weight: bold;
  color: #2962FF;
  border-left: 3px solid #2962FF;
  padding-left: 8px;
  margin-bottom: 10px;
}

.item {
  margin-bottom: 10px;
  padding-left: 10px;
}

.item-header {
  margin-bottom: 3px;
}

.item-header strong {
  margin-right: 10px;
}

.item-header span {
  color: #666;
  font-size: 11px;
}

.date {
  font-size: 10px;
  color: #999;
  margin-bottom: 3px;
}

.item-tech {
  font-size: 10px;
  color: #2962FF;
  margin-bottom: 3px;
}

.item-content {
  color: #666;
  font-size: 11px;
}
</style>
