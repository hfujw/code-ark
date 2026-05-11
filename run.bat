@echo off
echo 启动审计系统...
echo.

echo 1. 启动后端服务...
start cmd /k "cd ark-demo && gradle-8.7\bin\gradle.bat bootRun"
timeout /t 10 /nobreak > nul

echo.
echo 2. 启动前端服务...
start cmd /k "cd ark-frontend && npm run dev"

echo.
echo 系统启动完成！
echo 前端访问地址: http://localhost:5173/
echo 后端API地址: http://localhost:8080/audit
echo 按任意键退出...
pause > nul