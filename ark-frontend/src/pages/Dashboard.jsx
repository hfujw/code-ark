import React, { useState, useEffect } from 'react';
import { fetchChatStats } from '../services/api';

const Dashboard = () => {
  const [stats, setStats] = useState({
    totalChats: 0,
    totalMessages: 0
  });

  useEffect(() => {
    const loadStats = async () => {
      try {
        const data = await fetchChatStats();
        setStats(data);
      } catch (error) {
        console.error('加载统计数据失败:', error);
      }
    };
    loadStats();
  }, []);

  return (
    <div className="dashboard">
      <h1>仪表盘</h1>
      <div className="dashboard-grid">
        <div className="card">
          <h3>对话统计</h3>
          <p>总对话数: {stats.totalChats}</p>
          <p>系统状态: 正常运行</p>
        </div>
        <div className="card">
          <h3>系统信息</h3>
          <p>AI模型: 本地模型</p>
          <p>响应时间: 快速</p>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;