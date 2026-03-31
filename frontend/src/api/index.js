import axios from 'axios'

const api = axios.create({
  baseURL: '/api',
  timeout: 30000,
  headers: {
    'Content-Type': 'application/json'
  }
})

// 导出简历为PDF，返回 Blob
export const exportPdf = async (resumeData) => {
  const res = await api.post('/resume/export/pdf', resumeData, { responseType: 'blob' })
  return res.data
}

// 导出简历为Word，返回 Blob
export const exportWord = async (resumeData) => {
  const res = await api.post('/resume/export/word', resumeData, { responseType: 'blob' })
  return res.data
}

// 健康检查
export const healthCheck = () => {
  return api.get('/resume/health')
}

export default api
