<template>
  <div class="classic-template">
    <!-- 姓名 -->
    <div class="name">{{ basicInfo.name || '请填写姓名' }}</div>
    
    <!-- 基本信息 -->
    <div class="basic-info">
      <span v-if="basicInfo.gender">{{ basicInfo.gender }}</span>
      <span v-if="basicInfo.age">{{ basicInfo.age }}岁</span>
      <span v-if="basicInfo.city">{{ basicInfo.city }}</span>
      <span v-if="basicInfo.phone">{{ basicInfo.phone }}</span>
      <span v-if="basicInfo.email">{{ basicInfo.email }}</span>
    </div>

    <!-- 求职意向 -->
    <div v-if="basicInfo.targetPosition" class="target-position">
      求职意向：{{ basicInfo.targetPosition }}
      <span v-if="basicInfo.expectedSalary"> | {{ basicInfo.expectedSalary }}</span>
    </div>

    <!-- 教育经历 -->
    <div v-if="enabledSections.includes('education') && educations.length" class="section">
      <div class="section-title">教育经历</div>
      <div v-for="edu in educations" :key="edu._id" class="item">
        <div class="item-header">
          <strong>{{ edu.schoolName }}</strong>
          <span>{{ edu.degree }} | {{ edu.major }}</span>
          <span v-if="edu.startDate">{{ edu.startDate }} - {{ edu.endDate || '至今' }}</span>
        </div>
        <div v-if="edu.gpa" class="item-content">GPA/排名：{{ edu.gpa }}</div>
        <div v-if="edu.courses" class="item-content">主修课程：{{ edu.courses }}</div>
        <div v-if="edu.awards" class="item-content">获奖情况：{{ edu.awards }}</div>
      </div>
    </div>

    <!-- 工作经历 -->
    <div v-if="enabledSections.includes('work') && workExperiences.length" class="section">
      <div class="section-title">工作经历</div>
      <div v-for="work in workExperiences" :key="work._id" class="item">
        <div class="item-header">
          <strong>{{ work.companyName }}</strong>
          <span>{{ work.position }}</span>
          <span v-if="work.startDate">{{ work.startDate }} - {{ work.endDate || '至今' }}</span>
        </div>
        <div v-if="work.description" class="item-content">{{ work.description }}</div>
        <div v-if="work.achievements" class="item-content">主要成就：{{ work.achievements }}</div>
      </div>
    </div>

    <!-- 项目经历 -->
    <div v-if="enabledSections.includes('project') && projectExperiences.length" class="section">
      <div class="section-title">项目经历</div>
      <div v-for="proj in projectExperiences" :key="proj._id" class="item">
        <div class="item-header">
          <strong>{{ proj.projectName }}</strong>
          <span>{{ proj.role }}</span>
          <span v-if="proj.startDate">{{ proj.startDate }} - {{ proj.endDate }}</span>
        </div>
        <div v-if="proj.techStack" class="item-content">技术栈：{{ proj.techStack }}</div>
        <div v-if="proj.description" class="item-content">{{ proj.description }}</div>
        <div v-if="proj.results" class="item-content">项目成果：{{ proj.results }}</div>
      </div>
    </div>

    <!-- 技能特长 -->
    <div v-if="enabledSections.includes('skills') && skills" class="section">
      <div class="section-title">技能特长</div>
      <div class="skills-list">
        <span v-for="skill in skills.items" :key="skill._id" class="skill-tag">
          {{ skill.name }}（{{ skill.level }}）
        </span>
      </div>
      <div v-if="skills.languages && skills.languages.length" class="languages">
        语言能力：
        <span v-for="lang in skills.languages" :key="lang._id">
          {{ lang.language }}（{{ lang.level }}）
        </span>
      </div>
    </div>

    <!-- 荣誉奖项 -->
    <div v-if="enabledSections.includes('awards') && awards.length" class="section">
      <div class="section-title">荣誉奖项</div>
      <div v-for="award in awards" :key="award._id" class="item">
        <span>{{ award.awardName }}</span>
        <span v-if="award.organization"> | {{ award.organization }}</span>
        <span v-if="award.date"> | {{ award.date }}</span>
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
        <span>{{ cert.certName }}</span>
        <span v-if="cert.organization"> | {{ cert.organization }}</span>
        <span v-if="cert.date"> | {{ cert.date }}</span>
      </div>
    </div>

    <!-- 兴趣爱好 -->
    <div v-if="enabledSections.includes('hobbies') && hobbies" class="section">
      <div class="section-title">兴趣爱好</div>
      <div class="item-content">{{ hobbies }}</div>
    </div>

    <!-- 社交链接 -->
    <div v-if="enabledSections.includes('socialLinks') && socialLinks" class="section">
      <div class="section-title">社交链接</div>
      <div v-if="socialLinks.github">GitHub: {{ socialLinks.github }}</div>
      <div v-if="socialLinks.linkedin">LinkedIn: {{ socialLinks.linkedin }}</div>
      <div v-if="socialLinks.blog">博客: {{ socialLinks.blog }}</div>
      <div v-if="socialLinks.juejin">掘金: {{ socialLinks.juejin }}</div>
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
.classic-template {
  background: #fff;
  padding: 40px;
  font-family: 'PingFang SC', 'Microsoft YaHei', Arial, sans-serif;
  font-size: 12px;
  color: #333;
  line-height: 1.6;
}

.name {
  font-size: 24px;
  font-weight: bold;
  text-align: center;
  margin-bottom: 10px;
  color: #000;
}

.basic-info {
  text-align: center;
  color: #666;
  margin-bottom: 8px;
  font-size: 11px;
}

.basic-info span {
  margin: 0 5px;
}

.target-position {
  text-align: center;
  color: #666;
  margin-bottom: 15px;
  font-size: 11px;
}

.section {
  margin-top: 15px;
}

.section-title {
  font-size: 14px;
  font-weight: bold;
  color: #000;
  border-bottom: 1px solid #000;
  padding-bottom: 5px;
  margin-bottom: 10px;
}

.item {
  margin-bottom: 10px;
  padding-left: 10px;
}

.item-header {
  margin-bottom: 5px;
}

.item-header strong {
  margin-right: 10px;
}

.item-header span {
  color: #666;
  margin-right: 10px;
  font-size: 11px;
}

.item-content {
  color: #666;
  font-size: 11px;
  padding-left: 10px;
}

.skills-list {
  padding-left: 10px;
  margin-bottom: 8px;
}

.skill-tag {
  display: inline-block;
  background: #f5f5f5;
  padding: 2px 8px;
  margin: 2px 5px 2px 0;
  border-radius: 3px;
  font-size: 11px;
}

.languages {
  padding-left: 10px;
  color: #666;
  font-size: 11px;
}
</style>
