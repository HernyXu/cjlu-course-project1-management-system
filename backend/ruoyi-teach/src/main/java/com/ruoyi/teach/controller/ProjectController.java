package com.ruoyi.teach.controller;

import com.ruoyi.common.core.controller.TeachBaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.teach.domain.entity.ProjectInfo;
import com.ruoyi.teach.service.IProjectInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/research/ProjectInfo")
public class ProjectController extends TeachBaseController {

    private final IProjectInfoService projectInfoService;

    /**
     * 1. 分页条件查询项目列表
     * GET /research/ProjectInfo/list
     */
    @GetMapping("/list")
    public AjaxResult list(
            @RequestParam(value = "prjName",   required = false) String prjName,
            @RequestParam(value = "prjCode",   required = false) String prjCode,
            @RequestParam(value = "prjStatus", required = false) String prjStatus,
            @RequestParam(value = "manager",   required = false) String manager,
            @RequestParam(value = "pageNum",   required = false) Integer pageNum,
            @RequestParam(value = "pageSize",  required = false) Integer pageSize
    ) {
        startPage(pageNum, pageSize);
        return getPagedData(
                projectInfoService.findByConditions(prjName, prjCode, prjStatus, manager, pageNum, pageSize),
                pageNum,
                pageSize
        );
    }

    /**
     * 2. 根据 ID 获取项目详情
     * GET /research/ProjectInfo/{id}
     */
    @GetMapping("/{id}")
    public AjaxResult getById(@PathVariable Long id) {
        ProjectInfo project = projectInfoService.getById(id);
        if (project != null) {
            return success(project);
        } else {
            return error("项目(ID=" + id + ")不存在");
        }
    }

    /**
     * 3. 新增项目
     * POST /research/ProjectInfo/add
     */
    @PostMapping("/add")
    public AjaxResult add(@RequestBody ProjectInfo projectInfo) {
        return toAjax(projectInfoService.add(projectInfo));
    }
    // @RequestBody：把请求体的JSON自动转成Java对象
    // 比如前端发 {"prjName":"AI项目","prjCode":"PRJ001",...}
    // Spring自动转成 ProjectInfo 对象
    /**
     * 4. 编辑项目
     * PUT /research/ProjectInfo/edit
     */
    @PutMapping("/edit")
    public AjaxResult edit(@RequestBody ProjectInfo projectInfo) {
        if (projectInfo.getId() == null) {
            return error("项目ID不能为空");
        }
        return toAjax(projectInfoService.edit(projectInfo));
    }

    /**
     * 5. 单条软删除
     * DELETE /research/ProjectInfo/delete/{id}
     */
    @DeleteMapping("/delete/{id}")
    public AjaxResult delete(@PathVariable Long id) {
        return toAjax(projectInfoService.deleteById(id));
    }

    /**
     * 6. 批量软删除
     * DELETE /research/ProjectInfo/batchDelete
     * Body: { "prjIds": [1, 2, 3] }
     */
    @DeleteMapping("/batchDelete")
    public AjaxResult batchDelete(@RequestBody Map<String, List<Long>> body) {
        List<Long> prjIds = body.get("prjIds");
        if (prjIds == null || prjIds.isEmpty()) {
            return error("请选择要删除的项目");
        }
        int count = projectInfoService.batchDelete(prjIds);
        return success("操作完成：成功删除 " + count + " 条记录");
    }
}
