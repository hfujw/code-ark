package com.xxx.compliance.controller;

import com.xxx.compliance.entity.User;
import com.xxx.compliance.service.UserService;
import com.xxx.compliance.util.UserSessionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    // 登录接口
    @PostMapping("/login")
    public Map<String, Object> login(@RequestParam String username, @RequestParam String password, HttpServletResponse response) {
        Map<String, Object> result = new HashMap<>();
        try {
            User user = userService.login(username, password);
            if (user != null) {
                // 生成会话ID
                String sessionId = UserSessionUtil.generateSessionId();
                // 存储会话
                UserSessionUtil.setSession(sessionId, user);
                // 设置Cookie
                Cookie cookie = new Cookie("sessionId", sessionId);
                cookie.setPath("/");
                cookie.setMaxAge(86400); // 24小时
                response.addCookie(cookie);
                // 返回登录结果
                result.put("success", true);
                result.put("user", user);
            } else {
                result.put("success", false);
                result.put("message", "用户名或密码错误");
            }
        } catch (Exception e) {
            e.printStackTrace();
            result.put("success", false);
            result.put("message", "登录失败: " + e.getMessage());
        }
        return result;
    }
    
    // 注册接口
    @PostMapping("/register")
    public Map<String, Object> register(@RequestBody User user) {
        Map<String, Object> result = new HashMap<>();
        User registeredUser = userService.register(user);
        if (registeredUser != null) {
            result.put("success", true);
            result.put("message", "注册成功");
        } else {
            result.put("success", false);
            result.put("message", "用户名已存在");
        }
        return result;
    }
    
    // 登出接口
    @PostMapping("/logout")
    public Map<String, Object> logout(HttpServletRequest request, HttpServletResponse response) {
        Map<String, Object> result = new HashMap<>();
        // 获取Cookie中的会话ID
        String sessionId = getSessionIdFromCookie(request);
        if (sessionId != null) {
            // 删除会话
            UserSessionUtil.removeSession(sessionId);
            // 删除Cookie
            Cookie cookie = new Cookie("sessionId", "");
            cookie.setPath("/");
            cookie.setMaxAge(0);
            response.addCookie(cookie);
        }
        result.put("success", true);
        result.put("message", "登出成功");
        return result;
    }
    
    // 获取当前用户信息
    @GetMapping("/current")
    public Map<String, Object> getCurrentUser(HttpServletRequest request) {
        Map<String, Object> result = new HashMap<>();
        // 获取Cookie中的会话ID
        String sessionId = getSessionIdFromCookie(request);
        if (sessionId != null) {
            // 获取用户信息
            User user = UserSessionUtil.getSession(sessionId);
            if (user != null) {
                result.put("success", true);
                result.put("user", user);
                return result;
            }
        }
        result.put("success", false);
        result.put("message", "未登录");
        return result;
    }
    
    // 获取所有用户信息（管理员权限）
    @GetMapping("/all")
    public Map<String, Object> getAllUsers(HttpServletRequest request) {
        Map<String, Object> result = new HashMap<>();
        // 验证管理员权限
        if (!isAdmin(request)) {
            result.put("success", false);
            result.put("message", "无权限访问");
            return result;
        }
        // 获取所有用户
        List<User> users = userService.getAllUsers();
        result.put("success", true);
        result.put("users", users);
        return result;
    }
    
    // 更新用户信息
    @PutMapping("/update")
    public Map<String, Object> updateUser(@RequestBody User user, HttpServletRequest request) {
        Map<String, Object> result = new HashMap<>();
        // 验证权限
        if (!isAdmin(request) && !isCurrentUser(request, user.getId())) {
            result.put("success", false);
            result.put("message", "无权限操作");
            return result;
        }
        // 更新用户信息
        int rows = userService.updateUser(user);
        if (rows > 0) {
            result.put("success", true);
            result.put("message", "更新成功");
        } else {
            result.put("success", false);
            result.put("message", "更新失败");
        }
        return result;
    }
    
    // 删除用户（管理员权限）
    @DeleteMapping("/delete/{id}")
    public Map<String, Object> deleteUser(@PathVariable Long id, HttpServletRequest request) {
        Map<String, Object> result = new HashMap<>();
        // 验证管理员权限
        if (!isAdmin(request)) {
            result.put("success", false);
            result.put("message", "无权限操作");
            return result;
        }
        // 删除用户
        int rows = userService.deleteUser(id);
        if (rows > 0) {
            result.put("success", true);
            result.put("message", "删除成功");
        } else {
            result.put("success", false);
            result.put("message", "删除失败");
        }
        return result;
    }
    
    // 辅助方法：从Cookie中获取会话ID
    private String getSessionIdFromCookie(HttpServletRequest request) {
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                if ("sessionId".equals(cookie.getName())) {
                    return cookie.getValue();
                }
            }
        }
        return null;
    }
    
    // 辅助方法：验证是否为管理员
    private boolean isAdmin(HttpServletRequest request) {
        String sessionId = getSessionIdFromCookie(request);
        if (sessionId != null) {
            User user = UserSessionUtil.getSession(sessionId);
            if (user != null && "admin".equals(user.getRole())) {
                return true;
            }
        }
        return false;
    }
    
    // 辅助方法：验证是否为当前用户
    private boolean isCurrentUser(HttpServletRequest request, Long userId) {
        String sessionId = getSessionIdFromCookie(request);
        if (sessionId != null) {
            User user = UserSessionUtil.getSession(sessionId);
            if (user != null && user.getId().equals(userId)) {
                return true;
            }
        }
        return false;
    }
}
