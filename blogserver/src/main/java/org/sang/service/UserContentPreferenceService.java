package org.sang.service;

import org.sang.bean.UserContentPreference;
import org.sang.mapper.UserContentPreferenceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 用户内容偏好服务接口及实现
 */
@Service
@Transactional
public class UserContentPreferenceService {
    @Autowired
    private UserContentPreferenceMapper userContentPreferenceMapper;

    /**
     * 保存用户内容偏好
     * @param userContentPreference 用户内容偏好实体
     * @return 保存成功的记录数
     */
    public int saveUserContentPreference(UserContentPreference userContentPreference) {
        return userContentPreferenceMapper.insert(userContentPreference);
    }

    /**
     * 根据ID删除用户内容偏好
     * @param id 记录ID
     * @return 删除成功的记录数
     */
    public int deleteUserContentPreferenceById(Long id) {
        return userContentPreferenceMapper.deleteById(id);
    }

    /**
     * 更新用户内容偏好
     * @param userContentPreference 用户内容偏好实体
     * @return 更新成功的记录数
     */
    public int updateUserContentPreference(UserContentPreference userContentPreference) {
        return userContentPreferenceMapper.update(userContentPreference);
    }

    /**
     * 根据ID获取用户内容偏好
     * @param id 记录ID
     * @return 用户内容偏好实体
     */
    public UserContentPreference getUserContentPreferenceById(Long id) {
        return userContentPreferenceMapper.selectById(id);
    }

    /**
     * 根据用户ID获取用户内容偏好
     * @param userId 用户ID
     * @return 用户内容偏好实体
     */
    public UserContentPreference getUserContentPreferenceByUserId(Long userId) {
        return userContentPreferenceMapper.selectByUserId(userId);
    }

    /**
     * 获取所有用户内容偏好
     * @return 用户内容偏好实体列表
     */
    public List<UserContentPreference> getAllUserContentPreference() {
        return userContentPreferenceMapper.selectAll();
    }
}
