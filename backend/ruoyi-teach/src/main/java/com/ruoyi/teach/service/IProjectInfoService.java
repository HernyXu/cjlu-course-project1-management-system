package com.ruoyi.teach.service;

import com.ruoyi.teach.domain.entity.ProjectInfo;

import java.util.List;

public interface IProjectInfoService {

    /**
     * 分页条件查询
     */
    List<ProjectInfo> findByConditions(
            String prjName,
            String prjCode,
            String prjStatus,
            String manager,
            Integer pageNum,
            Integer pageSize
    );

    /**
     * 根据 ID 查详情
     */
    ProjectInfo getById(Long id);

    /**
     * 新增
     */
    int add(ProjectInfo projectInfo);

    /**
     * 编辑
     */
    int edit(ProjectInfo projectInfo);

    /**
     * 单条软删除
     */
    int deleteById(Long id);

    /**
     * 批量软删除
     */
    int batchDelete(List<Long> ids);
}
