-- 1. 创建 AI 模型字典表
CREATE TABLE IF NOT EXISTS `t_ai_model_config` (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `model_label` VARCHAR(50) NOT NULL COMMENT '显示名称，如：豆包专业版',
    `endpoint_id` VARCHAR(100) NOT NULL COMMENT '接入点ID',
    `model_type` VARCHAR(20) DEFAULT 'chat' COMMENT '用途：chat 或 audit',
    `is_active` TINYINT(1) DEFAULT 1 COMMENT '是否启用'
);

-- 2. 插入新创建的接入点
INSERT IGNORE INTO `t_ai_model_config` (model_label, endpoint_id, model_type) VALUES  
('豆包-Lite (快速问答)', 'ep-20260127145356-fhd8m', 'chat'),
('豆包-Pro (深度审计)', 'ep-20260127145658-8gnjv', 'audit');

-- 3. 修改聊天记录表，增加模型名称字段，用于前端回显
ALTER TABLE `t_chat_record` ADD COLUMN IF NOT EXISTS `used_model_label` VARCHAR(50) AFTER `ai_analysis`;