<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch">
      <el-form-item label="活动标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入活动标题"
          clearable
          style="width: 220px"
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="分类" prop="categoryId">
        <el-select v-model="queryParams.categoryId" placeholder="请选择分类" clearable style="width: 200px">
          <el-option v-for="item in categoryOptions" :key="item.categoryId" :label="item.categoryName" :value="item.categoryId" />
        </el-select>
      </el-form-item>
      <el-form-item label="规则" prop="ruleId">
        <el-select v-model="queryParams.ruleId" placeholder="请选择规则" clearable style="width: 200px">
          <el-option v-for="item in ruleOptions" :key="item.ruleId" :label="item.ruleName" :value="item.ruleId" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 160px">
          <el-option v-for="dict in study_activity_status" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="推荐" prop="recommend">
        <el-select v-model="queryParams.recommend" placeholder="是否推荐" clearable style="width: 160px">
          <el-option v-for="dict in sys_yes_no" :key="dict.value" :label="dict.label" :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="Plus" @click="handleAdd" v-hasPermi="['study:activity:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="Edit" :disabled="single" @click="handleUpdate" v-hasPermi="['study:activity:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="Delete" :disabled="multiple" @click="handleDelete" v-hasPermi="['study:activity:remove']">删除</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="activityList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="ID" align="center" prop="activityId" width="80" />
      <el-table-column label="标题" align="center" prop="title" :show-overflow-tooltip="true" />
      <el-table-column label="分类" align="center" prop="categoryName" width="120" />
      <el-table-column label="规则" align="center" prop="ruleName" width="120" />
      <el-table-column label="开始时间" align="center" prop="startTime" width="160">
        <template #default="scope">
          <span>{{ parseTime(scope.row.startTime, '{y}-{m}-{d} {h}:{i}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="报名/上限" align="center" width="120">
        <template #default="scope">
          <span>{{ scope.row.signupCount || 0 }} / {{ scope.row.capacity && scope.row.capacity > 0 ? scope.row.capacity : '不限' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="结束时间" align="center" prop="endTime" width="160">
        <template #default="scope">
          <span>{{ parseTime(scope.row.endTime, '{y}-{m}-{d} {h}:{i}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="积分" align="center" prop="creditPoints" width="80" />
      <el-table-column label="状态" align="center" prop="status" width="100">
        <template #default="scope">
          <dict-tag :options="study_activity_status" :value="scope.row.status" />
        </template>
      </el-table-column>
      <el-table-column label="推荐" align="center" prop="recommend" width="80">
        <template #default="scope">
          <el-switch
            v-model="scope.row.recommend"
            active-value="Y"
            inactive-value="N"
            @change="handleRecommend(scope.row)"
            v-hasPermi="['study:activity:recommend']"
          />
        </template>
      </el-table-column>
      <el-table-column label="签到码" align="center" prop="signCode" width="120" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="220">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['study:activity:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['study:activity:remove']">删除</el-button>
          <el-button link type="primary" icon="Check" @click="handleAudit(scope.row)" v-hasPermi="['study:activity:audit']">审核</el-button>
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

    <el-dialog :title="title" v-model="open" width="860px" append-to-body>
      <el-form ref="activityRef" :model="form" :rules="rules" label-width="100px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="分类" prop="categoryId">
              <el-select v-model="form.categoryId" placeholder="请选择分类" style="width: 100%">
                <el-option v-for="item in categoryOptions" :key="item.categoryId" :label="item.categoryName" :value="item.categoryId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="标题" prop="title">
              <el-input v-model="form.title" placeholder="请输入标题" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="积分规则" prop="ruleId">
              <el-select v-model="form.ruleId" placeholder="请选择规则" clearable style="width: 100%">
                <el-option v-for="item in ruleOptions" :key="item.ruleId" :label="item.ruleName" :value="item.ruleId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="基础积分" prop="creditPoints">
              <el-input-number v-model="form.creditPoints" :min="0" :step="0.5" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="活动地点" prop="location">
              <el-input v-model="form.location" placeholder="请输入地点" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="纬度" prop="latitude">
              <el-input-number v-model="form.latitude" :step="0.000001" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="经度" prop="longitude">
              <el-input-number v-model="form.longitude" :step="0.000001" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="签到范围(米)" prop="radius">
              <el-input-number v-model="form.radius" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="报名上限" prop="capacity">
              <el-input-number v-model="form.capacity" :min="0" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="签到码" prop="signCode">
              <el-input v-model="form.signCode" placeholder="为空自动生成" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="活动开始" prop="startTime">
              <el-date-picker v-model="form.startTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="活动结束" prop="endTime">
              <el-date-picker v-model="form.endTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="签到开始" prop="signStartTime">
              <el-date-picker v-model="form.signStartTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="签到结束" prop="signEndTime">
              <el-date-picker v-model="form.signEndTime" type="datetime" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="活动内容" prop="content">
          <el-input v-model="form.content" type="textarea" placeholder="请输入活动内容" />
        </el-form-item>
        <el-form-item label="推荐" prop="recommend">
          <el-radio-group v-model="form.recommend">
            <el-radio v-for="dict in sys_yes_no" :key="dict.value" :label="dict.value">{{ dict.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio v-for="dict in study_activity_status" :key="dict.value" :label="dict.value">{{ dict.label }}</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入备注" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>

    <el-dialog :title="auditTitle" v-model="auditOpen" width="520px" append-to-body>
      <el-form ref="auditRef" :model="auditForm" label-width="90px">
        <el-form-item label="审核状态" prop="status">
          <el-radio-group v-model="auditForm.status">
            <el-radio label="1">通过</el-radio>
            <el-radio label="2">驳回</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="审核备注" prop="auditRemark">
          <el-input v-model="auditForm.auditRemark" type="textarea" placeholder="请输入审核备注" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitAudit">确 定</el-button>
          <el-button @click="cancelAudit">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="StudyActivity">
import { listActivity, getActivity, addActivity, updateActivity, delActivity, auditActivity, recommendActivity } from "@/api/study/activity"
import { listCategory } from "@/api/study/category"
import { listRule } from "@/api/study/rule"

const { proxy } = getCurrentInstance()
const { study_activity_status, sys_yes_no } = proxy.useDict("study_activity_status", "sys_yes_no")

const activityList = ref([])
const categoryOptions = ref([])
const ruleOptions = ref([])
const open = ref(false)
const auditOpen = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")
const auditTitle = ref("活动审核")

const data = reactive({
  form: {},
  auditForm: {
    activityId: undefined,
    status: "1",
    auditRemark: undefined
  },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    title: undefined,
    categoryId: undefined,
    ruleId: undefined,
    status: undefined,
    recommend: undefined
  },
  rules: {
    title: [{ required: true, message: "标题不能为空", trigger: "blur" }],
    categoryId: [{ required: true, message: "分类不能为空", trigger: "change" }],
    status: [{ required: true, message: "审核状态不能为空", trigger: "change" }]
  }
})

const { queryParams, form, rules, auditForm } = toRefs(data)

function getCategoryOptions() {
  listCategory({ pageNum: 1, pageSize: 1000, status: "0" }).then(response => {
    categoryOptions.value = response.rows || []
  })
}

function getRuleOptions() {
  listRule({ pageNum: 1, pageSize: 1000, status: "0" }).then(response => {
    ruleOptions.value = response.rows || []
  })
}

function getList() {
  loading.value = true
  listActivity(queryParams.value).then(response => {
    activityList.value = response.rows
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
    activityId: undefined,
    categoryId: undefined,
    ruleId: undefined,
    title: undefined,
    content: undefined,
    location: undefined,
    latitude: undefined,
    longitude: undefined,
    radius: 200,
    capacity: 0,
    startTime: undefined,
    endTime: undefined,
    signStartTime: undefined,
    signEndTime: undefined,
    creditPoints: 0,
    signCode: undefined,
    status: "0",
    recommend: "N",
    remark: undefined
  }
  proxy.resetForm("activityRef")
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
  ids.value = selection.map(item => item.activityId)
  single.value = selection.length != 1
  multiple.value = !selection.length
}

function handleAdd() {
  reset()
  open.value = true
  title.value = "新增活动"
}

function handleUpdate(row) {
  reset()
  const activityId = row.activityId || ids.value
  getActivity(activityId).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改活动"
  })
}

function submitForm() {
  proxy.$refs["activityRef"].validate(valid => {
    if (valid) {
      if (form.value.activityId != undefined) {
        updateActivity(form.value).then(() => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addActivity(form.value).then(() => {
          proxy.$modal.msgSuccess("新增成功")
          open.value = false
          getList()
        })
      }
    }
  })
}

function handleDelete(row) {
  const activityIds = row.activityId || ids.value
  proxy.$modal.confirm('是否确认删除活动编号为"' + activityIds + '"的数据项？').then(function() {
    return delActivity(activityIds)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

function handleAudit(row) {
  auditForm.value = {
    activityId: row.activityId,
    status: "1",
    auditRemark: undefined
  }
  auditOpen.value = true
}

function submitAudit() {
  proxy.$refs["auditRef"].validate(valid => {
    if (valid) {
      auditActivity(auditForm.value).then(() => {
        proxy.$modal.msgSuccess("审核成功")
        auditOpen.value = false
        setTimeout(() => {
          getList()
        }, 300)
      })
    }
  })
}

function cancelAudit() {
  auditOpen.value = false
}

function handleRecommend(row) {
  recommendActivity(row.activityId, row.recommend).then(() => {
    proxy.$modal.msgSuccess("推荐状态已更新")
  })
}

getCategoryOptions()
getRuleOptions()
getList()
</script>
