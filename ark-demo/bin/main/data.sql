-- 初始化管理员用户数据
INSERT INTO `t_user` (username, password, email, phone, role) VALUES
('admin', 'admin123', 'admin@example.com', '13800138000', 'admin'),
('user', 'user123', 'user@example.com', '13900139000', 'user');



-- 初始化对话记录数据
INSERT INTO `t_chat_record` (user_id, question, chat_type, answer, ai_analysis, chat_time, operator) VALUES
(1, '如何使用AI进行数据分析', 'AI问答', 'AI可以通过机器学习算法对大量数据进行分析，识别模式和趋势，帮助企业做出更明智的决策。', 'AI分析结果：建议使用Python的scikit-learn库进行数据分析。', NOW(), 'admin'),
(2, '什么是深度学习', 'AI问答', '深度学习是机器学习的一个分支，通过模拟人脑的神经网络结构，对数据进行多层次的特征提取和学习。', 'AI分析结果：深度学习在图像识别、自然语言处理等领域有广泛应用。', NOW(), 'user');
