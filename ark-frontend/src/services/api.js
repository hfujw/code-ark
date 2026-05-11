const API_BASE_URL = 'http://localhost:8080/chat';

// 通用请求配置
const requestOptions = {
  credentials: 'include', // 包含Cookie，支持用户认证
};

// 对话相关API
export const fetchChatStats = async () => {
  try {
    const response = await fetch(`${API_BASE_URL}/stats`, requestOptions);
    return await response.json();
  } catch (error) {
    console.error('获取统计数据失败:', error);
    throw error;
  }
};

export const fetchChatRecords = async (keyword = '') => {
  try {
    const url = keyword ? `${API_BASE_URL}/records?keyword=${encodeURIComponent(keyword)}` : `${API_BASE_URL}/records`;
    const response = await fetch(url, requestOptions);
    const text = await response.text();
    if (text.trim() === '') {
      return [];
    }
    return JSON.parse(text);
  } catch (error) {
    console.error('获取对话记录失败:', error);
    return [];
  }
};

export const deleteChatRecord = async (id) => {
  try {
    const response = await fetch(`${API_BASE_URL}/records/${id}`, {
      ...requestOptions,
      method: 'DELETE',
    });
    return await response.json();
  } catch (error) {
    console.error('删除对话记录失败:', error);
    throw error;
  }
};

export const fetchChatDetail = async (id) => {
  try {
    const response = await fetch(`${API_BASE_URL}/detail/${id}`, requestOptions);
    const text = await response.text();
    if (text.trim() === '') {
      return null;
    }
    const data = JSON.parse(text);
    // 确保返回的对象有必要的属性
    return {
      question: data?.question || '',
      chatType: data?.chatType || '',
      answer: data?.answer || '',
      aiAnalysis: data?.aiAnalysis || ''
    };
  } catch (error) {
    console.error('获取对话详情失败:', error);
    return null;
  }
};

// 系统设置相关API
export const fetchSystemSettings = async () => {
  try {
    const response = await fetch('http://localhost:8080/settings', requestOptions);
    return await response.json();
  } catch (error) {
    console.error('获取系统设置失败:', error);
    return {
      aiModelType: 'local',
      aiModelUrl: '',
      aiApiKey: '',
      userName: 'system',
      userRole: '管理员'
    };
  }
};

export const saveSystemSettings = async (settings) => {
  try {
    const response = await fetch('http://localhost:8080/settings', {
      ...requestOptions,
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(settings),
    });
    return response.ok;
  } catch (error) {
    console.error('保存系统设置失败:', error);
    return false;
  }
};

// AI问答相关API
export const sendAiMessage = async (message, modelId = 'ep-20260127145356-fhd8m') => {
  try {
    // 打印发送的消息，用于调试
    console.log('API服务发送的消息:', message);
    console.log('API服务发送的模型ID:', modelId);
    
    const response = await fetch('http://localhost:8080/ai/chat', {
      ...requestOptions,
      method: 'POST',
      headers: {
        'Content-Type': 'application/x-www-form-urlencoded',
      },
      body: new URLSearchParams({
        message: message,
        modelId: modelId,
      }),
    });
    
    // 打印响应状态，用于调试
    console.log('API服务响应状态:', response.status);
    
    const text = await response.text();
    
    // 打印响应内容，用于调试
    console.log('API服务响应内容:', text);
    
    return text;
  } catch (error) {
    console.error('发送AI消息失败:', error);
    throw error;
  }
};

// 用户相关API
export const userLogin = async (username, password) => {
  try {
    const response = await fetch('http://localhost:8080/user/login', {
      ...requestOptions,
      method: 'POST',
      headers: {
        'Content-Type': 'application/x-www-form-urlencoded',
      },
      body: new URLSearchParams({
        username: username,
        password: password,
      }),
    });
    return await response.json();
  } catch (error) {
    console.error('登录失败:', error);
    return { success: false, message: '登录失败' };
  }
};

export const userRegister = async (user) => {
  try {
    const response = await fetch('http://localhost:8080/user/register', {
      ...requestOptions,
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(user),
    });
    return await response.json();
  } catch (error) {
    console.error('注册失败:', error);
    return { success: false, message: '注册失败' };
  }
};

export const getCurrentUser = async () => {
  try {
    const response = await fetch('http://localhost:8080/user/current', requestOptions);
    return await response.json();
  } catch (error) {
    console.error('获取用户信息失败:', error);
    return { success: false };
  }
};

export const userLogout = async () => {
  try {
    const response = await fetch('http://localhost:8080/user/logout', {
      ...requestOptions,
      method: 'POST',
    });
    return await response.json();
  } catch (error) {
    console.error('登出失败:', error);
    return { success: false };
  }
};

export const getAllUsers = async () => {
  try {
    const response = await fetch('http://localhost:8080/user/all', requestOptions);
    return await response.json();
  } catch (error) {
    console.error('获取用户列表失败:', error);
    return { success: false };
  }
};

