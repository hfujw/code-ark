package com.xxx.compliance.service.impl;

import com.xxx.compliance.entity.AiModelConfig;
import com.xxx.compliance.mapper.AiModelConfigMapper;
import com.xxx.compliance.service.AiModelConfigService;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.List;

@Service
public class AiModelConfigServiceImpl implements AiModelConfigService {

    @Resource
    private AiModelConfigMapper aiModelConfigMapper;

    @Override
    public List<AiModelConfig> getActiveModels() {
        return aiModelConfigMapper.selectActiveModels();
    }

    @Override
    public AiModelConfig getModelById(Long id) {
        return aiModelConfigMapper.selectById(id);
    }

    @Override
    public AiModelConfig getModelByEndpointId(String endpointId) {
        return aiModelConfigMapper.selectByEndpointId(endpointId);
    }

    @Override
    public List<AiModelConfig> getModelsByType(String modelType) {
        return aiModelConfigMapper.selectByModelType(modelType);
    }
}