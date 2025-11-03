package org.sang.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.sang.bean.UserContentPreference;

import java.util.List;

/**
 * 用户内容偏好Mapper接口
 */
@Mapper
public interface UserContentPreferenceMapper {
    /**
     * 插入用户内容偏好记录
     * @param userContentPreference 用户内容偏好实体
     * @return 插入成功的记录数
     */
    int insert(UserContentPreference userContentPreference);

    /**
     * 根据ID删除用户内容偏好记录
     * @param id 记录ID
     * @return 删除成功的记录数
     */
    int deleteById(Long id);

    /**
     * 更新用户内容偏好记录
     * @param userContentPreference 用户内容偏好实体
     * @return 更新成功的记录数
     */
    int update(UserContentPreference userContentPreference);

    /**
     * 根据ID查询用户内容偏好记录
     * @param id 记录ID
     * @return 用户内容偏好实体
     */
    UserContentPreference selectById(Long id);

    /**
     * 根据用户ID查询用户内容偏好记录
     * @param userId 用户ID
     * @return 用户内容偏好实体
     */
    UserContentPreference selectByUserId(Long userId);

    /**
     * 查询所有用户内容偏好记录
     * @return 用户内容偏好实体列表
     */
    List<UserContentPreference> selectAll();
}