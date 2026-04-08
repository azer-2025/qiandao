<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
      <el-form-item label="活动ID" prop="activityId">
        <el-input v-model="queryParams.activityId" placeholder="请输入活动ID" clearable style="width: 160px" />
      </el-form-item>
      <el-form-item label="用户ID" prop="userId">
        <el-input v-model="queryParams.userId" placeholder="请输入用户ID" clearable style="width: 160px" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 160px">
          <el-option v-for="dict in study_signin_status" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="signinList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="signinId" width="80" />
      <el-table-column label="活动" align="center" prop="activityTitle" :show-overflow-tooltip="true" />
      <el-table-column label="用户账号" align="center" prop="userName" width="120" />
      <el-table-column label="签到时间" align="center" prop="signinTime" width="160">
        <template #default="scope">
          <span>{{ parseTime(scope.row.signinTime, '{y}-{m}-{d} {h}:{i}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" width="100">
        <template #default="scope">
          <dict-tag :options="study_signin_status" :value="scope.row.status" />
        </template>
      </el-table-column>
      <el-table-column label="积分" align="center" prop="pointValue" width="80" />
      <el-table-column label="已调整" align="center" prop="adjustFlag" width="90">
        <template #default="scope">
          <dict-tag :options="sys_yes_no" :value="scope.row.adjustFlag" />
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleAdjust(scope.row)" v-hasPermi="['study:signin:adjust']">调整</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total > 0"
      :total="total"
      v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />

    <el-dialog :title="title" v-model="open" width="520px" append-to-body>
      <el-form ref="signinRef" :model="form" label-width="90px">
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio v-for="dict in study_signin_status" :key="dict.value" :label="dict.value">{{ dict.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="积分" prop="pointValue">
          <el-input-number v-model="form.pointValue" :min="0" :step="0.5" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitAdjust">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="StudySignin">
import { listSignin, getSignin, adjustSignin } from "@/api/study/signin"

const { proxy } = getCurrentInstance()
const { study_signin_status, sys_yes_no } = proxy.useDict("study_signin_status", "sys_yes_no")

const signinList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("积分调整")

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    activityId: undefined,
    userId: undefined,
    status: undefined
  }
})

const { queryParams, form } = toRefs(data)

function getList() {
  loading.value = true
  listSignin(queryParams.value).then(response => {
    signinList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}

function cancel() {
  open.value = false
  reset()
}

function reset() {
  form.value = {
    signinId: undefined,
    status: undefined,
    pointValue: undefined,
    remark: undefined
  }
  proxy.resetForm("signinRef")
}

function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

function resetQuery() {
  proxy.resetForm("queryRef")
  handleQuery()
}

function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.signinId)
  single.value = selection.length != 1
  multiple.value = !selection.length
}

function handleAdjust(row) {
  reset()
  const signinId = row.signinId || ids.value
  getSignin(signinId).then(response => {
    form.value = response.data
    open.value = true
  })
}

function submitAdjust() {
  adjustSignin(form.value).then(() => {
    proxy.$modal.msgSuccess("调整成功")
    open.value = false
    getList()
  })
}

getList()
</script>
