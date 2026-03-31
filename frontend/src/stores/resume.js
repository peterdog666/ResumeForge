import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export const useResumeStore = defineStore('resume', () => {
  // 默认开启的模块
  const defaultEnabledSections = [
    'basicInfo', 'education', 'work', 'project', 'skills'
  ]

  // 简历数据
  const resumeData = ref({
    basicInfo: {
      name: '',
      gender: '',
      age: '',
      phone: '',
      email: '',
      city: '',
      avatar: '',
      targetPosition: '',
      expectedSalary: '',
      availability: ''
    },
    educations: [],
    workExperiences: [],
    projectExperiences: [],
    skills: {
      items: [],
      languages: []
    },
    awards: [],
    selfEvaluation: '',
    certificates: [],
    hobbies: '',
    socialLinks: {
      github: '',
      linkedin: '',
      blog: '',
      juejin: '',
      twitter: '',
      website: ''
    },
    template: 'classic',
    enabledSections: [...defaultEnabledSections]
  })

  // 从localStorage加载数据
  const loadFromStorage = () => {
    try {
      const saved = localStorage.getItem('resumeData')
      if (saved) {
        const parsed = JSON.parse(saved)
        // 合并数据，保留默认结构
        resumeData.value = {
          ...resumeData.value,
          ...parsed,
          enabledSections: parsed.enabledSections || [...defaultEnabledSections]
        }
      }
    } catch (e) {
      console.error('Failed to load from storage:', e)
    }
  }

  // 保存到localStorage
  const saveToStorage = () => {
    try {
      localStorage.setItem('resumeData', JSON.stringify(resumeData.value))
    } catch (e) {
      console.error('Failed to save to storage:', e)
    }
  }

  // 更新基本信息
  const updateBasicInfo = (info) => {
    resumeData.value.basicInfo = { ...resumeData.value.basicInfo, ...info }
    saveToStorage()
  }

  // 添加教育经历
  const addEducation = (edu) => {
    resumeData.value.educations.push(edu)
    saveToStorage()
  }

  // 更新教育经历
  const updateEducation = (index, edu) => {
    resumeData.value.educations[index] = edu
    saveToStorage()
  }

  // 删除教育经历
  const removeEducation = (index) => {
    resumeData.value.educations.splice(index, 1)
    saveToStorage()
  }

  // 添加工作经历
  const addWorkExperience = (work) => {
    resumeData.value.workExperiences.push(work)
    saveToStorage()
  }

  // 更新工作经历
  const updateWorkExperience = (index, work) => {
    resumeData.value.workExperiences[index] = work
    saveToStorage()
  }

  // 删除工作经历
  const removeWorkExperience = (index) => {
    resumeData.value.workExperiences.splice(index, 1)
    saveToStorage()
  }

  // 添加项目经历
  const addProjectExperience = (project) => {
    resumeData.value.projectExperiences.push(project)
    saveToStorage()
  }

  // 更新项目经历
  const updateProjectExperience = (index, project) => {
    resumeData.value.projectExperiences[index] = project
    saveToStorage()
  }

  // 删除项目经历
  const removeProjectExperience = (index) => {
    resumeData.value.projectExperiences.splice(index, 1)
    saveToStorage()
  }

  // 更新技能
  const updateSkills = (skills) => {
    resumeData.value.skills = skills
    saveToStorage()
  }

  // 添加奖项
  const addAward = (award) => {
    resumeData.value.awards.push(award)
    saveToStorage()
  }

  // 更新奖项
  const updateAward = (index, award) => {
    resumeData.value.awards[index] = award
    saveToStorage()
  }

  // 删除奖项
  const removeAward = (index) => {
    resumeData.value.awards.splice(index, 1)
    saveToStorage()
  }

  // 更新自我评价
  const updateSelfEvaluation = (text) => {
    resumeData.value.selfEvaluation = text
    saveToStorage()
  }

  // 添加证书
  const addCertificate = (cert) => {
    resumeData.value.certificates.push(cert)
    saveToStorage()
  }

  // 更新证书
  const updateCertificate = (index, cert) => {
    resumeData.value.certificates[index] = cert
    saveToStorage()
  }

  // 删除证书
  const removeCertificate = (index) => {
    resumeData.value.certificates.splice(index, 1)
    saveToStorage()
  }

  // 更新兴趣爱好
  const updateHobbies = (hobbies) => {
    resumeData.value.hobbies = hobbies
    saveToStorage()
  }

  // 更新社交链接
  const updateSocialLinks = (links) => {
    resumeData.value.socialLinks = { ...resumeData.value.socialLinks, ...links }
    saveToStorage()
  }

  // 设置模板
  const setTemplate = (template) => {
    resumeData.value.template = template
    saveToStorage()
  }

  // 切换模块启用状态
  const toggleSection = (section) => {
    const sections = resumeData.value.enabledSections
    const index = sections.indexOf(section)
    if (index === -1) {
      sections.push(section)
    } else {
      sections.splice(index, 1)
    }
    saveToStorage()
  }

  // 检查模块是否启用
  const isSectionEnabled = (section) => {
    return resumeData.value.enabledSections.includes(section)
  }

  // 重置简历
  const resetResume = () => {
    resumeData.value = {
      basicInfo: {
        name: '',
        gender: '',
        age: '',
        phone: '',
        email: '',
        city: '',
        avatar: '',
        targetPosition: '',
        expectedSalary: '',
        availability: ''
      },
      educations: [],
      workExperiences: [],
      projectExperiences: [],
      skills: {
        items: [],
        languages: []
      },
      awards: [],
      selfEvaluation: '',
      certificates: [],
      hobbies: '',
      socialLinks: {
        github: '',
        linkedin: '',
        blog: '',
        juejin: '',
        twitter: '',
        website: ''
      },
      template: 'classic',
      enabledSections: [...defaultEnabledSections]
    }
    saveToStorage()
  }

  // 获取导出数据（不含enabledSections，只包含开启的模块）
  const getExportData = computed(() => {
    const data = JSON.parse(JSON.stringify(resumeData.value))
    return data
  })

  return {
    resumeData,
    loadFromStorage,
    saveToStorage,
    updateBasicInfo,
    addEducation,
    updateEducation,
    removeEducation,
    addWorkExperience,
    updateWorkExperience,
    removeWorkExperience,
    addProjectExperience,
    updateProjectExperience,
    removeProjectExperience,
    updateSkills,
    addAward,
    updateAward,
    removeAward,
    updateSelfEvaluation,
    addCertificate,
    updateCertificate,
    removeCertificate,
    updateHobbies,
    updateSocialLinks,
    setTemplate,
    toggleSection,
    isSectionEnabled,
    resetResume,
    getExportData
  }
})
