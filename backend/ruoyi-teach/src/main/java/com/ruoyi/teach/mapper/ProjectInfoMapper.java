package com.ruoyi.teach.mapper;

import com.ruoyi.teach.domain.entity.ProjectInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ProjectInfoMapper {

    /**
     * 分页条件查询（软删除过滤在 XML 的 WHERE 中处理）
     */
    List<ProjectInfo> findByConditions(
            @Param("prjName")   String prjName,
            @Param("prjCode")   String prjCode,
            @Param("prjStatus") String prjStatus,
            @Param("manager")   String manager,
            @Param("pageNum")   Integer pageNum,
            @Param("pageSize")  Integer pageSize
    );

    /**
     * 根据 ID 查详情
     */
    ProjectInfo selectById(@Param("id") Long id);

    /**
     * 新增
     */
    int insert(ProjectInfo projectInfo);

    /**
     * 按 ID 更新
     */
    int updateById(ProjectInfo projectInfo);

    /**
     * 软删除（设置 DeleteTime）
     */
    int softDeleteById(@Param("id") Long id);

    /**
     * 批量软删除
     */
    int batchSoftDelete(@Param("ids") List<Long> ids);
}
