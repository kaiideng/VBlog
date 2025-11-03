package org.sang.service;

import org.sang.bean.ContentVersion;
import org.sang.mapper.ContentVersionMapper;
import org.sang.utils.Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.util.List;

/**
 * 内容版本服务
 */
@Service
@Transactional
public class ContentVersionService {
    
    @Autowired
    private ContentVersionMapper contentVersionMapper;
    
    /**
     * 创建新的内容版本
     * @param articleId 文章ID
     * @param content 内容
     * @param comment 版本说明
     * @return 创建的版本对象
     */
    public ContentVersion createVersion(Long articleId, String content, String comment) {
        // 获取当前文章的最新版本号
        ContentVersion latestVersion = contentVersionMapper.getLatestVersionByArticleId(articleId);
        Integer versionNumber = 1;
        if (latestVersion != null) {
            versionNumber = latestVersion.getVersionNumber() + 1;
        }
        
        ContentVersion version = new ContentVersion();
        version.setArticleId(articleId);
        version.setContent(content);
        version.setVersionNumber(versionNumber);
        version.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        version.setCreatedBy(Util.getCurrentUser().getId());
        version.setComment(comment);
        
        contentVersionMapper.createVersion(version);
        return version;
    }
    
    /**
     * 根据ID获取版本
     * @param id 版本ID
     * @return 版本对象
     */
    public ContentVersion getVersionById(Long id) {
        return contentVersionMapper.getVersionById(id);
    }
    
    /**
     * 根据文章ID获取所有版本
     * @param articleId 文章ID
     * @return 版本列表
     */
    public List<ContentVersion> getVersionsByArticleId(Long articleId) {
        return contentVersionMapper.getVersionsByArticleId(articleId);
    }
    
    /**
     * 根据文章ID和版本号获取特定版本
     * @param articleId 文章ID
     * @param versionNumber 版本号
     * @return 版本对象
     */
    public ContentVersion getVersionByArticleIdAndVersionNumber(Long articleId, Integer versionNumber) {
        return contentVersionMapper.getVersionByArticleIdAndVersionNumber(articleId, versionNumber);
    }
    
    /**
     * 获取文章的最新版本
     * @param articleId 文章ID
     * @return 最新版本对象
     */
    public ContentVersion getLatestVersionByArticleId(Long articleId) {
        return contentVersionMapper.getLatestVersionByArticleId(articleId);
    }
    
    /**
     * 获取当前用户创建的所有版本
     * @return 版本列表
     */
    public List<ContentVersion> getCurrentUserVersions() {
        Long userId = Util.getCurrentUser().getId();
        return contentVersionMapper.getVersionsByCreatedBy(userId);
    }
    
    /**
     * 删除版本
     * @param id 版本ID
     * @return 删除结果
     */
    public int deleteVersionById(Long id) {
        return contentVersionMapper.deleteVersionById(id);
    }
    
    /**
     * 删除文章的所有版本
     * @param articleId 文章ID
     * @return 删除结果
     */
    public int deleteVersionsByArticleId(Long articleId) {
        return contentVersionMapper.deleteVersionsByArticleId(articleId);
    }
}
