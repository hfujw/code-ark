import React, { useState, useEffect } from 'react';
import { fetchChatDetail } from '../services/api';

const Detail = ({ id }) => {
  const [detail, setDetail] = useState(null);

  useEffect(() => {
    if (!id) {
      return;
    }
    const loadDetail = async () => {
      try {
        const data = await fetchChatDetail(id);
        setDetail(data);
      } catch (error) {
        console.error('加载对话详情失败:', error);
      }
    };
    loadDetail();
  }, [id]);

  if (!detail) {
    return <div className="detail">
      <h1>对话详情</h1>
      <p>无对话记录</p>
    </div>;
  }

  return (
    <div className="detail">
      <h1>对话详情</h1>
      <div className="detail-grid">
        <div className="conversation-content">
          <h2>对话内容</h2>
          <div className="result-card">
            <p><strong>问题:</strong> {detail.question}</p>
            <p><strong>类型:</strong> {detail.chatType}</p>
            <p><strong>回答:</strong> {detail.answer}</p>
          </div>
        </div>
        <div className="conversation-info">
          <h2>对话信息</h2>
          <div className="violation-list">
            <p><strong>时间:</strong> {detail.chatTime ? new Date(detail.chatTime).toLocaleString() : '未知'}</p>
            <p><strong>操作人:</strong> {detail.operator || '系统'}</p>
          </div>
        </div>
        <div className="ai-analysis">
          <h2>AI分析</h2>
          <div className="suggestion-card">
            <p>{typeof detail.aiAnalysis === 'string' && detail.aiAnalysis ? detail.aiAnalysis : '无分析结果'}</p>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Detail;