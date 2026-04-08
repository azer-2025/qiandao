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
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 160px">
          <el-option v-for="dict in study_activity_status" :key="dict.value" :label="dict.label" :value="dict.value" />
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

    <el-table v-loading="loading" :data="activityList">
      <el-table-column label="ID" align="center" prop="activityId" width="80" />
      <el-table-column label="标题" align="center" prop="title" :show-overflow-tooltip="true" />
      <el-table-column label="分类" align="center" prop="categoryName" width="120" />
      <el-table-column label="开始时间" align="center" prop="startTime" width="160">
        <template #default="scope">
          <span>{{ parseTime(scope.row.startTime, '{y}-{m}-{d} {h}:{i}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="状态" align="center" prop="status" width="100">
        <template #default="scope">
          <dict-tag :options="study_activity_status" :value="scope.row.status" />
        </template>
      </el-table-column>
      <el-table-column label="置顶" align="center" prop="recommendTop" width="80">
        <template #default="scope">
          <el-switch
            v-model="scope.row.recommendTop"
            active-value="Y"
            inactive-value="N"
          />
        </template>
      </el-table-column>
      <el-table-column label="排序" align="center" prop="recommendSort" width="120">
        <template #default="scope">
          <el-input-number v-model="scope.row.recommendSort" :min="0" :step="1" controls-position="right" style="width: 100px" />
        </template>
      </el-table-column>
      <el-table-column label="推荐" align="center" prop="recommend" width="100">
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
      <el-table-column label="操作" align="center" width="120">
        <template #default="scope">
          <el-button link type="primary" icon="Check" @click="handleSave(scope.row)" v-hasPermi="['study:activity:edit']">保存</el-button>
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
  </div>
</template>

<script setup name="StudyRecommend">
import { listActivity, recommendActivity, updateActivity } from "@/api/study/activity"
import { listCategory } from "@/api/study/category"

const { proxy } = getCurrentInstance()
const { study_activity_status } = proxy.useDict("study_activity_status")

const activityList = ref([])
const categoryOptions = ref([])
const loading = ref(true)
const showSearch = ref(true)
const total = ref(0)

const data = reactive({
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    title: undefined,
    categoryId: undefined,
    status: undefined
  }
})

const { queryParams } = toRefs(data)

function getCategoryOptions() {
  listCategory({ pageNum: 1, pageSize: 1000, status: "0" }).then(response => {
    categoryOptions.value = response.rows || []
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

function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

function resetQuery() {
  proxy.resetForm("queryRef")
  handleQuery()
}

function handleRecommend(row) {
  recommendActivity(row.activityId, row.recommend).then(() => {
    proxy.$modal.msgSuccess("推荐状态已更新")
  })
}

function handleSave(row) {
  updateActivity({
    activityId: row.activityId,
    recommendTop: row.recommendTop,
    recommendSort: row.recommendSort
  }).then(() => {
    proxy.$modal.msgSuccess("推荐配置已保存")
    getList()
  })
}

getCategoryOptions()
getList()
</script>
