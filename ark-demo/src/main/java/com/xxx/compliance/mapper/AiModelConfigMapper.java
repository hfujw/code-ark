package com.xxx.compliance.mapper;

import com.xxx.compliance.entity.AiModelConfig;
import java.util.List;

public interface AiModelConfigMapper {
    List<AiModelConfig> selectActiveModels();
    AiModelConfig selectById(Long id);
    AiModelConfig selectByEndpointId(String endpointId);
    List<AiModelConfig> selectByModelType(String modelType);
}