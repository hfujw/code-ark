package com.xxx.compliance.service;

import com.xxx.compliance.entity.AiModelConfig;
import java.util.List;

public interface AiModelConfigService {
    List<AiModelConfig> getActiveModels();
    AiModelConfig getModelById(Long id);
    AiModelConfig getModelByEndpointId(String endpointId);
    List<AiModelConfig> getModelsByType(String modelType);
}