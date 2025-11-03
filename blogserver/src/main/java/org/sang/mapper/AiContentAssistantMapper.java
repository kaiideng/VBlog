package org.sang.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.sang.bean.AiContentAssistant;

import java.util.List;

/**
 * AI内容助手Mapper接口
 */
@Mapper
public interface AiContentAssistantMapper {
    /**
     * 插入AI内容助手记录
     * @param aiContentAssistant AI内容助手实体
     * @return 插入成功的记录数
     */
    int insert(AiContentAssistant aiContentAssistant);

    /**
     * 根据ID删除AI内容助手记录
     * @param id 记录ID
     * @return 删除成功的记录数
     */
    int deleteById(Long id);

    /**
     * 更新AI内容助手记录
     * @param aiContentAssistant AI内容助手实体
     * @return 更新成功的记录数
     */
    int update(AiContentAssistant aiContentAssistant);

    /**
     * 根据ID查询AI内容助手记录
     * @param id 记录ID
     * @return AI内容助手实体
     */
    AiContentAssistant selectById(Long id);

    /**
     * 根据文章ID查询AI内容助手记录
     * @param articleId 文章ID
     * @return AI内容助手实体列表
     */
    List<AiContentAssistant> selectByArticleId(Long articleId);

    /**
     * 根据用户ID查询AI内容助手记录
     * @param userId 用户ID
     * @return AI内容助手实体列表
     */
    List<AiContentAssistant> selectByUserId(Long userId);

    /**
     * 根据类型查询AI内容助手记录
     * @param type 内容类型
     * @return AI内容助手实体列表
     */
    List<AiContentAssistant> selectByType(String type);

    /**
     * 查询所有AI内容助手记录
     * @return AI内容助手实体列表
     */
    List<AiContentAssistant> selectAll();
}