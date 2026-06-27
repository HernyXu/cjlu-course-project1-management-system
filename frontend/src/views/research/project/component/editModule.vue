<template>
  <div class="research-project-dialog">
    <el-dialog v-model="isShowDialog" width="760px">
      <template #title>
        <div
          style="font-size: large"
          v-drag="['.research-project-dialog .el-dialog', '.research-project-dialog .el-dialog__header']"
        >
          {{ title }}
        </div>
      </template>

      <el-form
        ref="ruleFormRef"
        :model="ruleForm"
        :rules="ruleRules"
        label-width="100px"
        size="small"
      >
        <el-form-item label="项目编号" prop="prjCode">
          <el-input v-model="ruleForm.prjCode" placeholder="请输入项目编号" />
        </el-form-item>
        <el-form-item label="项目名称" prop="prjName">
          <el-input v-model="ruleForm.prjName" placeholder="请输入项目名称" />
        </el-form-item>
        <el-form-item label="项目经理" prop="manager">
          <el-input v-model="ruleForm.manager" placeholder="请输入项目经理" />
        </el-form-item>
        <el-form-item label="项目状态" prop="prjStatus">
          <el-radio-group v-model="ruleForm.prjStatus">
            <el-radio
              v-for="dict in statusOptions"
              :key="dict.dictValue"
              :label="dict.dictValue"
            >
              {{ dict.dictLabel }}
            </el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>

      <template #footer>
        <span class="dialog-footer">
          <el-button size="small" @click="onCancel">取消</el-button>
          <el-button type="primary" size="small" @click="onSubmit">保存</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script lang="ts">
import { reactive, toRefs, ref, getCurrentInstance } from "vue";
import { addProjectInfo, updateProjectInfo } from "/@/api/research/projectInfo";
import { ElMessage } from "element-plus";

// 空项目对象（全部使用 camelCase，与前端/后端 JSON 一致）
const emptyProject = () => ({
  id: 0,
  prjName: "",
  prjCode: "",
  prjType: "",
  prjStatus: "0",
  prjDesc: "",
  startDate: "",
  endDate: "",
  manager: "",
  money: 0,
  remark: "",
  updateBy: "admin",
  createBy: "admin",
});

// 日期格式化（截取前10位 YYYY-MM-DD）
const formatDate = (value: string | undefined) => {
  if (!value) return "";
  return value.substring(0, 10);
};

export default {
  name: "ProjectInfoEditModule",
  props: {
    title: {
      type: String,
      default: () => "",
    },
  },
  setup() {
    const { proxy } = getCurrentInstance() as any;
    const ruleFormRef = ref<HTMLElement | null>(null);
    const state = reactive({
      isShowDialog: false,
      ruleForm: emptyProject(),
      statusOptions: [
        { dictLabel: "正常", dictValue: "0" },
        { dictLabel: "停用", dictValue: "1" },
      ],
      ruleRules: {
        prjName: [{ required: true, message: "项目名称不能为空", trigger: "blur" }],
        prjCode: [{ required: true, message: "项目编号不能为空", trigger: "blur" }],
        manager: [{ required: true, message: "项目经理不能为空", trigger: "blur" }],
        prjStatus: [{ required: true, message: "项目状态不能为空", trigger: "change" }],
      },
    });

    // 打开弹窗（兼容后端返回的 id/Id 大小写）
    const openDialog = (row: any) => {
      state.ruleForm = {
        ...emptyProject(),  // 先铺一个空模板 {id:0, prjName:"", ...}
        ...row,             // 再用传入的row覆盖（新增时row是{}，所以还是空的）
        // 兼容不同后端返回的字段名大小写
        id: row?.id || row?.Id || 0,
        prjName: row?.prjName || row?.PrjName || "",
        prjCode: row?.prjCode || row?.PrjCode || "",
        prjType: row?.prjType || row?.PrjType || "",
        prjStatus: row?.prjStatus || row?.PrjStatus || "0",
        prjDesc: row?.prjDesc || row?.PrjDesc || "",
        startDate: formatDate(row?.startDate || row?.StartDate),
        endDate: formatDate(row?.endDate || row?.EndDate),
        manager: row?.manager || row?.Manager || "",
        money: row?.money || row?.Money || 0,
        remark: row?.remark || row?.Remark || "",
      };
      state.isShowDialog = true;   // 弹窗打开！
    };
// ┌─────────── 添加项目 ───────────┐
// │ 项目编号: [          ]          │
// │ 项目名称: [          ]          │
// │ 项目经理: [          ]          │
// │ 项目状态: ○正常 ○停用           │
// │                                 │
// │          [取消]  [保存]         │
// └─────────────────────────────────┘
    const closeDialog = (row?: object) => {
      proxy.mittBus.emit("onEditProjectModule", row);
      state.isShowDialog = false;
    };

    const onCancel = () => {
      closeDialog();
    };

    const onSubmit = () => {
          // ① 前端简单校验：必填项不能空
      if (!state.ruleForm.prjName || !state.ruleForm.prjCode || !state.ruleForm.manager) {
        ElMessage.warning("请先填写项目编号、项目名称和项目经理");
        return;     // 不填完就不让往下走
      }
          // ② 组装要发给后端的数据
      const payload = {
        ...state.ruleForm,   // 表单里填的所有字段
        money: Number(state.ruleForm.money || 0),    // 确保数字类型
        prjType: state.ruleForm.prjType ? String(state.ruleForm.prjType) : "",
        prjStatus: state.ruleForm.prjStatus || "0",   // 默认"正常"
        startDate: state.ruleForm.startDate || null,
        endDate: state.ruleForm.endDate || null,
      };

      // 通过 id 判断是新增还是修改     // 关键！有id = 修改，没id = 新增
      const request = payload.id ? updateProjectInfo : addProjectInfo;


      // ④ 发请求！
      request(payload).then(() => {
        ElMessage.success(payload.id ? "修改成功" : "新增成功");
        closeDialog(payload); // 关闭弹窗，触发mittBus刷新列表
      }).catch((error: any) => {
        ElMessage.error(error?.response?.data?.msg || "保存失败，请检查后端服务");
      });
    };

    return {
      ruleFormRef,
      openDialog,
      closeDialog,
      onCancel,
      onSubmit,
      ...toRefs(state),
    };
  },
};
</script>
