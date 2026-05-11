package com.xxx.compliance.mapper;

import com.xxx.compliance.entity.ChatRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

//查询对话记录
@Mapper
public interface ChatRecordMapper {
    int insert(ChatRecord chatRecord);
    List<ChatRecord> selectAll(Map<String, Object> params);
    ChatRecord selectById(@Param("id") Long id);
    int delete(@Param("id") Long id);
}