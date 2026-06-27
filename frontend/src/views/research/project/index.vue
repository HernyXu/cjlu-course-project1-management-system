<template>
  <div class="app-container">
    <el-card shadow="always">
      <el-form
          :model="queryParams"
          ref="queryForm"
          :inline="true"
          label-width="68px"
      >
        <el-form-item label="项目编号" prop="prjCode">
          <el-input
              placeholder="请输入项目编号模糊查询"
              clearable
              size="small"
              @keyup.enter="handleQuery"
              style="width: 240px"
              v-model="queryParams.prjCode"
          />
        </el-form-item>
        <el-form-item label="项目经理" prop="manager">
          <el-input
              placeholder="请输入项目经理模糊查询"
              clearable
              size="small"
              @keyup.enter="handleQuery"
              style="width: 240px"
              v-model="queryParams.manager"
          />
        </el-form-item>
        <el-form-item label="项目状态" prop="prjStatus">
          <el-select
              v-model="queryParams.prjStatus"
              placeholder="请选择状态"
              clearable
              size="small"
              style="width: 240px"
          >
            <el-option
                v-for="dict in statusOptions"
                :key="dict.dictValue"
                :label="dict.dictLabel"
                :value="dict.dictValue"
            />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button
              type="primary"
              icon="el-icon-search"
              size="mini"
              @click="handleQuery"
          >搜索</el-button
          >
          <el-button icon="el-icon-refresh" size="mini" @click="resetQuery"
          >重置</el-button
          >
        </el-form-item>
      </el-form>

      <el-row :gutter="10" class="mb8">
        <el-col :span="1.5">
          <el-button
              type="primary"
              plain
              icon="el-icon-plus"
              size="mini"
              
              @click="onOpenAddModule"
          >新增</el-button
          >
        </el-col>
        <el-col :span="1.5">
          <el-button
              type="danger"
              plain
              icon="el-icon-delete"
              size="mini"
              
              :disabled="multiple"
              @click="onTabelRowDel"
          >删除</el-button
          >
        </el-col>
        <el-col :span="1.5">
          <el-button
              type="warning"
              plain
              icon="el-icon-download"
              size="mini"
              
              @click="handleExport"
          >导出</el-button
          >
        </el-col>
      </el-row>

      <el-table
          v-loading="loading"
          :data="tableData"
          @selection-change="handleSelectionChange"
      >
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="项目名称" align="center" prop="prjName" />
        <el-table-column label="项目编号" align="center" prop="prjCode" />
        <el-table-column label="项目经理" align="center" prop="manager" />

        <el-table-column
            label="项目状态"
            align="center"
            prop="prjStatus"
        >
          <template #default="scope">
            <el-tag
                :type="scope.row.prjStatus === '1' ? 'danger' : 'success'"
                disable-transitions
            >{{ statusFormat(scope.row)}}</el-tag>
          </template>
        </el-table-column>
        <el-table-column
            label="操作"
            align="center"
            class-name="small-padding fixed-width"
        >
          <template #default="scope">
            <el-button
                size="mini"
                type="text"
                icon="el-icon-edit"
                
                @click="onOpenEditModule(scope.row)"
            >修改</el-button
            >
            <el-button
                size="mini"
                type="text"
                icon="el-icon-delete"
                
                @click="onTabelRowDel(scope.row)"
            >删除</el-button
            >
          </template>
        </el-table-column>
      </el-table>

      <div v-show="total > 0">
        <el-divider></el-divider>
        <el-pagination
            background
            :total="total"
            :current-page="queryParams.pageNum"
            :page-size="queryParams.pageSize"
            layout="total, sizes, prev, pager, next, jumper"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
        />
      </div>
    </el-card>
    <EditModule ref="editModuleRef" :title="title" />
  </div>
</template>

<script lang="ts">
import {
  ref,
  toRefs,
  reactive,
  onMounted,
  getCurrentInstance,
  onUnmounted,
} from "vue";
import { ElMessageBox, ElMessage } from "element-plus";
// 🛠️ 修改：导入新的项目接口函数
import { listProjectInfo, deleteProjectInfo, batchDeleteProjectInfo } from "/@/api/research/projectInfo";
import EditModule from "./component/editModule.vue";

export default {
  name: "ProjectInfoIndex",
  components: { EditModule },
  setup() {
    const { proxy } = getCurrentInstance() as any;
    const editModuleRef = ref();
    const state = reactive({
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      selectedRows: [],
      title: "",
      tableData: [],
      total: 0,
      statusOptions: [
        { dictLabel: "正常", dictValue: "0" },
        { dictLabel: "停用", dictValue: "1" },
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        prjCode: '',
        prjName: '',
        manager: '',
        prjStatus: ''
      },
    });

    /** 查询项目列表 */
    const handleQuery = () => {
      state.loading = true;
      // 🛠️ 修改：调用新的查询函数
      listProjectInfo(state.queryParams).then((response) => {
        state.tableData = response.data.data;  // 列表数据
        console.log(state.tableData); 
        state.total = response.data.total;    // 总条数
        state.loading = false;
      });
    };

    /** 重置按钮操作 */
    const resetQuery = () => {
      state.queryParams.prjCode ='';
      state.queryParams.prjName = '';
      state.queryParams.manager = '';
      state.queryParams.prjStatus = '';
      handleQuery();
    };

    const handleCurrentChange = (val:number) => {
      state.queryParams.pageNum = val;
      handleQuery();
    }
    const handleSizeChange = (val:number) => {
      state.queryParams.pageSize = val;
      handleQuery();
    }

    const statusFormat = (row: any) => {
      return proxy.selectDictLabel(state.statusOptions, row.prjStatus);
    };

    // 打开新增项目弹窗
    const onOpenAddModule = (row: any) => {
      state.title = "添加项目"; // 弹窗标题改成"添加项目"
      editModuleRef.value.openDialog({}); // 调子组件的openDialog，传空对象{}
    };

    // 打开编辑项目弹窗
    const onOpenEditModule = (row: object) => {
      state.title = "修改项目";
      editModuleRef.value.openDialog(row);
    };

    /** 删除按钮操作 */
    const onTabelRowDel = (row: any) => {
      // 兼容后端返回 id/Id 大小写
      var Ids = (row?.id || row?.Id) || state.ids;
          //  单条删除时：row有值 → Ids = row.id，比如 5
    //  批量删除时：row没值 → Ids = state.ids，比如 [3, 5, 8]
        // ② 统一变成数组，后面好处理
      if(!Array.isArray(Ids)) Ids = [Ids];
    //  单条：5 → [5]
    //  批量：[3, 5, 8] 本来就是数组，不用变
        // ③ 弹确认框："你确定要删吗？"
      ElMessageBox.confirm('是否确认删除项目编号为"' + Ids + '"的数据项?', "警告", {
        confirmButtonText: "确定",
        cancelButtonText: "取消",
        type: "warning",
      }).then(function () {
        if (Ids.length === 1) {
          return deleteProjectInfo(Ids[0]).then(() => {
            handleQuery();
            ElMessage.success("删除成功");
          });   // 单条删除
        } else {
          return batchDeleteProjectInfo(Ids).then(() => {
            handleQuery();
            ElMessage.success("删除成功");
          });   // 批量删除
        }
      }).catch(() => {});
    };

    // 多选框选中数据
    const handleSelectionChange = (selection: any) => {
      // 兼容后端返回 id/Id 大小写
      state.ids = selection.map((item: any) => item.id || item.Id);
      state.selectedRows = selection;
      state.single = selection.length != 1;
      state.multiple = !selection.length;
    };

    const handleExport = () => {
      const exportData = state.selectedRows && state.selectedRows.length > 0 ? state.selectedRows : [];
      if (exportData.length === 0) {
        ElMessage.warning("请先勾选要导出的数据");
        return;
      }
      const header = ["项目名称", "项目编号", "项目经理", "项目状态"];
      const filterVal = ["prjName", "prjCode", "manager", "prjStatus"];
      let csvContent = "\uFEFF" + header.join(",") + "\n";
      exportData.forEach((row: any) => {
        const vals = filterVal.map((key: any) => {
          let val = key === "prjStatus" ? proxy.selectDictLabel(state.statusOptions, row[key]) : row[key];
          return '"' + (val != null ? String(val).replace(/"/g, '""') : '') + '"';
        });
        csvContent += vals.join(",") + "\n";
      });
      const blob = new Blob([csvContent], { type: "text/csv;charset=utf-8;" });
      const link = document.createElement("a");
      link.href = URL.createObjectURL(blob);
      link.download = "科研项目数据.csv";
      link.click();
      URL.revokeObjectURL(link.href);
    };

    // 页面加载时
    onMounted(() => {
      handleQuery();
      // 🛠️ 修改：监听项目编辑成功的总线事件
      proxy.mittBus.on("onEditProjectModule", (res: any) => {
        handleQuery();
      });

    });

    // 页面卸载时
    onUnmounted(() => {
      proxy.mittBus.off("onEditProjectModule");
    });

    return {
      editModuleRef,
      handleSelectionChange,
      handleQuery,
      handleCurrentChange,
      handleSizeChange,
      resetQuery,
      statusFormat,
      onOpenAddModule,
      onOpenEditModule,
      onTabelRowDel,
      handleExport,
      ...toRefs(state),
    };
  },
};
</script>