import request from '/@/utils/request';

// 查询项目列表
export function listProjectInfo(query:any) {
    return request({
        url: '/research/ProjectInfo/list',
        method: 'get',
        params: query
    })
}

// 新增项目
export function addProjectInfo(data:any) {
    return request({
        url: '/research/ProjectInfo/add',    // 后端接口地址
        method: 'post',                      // POST = 新增
        data: data                           // 请求体里放表单数据
    })
}

    // POST http://localhost:7789/api1/research/ProjectInfo/add
    // Headers: { AUTH-TOKEN: "xxxx" }
    // Body: { id: 0, prjName: "AI项目", prjCode: "PRJ001", manager: "张三", prjStatus: "0" }
    
// 修改项目
export function updateProjectInfo(data:any) {
    return request({
        url: '/research/ProjectInfo/edit',
        method: 'put',
        data: data
    })
}

// 单条删除
export function deleteProjectInfo(id:any) {
    return request({
        url: '/research/ProjectInfo/delete/' + id,
        method: 'delete'
    })
}

// 根据ID获取项目详情
export function getProjectInfo(id:any) {
    return request({
        url: '/research/ProjectInfo/getById/' + id,
        method: 'get'
    })
}

// 批量删除
export function batchDeleteProjectInfo(prjIds:any) {
    return request({
        url: '/research/ProjectInfo/batchDelete',
        method: 'delete',
        data: { prjIds: prjIds }
    })
}
