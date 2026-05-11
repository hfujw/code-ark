import React, { useState, useEffect, useRef } from 'react';
import { fetchChatRecords, deleteChatRecord, sendAiMessage, getCurrentUser } from '../services/api';

const ChatList = ({ messages, setMessages }) => {
  const [inputMessage, setInputMessage] = useState('');
  const [loading, setLoading] = useState(false);
  const [chatHistory, setChatHistory] = useState([]);
  const [selectedModel, setSelectedModel] = useState('ep-20260127145356-fhd8m'); // 默认使用 Lite 模型
  const [hasMessages, setHasMessages] = useState(false);
  const [hasChatHistory, setHasChatHistory] = useState(false);
  const [user, setUser] = useState(null);
  const chatContainerRef = useRef(null);
  
  // 模型列表
  const modelOptions = [
    { value: 'ep-20260127145356-fhd8m', label: 'Doubao-Lite-1.5 (快速问答)' },
    { value: 'ep-20260127145658-8gnjv', label: 'Doubao-Pro-1.5 (深度思考)' },
    { value: 'ep-20260118224517-sldw9', label: 'Doubao-Seed-1.8 (推理)' }
  ];

  // 初始化时获取用户信息和对话历史
  useEffect(() => {
    const loadInitialData = async () => {
      const userResult = await getCurrentUser();
      if (userResult.success) {
        setUser(userResult.user);
      }
      
      setLoading(true);
      try {
        const data = await fetchChatRecords();
        if (Array.isArray(data) && data.length > 0) {
          setChatHistory(data);
          setHasChatHistory(true);
          setHasMessages(true);
        } else {
          setChatHistory([]);
          setHasChatHistory(false);
        }
      } catch (error) {
        console.error('加载对话历史失败:', error);
        setChatHistory([]);
        setHasChatHistory(false);
      } finally {
        setLoading(false);
      }
    };
    loadInitialData();
  }, []);

  // 监听消息变化并滚动到底部
  useEffect(() => {
    if (messages && messages.length > 0) {
      setHasMessages(true);
      if (chatContainerRef.current) {
        chatContainerRef.current.scrollTo({ 
          top: chatContainerRef.current.scrollHeight, 
          behavior: 'smooth' 
        });
      }
    }
  }, [messages]);

  const handleSendMessage = async () => {
    if (!inputMessage.trim()) return;

    const userMessage = {
      role: 'user',
      content: inputMessage,
      timestamp: new Date().toLocaleString()
    };
    setMessages([...messages, userMessage]);
    setInputMessage('');
    setLoading(true);

    try {
      const response = await sendAiMessage(inputMessage, selectedModel);
      const selectedModelLabel = modelOptions.find(model => model.value === selectedModel)?.label || '默认模型';
      
      const aiMessage = {
        role: 'assistant',
        content: response,
        timestamp: new Date().toLocaleString(),
        modelLabel: selectedModelLabel
      };
      setMessages(prev => [...prev, aiMessage]);
    } catch (error) {
      console.error('发送消息失败:', error);
      const errorMessage = {
        role: 'assistant',
        content: '抱歉，处理您的请求时出错了，请稍后再试。',
        timestamp: new Date().toLocaleString()
      };
      setMessages(prev => [...prev, errorMessage]);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="chat-list" style={{ display: 'flex', flexDirection: 'column', height: '100%', overflow: 'hidden' }}>
      <h1>AI问答</h1>
      
      {/* 消息列表区域 */}
      <div 
        ref={chatContainerRef}
        className="chat-container" 
        style={{ 
          flex: 1, 
          overflowY: 'auto', 
          padding: hasMessages ? '60px 40px 120px' : '60px 40px',
          transition: 'padding 0.5s ease'
        }}
      >
        <div className="chat-messages-container">
          {/* 历史对话记录 */}
          {hasChatHistory && chatHistory.map((record, index) => (
            <React.Fragment key={`history-group-${index}`}>
              <div className="message user">
                <div className="message-header">
                  <span className="role">我</span>
                  <span className="timestamp">{record.chatTime ? new Date(record.chatTime).toLocaleString() : ''}</span>
                </div>
                <div className="message-content">{record.question}</div>
              </div>
              <div className="message assistant">
                <div className="message-header">
                  <span className="role">人工智能</span>
                  {record.usedModelLabel && (
                    <span className="model-label">{record.usedModelLabel}</span>
                  )}
                  <span className="timestamp">{record.chatTime ? new Date(record.chatTime).toLocaleString() : ''}</span>
                </div>
                <div className="message-content">{record.answer}</div>
              </div>
            </React.Fragment>
          ))}
          
          {/* 分隔线 */}
          {hasChatHistory && messages.length > 0 && (
            <div className="chat-separator">
              <span>以上为历史对话</span>
            </div>
          )}
          
          {/* 当前会话消息 */}
          {messages.map((message, index) => (
            <div key={`current-${index}`} className={`message ${message.role}`}>
              <div className="message-header">
                <span className="role">{message.role === 'user' ? '我' : 'AI'}</span>
                {message.role === 'assistant' && message.modelLabel && (
                  <span className="model-label">{message.modelLabel}</span>
                )}
                <span className="timestamp">{message.timestamp}</span>
              </div>
              <div className="message-content">{message.content}</div>
            </div>
          ))}

          {loading && (
            <div className="message assistant">
              <div className="message-content">AI正在思考...</div>
            </div>
          )}
        </div> 
      </div>
      
      {/* 输入框区域 */}
      <div 
        className={`input-wrapper ${hasMessages ? 'has-messages' : 'no-messages'}`}
        style={{
          transition: 'all 0.5s ease',
          transform: hasMessages ? 'translateY(0)' : 'translateY(-50%)',
          alignSelf: hasMessages ? 'stretch' : 'center',
          width: hasMessages ? '100%' : '800px'
        }}
      >
        <div className="chat-input-wrapper">
          <textarea
            value={inputMessage}
            onChange={(e) => setInputMessage(e.target.value)}
            onKeyDown={(e) => {
              if (e.key === 'Enter' && !e.shiftKey) {
                e.preventDefault();
                handleSendMessage();
              }
            }}
            placeholder={"输入您的问题...\n按 Enter 发送，Shift+Enter 换行"}
            rows={2}
            className="chat-input-textarea"
          />
          <div className="chat-input-controls">
            <select
              id="model-select"
              className="model-select"
              value={selectedModel}
              onChange={(e) => setSelectedModel(e.target.value)}
            >
              {modelOptions.map((model) => (
                <option key={model.value} value={model.value}>
                  {model.label}
                </option>
              ))}
            </select>
            <button onClick={handleSendMessage} disabled={loading} className="send-btn-hidden">
              发送
            </button>
          </div>
        </div>
      </div>
    </div>
  );
};

export default ChatList;