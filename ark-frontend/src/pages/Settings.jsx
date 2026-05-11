import React, { useState, useEffect } from 'react';
import { getCurrentUser, getAllUsers } from '../services/api';

const Settings = ({ user, theme, setTheme }) => {
  const [users, setUsers] = useState([]);
  const [isLoading, setIsLoading] = useState(false);

  // 加载用户列表（管理员权限）
  useEffect(() => {
    const loadUsers = async () => {
      if (user && user.role === 'admin') {
        setIsLoading(true);
        try {
          const result = await getAllUsers();
          if (result.success) {
            setUsers(result.users);
          }
        } catch (error) {
          console.error('加载用户列表失败:', error);
        } finally {
          setIsLoading(false);
        }
      }
    };
    loadUsers();
  }, [user]);

  // 未登录状态
  if (!user) {
    return (
      <div className="settings">
        <h1>系统设置</h1>
        <div className="settings-form">
          <p className="login-required">请先登录后查看和修改设置</p>
        </div>
      </div>
    );
  }

  return (
    <div className="settings" style={{
      padding: '40px',
      minHeight: '100vh'
    }}>
      <h1 style={{
        fontSize: '24px',
        marginBottom: '30px',
        color: theme === 'dark' ? '#e0e0e0' : '#333333'
      }}>系统设置</h1>
      
      {/* 个人设置 */}
      <div className="settings-form" style={{
        backgroundColor: theme === 'dark' ? '#1e1e1e' : '#ffffff',
        borderRadius: '12px',
        boxShadow: theme === 'dark' ? '0 4px 15px rgba(0, 0, 0, 0.1)' : '0 4px 15px rgba(0, 0, 0, 0.1)',
        padding: '25px',
        marginBottom: '30px'
      }}>
        <h2 style={{
          fontSize: '18px',
          marginBottom: '20px',
          color: theme === 'dark' ? '#e0e0e0' : '#333333'
        }}>个人设置</h2>
        <div className="form-group" style={{ marginBottom: '20px' }}>
          <label style={{
            display: 'block',
            marginBottom: '8px',
            color: theme === 'dark' ? '#e0e0e0' : '#333333',
            fontWeight: '500'
          }}>主题</label>
          <select 
            value={theme}
            onChange={(e) => setTheme(e.target.value)}
            style={{
              width: '100%',
              padding: '10px',
              borderRadius: '8px',
              border: `1px solid ${theme === 'dark' ? '#333' : '#e0e0e0'}`,
              fontSize: '14px',
              backgroundColor: theme === 'dark' ? '#2d2d2d' : '#ffffff',
              color: theme === 'dark' ? '#e0e0e0' : '#333333',
              cursor: 'pointer'
            }}
          >
            <option value="dark">深色主题</option>
            <option value="light">浅色主题</option>
          </select>
        </div>
        <p style={{ 
          marginTop: '16px', 
          color: theme === 'dark' ? '#999' : '#666',
          fontSize: '14px'
        }}>
          AI模型选择已集成到聊天界面中，可在对话时直接选择。
        </p>
      </div>

      {/* 管理员设置 */}
      {user.role === 'admin' && (
        <div className="settings-form admin-settings" style={{
          backgroundColor: theme === 'dark' ? '#1e1e1e' : '#ffffff',
          borderRadius: '12px',
          boxShadow: theme === 'dark' ? '0 4px 15px rgba(0, 0, 0, 0.1)' : '0 4px 15px rgba(0, 0, 0, 0.1)',
          padding: '25px',
          marginBottom: '30px'
        }}>
          <h2 style={{
            fontSize: '18px',
            marginBottom: '20px',
            color: theme === 'dark' ? '#e0e0e0' : '#333333'
          }}>管理员设置</h2>
          <h3 style={{
            fontSize: '16px',
            marginBottom: '15px',
            color: theme === 'dark' ? '#e0e0e0' : '#333333'
          }}>用户管理</h3>
          {isLoading ? (
            <p style={{ color: theme === 'dark' ? '#999' : '#666' }}>加载中...</p>
          ) : (
            <table style={{
              width: '100%',
              borderCollapse: 'collapse',
              backgroundColor: theme === 'dark' ? '#2d2d2d' : '#f8f9fa',
              borderRadius: '8px',
              overflow: 'hidden'
            }}>
              <thead style={{ backgroundColor: theme === 'dark' ? '#333' : '#667eea' }}>
                <tr>
                  <th style={{
                    padding: '12px 15px',
                    textAlign: 'left',
                    color: theme === 'dark' ? '#e0e0e0' : '#ffffff',
                    borderBottom: `1px solid ${theme === 'dark' ? '#444' : '#e0e0e0'}`
                  }}>ID</th>
                  <th style={{
                    padding: '12px 15px',
                    textAlign: 'left',
                    color: theme === 'dark' ? '#e0e0e0' : '#ffffff',
                    borderBottom: `1px solid ${theme === 'dark' ? '#444' : '#e0e0e0'}`
                  }}>用户名</th>
                  <th style={{
                    padding: '12px 15px',
                    textAlign: 'left',
                    color: theme === 'dark' ? '#e0e0e0' : '#ffffff',
                    borderBottom: `1px solid ${theme === 'dark' ? '#444' : '#e0e0e0'}`
                  }}>邮箱</th>
                  <th style={{
                    padding: '12px 15px',
                    textAlign: 'left',
                    color: theme === 'dark' ? '#e0e0e0' : '#ffffff',
                    borderBottom: `1px solid ${theme === 'dark' ? '#444' : '#e0e0e0'}`
                  }}>电话</th>
                  <th style={{
                    padding: '12px 15px',
                    textAlign: 'left',
                    color: theme === 'dark' ? '#e0e0e0' : '#ffffff',
                    borderBottom: `1px solid ${theme === 'dark' ? '#444' : '#e0e0e0'}`
                  }}>角色</th>
                  <th style={{
                    padding: '12px 15px',
                    textAlign: 'left',
                    color: theme === 'dark' ? '#e0e0e0' : '#ffffff',
                    borderBottom: `1px solid ${theme === 'dark' ? '#444' : '#e0e0e0'}`
                  }}>操作</th>
                </tr>
              </thead>
              <tbody>
                {users.map(userItem => (
                  <tr key={userItem.id} style={{
                    backgroundColor: theme === 'dark' ? '#2d2d2d' : '#ffffff',
                    borderBottom: `1px solid ${theme === 'dark' ? '#333' : '#e0e0e0'}`
                  }}>
                    <td style={{
                      padding: '12px 15px',
                      color: theme === 'dark' ? '#e0e0e0' : '#333333'
                    }}>{userItem.id}</td>
                    <td style={{
                      padding: '12px 15px',
                      color: theme === 'dark' ? '#e0e0e0' : '#333333'
                    }}>{userItem.username}</td>
                    <td style={{
                      padding: '12px 15px',
                      color: theme === 'dark' ? '#e0e0e0' : '#333333'
                    }}>{userItem.email}</td>
                    <td style={{
                      padding: '12px 15px',
                      color: theme === 'dark' ? '#e0e0e0' : '#333333'
                    }}>{userItem.phone}</td>
                    <td style={{
                      padding: '12px 15px',
                      color: theme === 'dark' ? '#e0e0e0' : '#333333'
                    }}>{userItem.role === 'admin' ? '管理员' : '用户'}</td>
                    <td style={{
                      padding: '12px 15px',
                      color: theme === 'dark' ? '#e0e0e0' : '#333333'
                    }}>
                      <button style={{
                        padding: '6px 12px',
                        marginRight: '8px',
                        borderRadius: '4px',
                        border: 'none',
                        backgroundColor: theme === 'dark' ? '#3498db' : '#3498db',
                        color: '#ffffff',
                        cursor: 'pointer',
                        fontSize: '12px'
                      }}>编辑</button>
                      <button style={{
                        padding: '6px 12px',
                        borderRadius: '4px',
                        border: 'none',
                        backgroundColor: theme === 'dark' ? '#e74c3c' : '#e74c3c',
                        color: '#ffffff',
                        cursor: 'pointer',
                        fontSize: '12px'
                      }}>删除</button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          )}
        </div>
      )}
    </div>
  );
};

export default Settings;