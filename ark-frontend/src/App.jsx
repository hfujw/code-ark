import { useState, useEffect } from 'react'
import ChatList from './pages/ChatList'
import Settings from './pages/Settings'
import { getCurrentUser, userLogin, userLogout, userRegister } from './services/api'
import './App.css'

function App() {
  const [currentPage, setCurrentPage] = useState('chatList')
  const [selectedRecordId, setSelectedRecordId] = useState(null)
  const [user, setUser] = useState(null)
  const [showLoginModal, setShowLoginModal] = useState(false)
  const [showRegisterModal, setShowRegisterModal] = useState(false)
  const [loginForm, setLoginForm] = useState({ username: '', password: '' })
  const [registerForm, setRegisterForm] = useState({ username: '', password: '', email: '', phone: '' })
  const [loginError, setLoginError] = useState('')
  const [registerError, setRegisterError] = useState('')
  const [messages, setMessages] = useState([])
  const [theme, setTheme] = useState('dark'); // 默认深色主题

  // 初始化时获取用户信息
  useEffect(() => {
    const loadUser = async () => {
      const result = await getCurrentUser()
      if (result.success) {
        setUser(result.user)
      }
    }
    loadUser()
  }, [])

  // 处理登录
  const handleLogin = async (e) => {
    e.preventDefault()
    const result = await userLogin(loginForm.username, loginForm.password)
    if (result.success) {
      setUser(result.user)
      setShowLoginModal(false)
      setLoginError('')
    } else {
      setLoginError(result.message || '登录失败')
    }
  }

  // 处理注册
  const handleRegister = async (e) => {
    e.preventDefault()
    const result = await userRegister(registerForm)
    if (result.success) {
      setRegisterError('')
      setShowRegisterModal(false)
      setShowLoginModal(true)
      setRegisterForm({ username: '', password: '', email: '', phone: '' })
    } else {
      setRegisterError(result.message || '注册失败')
    }
  }

  // 处理登出
  const handleLogout = async () => {
    const result = await userLogout()
    if (result.success) {
      setUser(null)
    }
  }

  const renderPage = () => {
    switch (currentPage) {
      case 'chatList':
        return <ChatList 
          messages={messages}
          setMessages={setMessages}
        />
      case 'settings':
        return <Settings user={user} theme={theme} setTheme={setTheme} />
      default:
        return <ChatList 
          messages={messages}
          setMessages={setMessages}
        />
    }
  }

  const [sidebarCollapsed, setSidebarCollapsed] = useState(false);

  return (
    <div className={`app ${theme === 'dark' ? 'gemini-theme' : 'light-theme'}`}>
      {/* 顶部导航栏 */}
      <header className="top-nav">
        <div className="nav-left">
          <button 
            className="sidebar-toggle" 
            onClick={() => setSidebarCollapsed(!sidebarCollapsed)}
          >
            ☰
          </button>
          <h1 className="app-title">AI智能助手</h1>
        </div>
        <div className="nav-right">
          {user ? (
            <div className="user-menu">
              <span className="user-avatar">{user.username.charAt(0).toUpperCase()}</span>
              <div className="user-dropdown">
                <span className="username">{user.username}</span>
                <span className="user-role">{user.role === 'admin' ? '管理员' : '用户'}</span>
                <button className="logout-btn" onClick={handleLogout}>登出</button>
              </div>
            </div>
          ) : (
            <button className="login-btn" onClick={() => setShowLoginModal(true)}>登录</button>
          )}
        </div>
      </header>
      
      <div className="main-container">
        {/* 侧边栏 */}
        <nav className={`sidebar ${sidebarCollapsed ? 'collapsed' : ''}`}>
          <div className="sidebar-content">
            <div className="nav-section">
              <h3>导航</h3>
              <button onClick={() => setCurrentPage('chatList')} className={currentPage === 'chatList' ? 'active' : ''}>
                AI问答
              </button>
            </div>
            
            <div className="nav-section">
              <h3>我的内容</h3>
              <button onClick={() => setCurrentPage('chatList')}>我的对话</button>
            </div>
          </div>
          
          {/* 底部设置按钮 */}
          <div className="sidebar-bottom">
            <button onClick={() => setCurrentPage('settings')} className="settings-btn">
              设置
            </button>
          </div>
        </nav>
        
        {/* 主内容区域 */}
        <main className="content">
          {renderPage()}
        </main>
      </div>

      {/* 登录模态框 */}
      {showLoginModal && (
        <div className="modal-overlay">
          <div className="modal-content">
            <h2>用户登录</h2>
            {loginError && <div className="error-message">{loginError}</div>}
            <form onSubmit={handleLogin}>
              <div className="form-group">
                <label htmlFor="username">用户名</label>
                <input
                  type="text"
                  id="username"
                  name="username"
                  value={loginForm.username}
                  onChange={(e) => setLoginForm({ ...loginForm, username: e.target.value })}
                  required
                />
              </div>
              <div className="form-group">
                <label htmlFor="password">密码</label>
                <input
                  type="password"
                  id="password"
                  name="password"
                  value={loginForm.password}
                  onChange={(e) => setLoginForm({ ...loginForm, password: e.target.value })}
                  required
                />
              </div>
              <div className="form-actions">
                <button type="button" className="cancel-btn" onClick={() => setShowLoginModal(false)}>取消</button>
                <button type="submit" className="submit-btn">登录</button>
              </div>
            </form>
            <div className="login-hint">
              <p>还没有账号？<span className="link" onClick={() => { setShowLoginModal(false); setShowRegisterModal(true); }}>立即注册</span></p>
              <p>默认账户：</p>
              <p>管理员：admin / admin123</p>
              <p>用户：user / user123</p>
            </div>
          </div>
        </div>
      )}

      {/* 注册模态框 */}
      {showRegisterModal && (
        <div className="modal-overlay">
          <div className="modal-content">
            <h2>用户注册</h2>
            {registerError && <div className="error-message">{registerError}</div>}
            <form onSubmit={handleRegister}>
              <div className="form-group">
                <label htmlFor="reg-username">用户名</label>
                <input
                  type="text"
                  id="reg-username"
                  name="username"
                  value={registerForm.username}
                  onChange={(e) => setRegisterForm({ ...registerForm, username: e.target.value })}
                  required
                />
              </div>
              <div className="form-group">
                <label htmlFor="reg-password">密码</label>
                <input
                  type="password"
                  id="reg-password"
                  name="password"
                  value={registerForm.password}
                  onChange={(e) => setRegisterForm({ ...registerForm, password: e.target.value })}
                  required
                />
              </div>
              <div className="form-group">
                <label htmlFor="reg-email">邮箱（可选）</label>
                <input
                  type="email"
                  id="reg-email"
                  name="email"
                  value={registerForm.email}
                  onChange={(e) => setRegisterForm({ ...registerForm, email: e.target.value })}
                />
              </div>
              <div className="form-group">
                <label htmlFor="reg-phone">手机号（可选）</label>
                <input
                  type="tel"
                  id="reg-phone"
                  name="phone"
                  value={registerForm.phone}
                  onChange={(e) => setRegisterForm({ ...registerForm, phone: e.target.value })}
                />
              </div>
              <div className="form-actions">
                <button type="button" className="cancel-btn" onClick={() => setShowRegisterModal(false)}>取消</button>
                <button type="submit" className="submit-btn">注册</button>
              </div>
            </form>
            <div className="login-hint">
              <p>已有账号？<span className="link" onClick={() => { setShowRegisterModal(false); setShowLoginModal(true); }}>立即登录</span></p>
            </div>
          </div>
        </div>
      )}
    </div>
  )
}

export default App
