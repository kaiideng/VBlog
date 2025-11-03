package org.sang.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.sang.bean.ContentVersion;

import java.util.List;

/**
 * 内容版本Mapper
 */
@Mapper
public interface ContentVersionMapper {
    /**
     * 创建新的内容版本
     * @param version 内容版本对象
     * @return 受影响的行数
     */
    int createVersion(ContentVersion version);
    
    /**
     * 根据ID获取内容版本
     * @param id 版本ID
     * @return 内容版本对象
     */
    ContentVersion getVersionById(Long id);
    
    /**
     * 根据文章ID获取版本列表
     * @param articleId 文章ID
     * @return 内容版本对象列表
     */
    List<ContentVersion> getVersionsByArticleId(Long articleId);
    
    /**
     * 根据文章ID和版本号获取特定版本
     * @param articleId 文章ID
     * @param versionNumber 版本号
     * @return 内容版本对象
     */
    ContentVersion getVersionByArticleIdAndVersionNumber(@Param("articleId") Long articleId, @Param("versionNumber") Integer versionNumber);
    
    /**
     * 获取文章的最新版本
     * @param articleId 文章ID
     * @return 最新的内容版本对象
     */
    ContentVersion getLatestVersionByArticleId(Long articleId);
    
    /**
     * 根据创建者ID获取版本列表
     * @param createdBy 创建者ID
     * @return 内容版本对象列表
     */
    List<ContentVersion> getVersionsByCreatedBy(Long createdBy);
    
    /**
     * 删除内容版本
     * @param id 版本ID
     * @return 受影响的行数
     */
    int deleteVersionById(Long id);
    
    /**
     * 删除文章的所有版本
     * @param articleId 文章ID
     * @return 受影响的行数
     */
    int deleteVersionsByArticleId(Long articleId);
}