package com.ruoyi.teach.service.impl;

import com.ruoyi.teach.domain.entity.ProjectInfo;
import com.ruoyi.teach.mapper.ProjectInfoMapper;
import com.ruoyi.teach.service.IProjectInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectInfoServiceImpl implements IProjectInfoService {

    private final ProjectInfoMapper projectInfoMapper;

    @Override
    public List<ProjectInfo> findByConditions(String prjName, String prjCode, String prjStatus,
                                              String manager, Integer pageNum, Integer pageSize) {
        if (pageNum == null || pageSize == null) {
            return Collections.emptyList();
        }
        return projectInfoMapper.findByConditions(prjName, prjCode, prjStatus, manager, pageNum, pageSize);
    }

    @Override
    public ProjectInfo getById(Long id) {
        return projectInfoMapper.selectById(id);
    }

    @Override
    public int add(ProjectInfo projectInfo) {
        return projectInfoMapper.insert(projectInfo);  // 交给Mapper执行SQL
    }

    @Override
    public int edit(ProjectInfo projectInfo) {
        return projectInfoMapper.updateById(projectInfo);
    }

    @Override
    public int deleteById(Long id) {
        return projectInfoMapper.softDeleteById(id);
    }

    @Override
    public int batchDelete(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return 0;
        }
        return projectInfoMapper.batchSoftDelete(ids);
    }
}
