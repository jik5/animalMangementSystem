<script setup lang="ts">
import {onMounted, ref} from "vue";
import {getAllRules, getAllAnimal, addStandard, updateStandard, deleteStandard} from "@/api/animal";
import {ElMessage, ElMessageBox} from "element-plus";

const queryForm = ref({
  id: '',
  pageNum: 1,
  pageSize: 6
})
const total = ref(0)
const tableData = ref([])

const getAllRuleList = () => {
  getAllRules(queryForm.value.id).then(res => {
    if (res.data.code === 200) {
      tableData.value = res.data.data.rows || []
      total.value = res.data.data.total || 0
    } else {
      ElMessage.error(res.data.msg || '获取数据失败')
    }
  }).catch(error => {
    console.error('获取饲养规范列表失败:', error)
    ElMessage.error('获取数据失败')
  })
}

const handleSizeChange = (val: number) => {
  queryForm.value.pageSize = val
  queryForm.value.pageNum = 1 // 重置到第一页
  getAllRuleList()
}

const handleCurrentChange = (val: number) => {
  queryForm.value.pageNum = val
  getAllRuleList()
}

onMounted(() => {
  getAllRuleList()
  getAllAnimalList()
})

// 获取所有动物列表
const getAllAnimalList = () => {
  getAllAnimal({}).then(res => {
    if (res.data.code === 200) {
      list.value = res.data.data.rows || res.data.data || []
      options.value = list.value
    }
  }).catch(error => {
    console.error('获取动物列表失败:', error)
  })
}

const loading = ref(false)
const list = ref([])
const options = ref([])

const remoteMethod = (query: string) => {
  if (query) {
    loading.value = true
    setTimeout(() => {
      loading.value = false
      options.value = list.value.filter((item) => {
        return item.name && item.name.toLowerCase().includes(query.toLowerCase())
      })
    }, 200)
  } else {
    options.value = list.value
  }
}

/* 添加或删除 */
const dialogVisible = ref(false)
const title = ref('')
const ruleForm = ref({
  id: '',
  food: '',
  activeSpace: '',
  care: '',
  aid: '',
  animalName: ''
})

const showDialog = (item: any) => {
  // 重置表单
  ruleForm.value = {
    id: '',
    food: '',
    activeSpace: '',
    care: '',
    aid: '',
    animalName: ''
  }

  dialogVisible.value = true
  if (item.id) {
    title.value = '修改饲养规范信息'
    ruleForm.value = {
      id: item.id,
      food: item.food || '',
      activeSpace: item.activeSpace || '',
      care: item.care || '',
      aid: item.aid || '',
      animalName: item.animalName || ''
    }
  } else {
    title.value = "添加饲养规范信息"
  }
}

// 新增/更新饲养规范
const saveRule = () => {
  // 表单验证
  if (!ruleForm.value.aid) {
    ElMessage.error('请选择动物')
    return
  }
  if (!ruleForm.value.food) {
    ElMessage.error('请输入喂养食物')
    return
  }
  if (!ruleForm.value.activeSpace) {
    ElMessage.error('请输入活动区域')
    return
  }
  if (!ruleForm.value.care) {
    ElMessage.error('请输入注意事项')
    return
  }

  const submitData = {
    id: ruleForm.value.id,
    food: ruleForm.value.food,
    activeSpace: ruleForm.value.activeSpace,
    care: ruleForm.value.care,
    aid: ruleForm.value.aid
  }

  if (ruleForm.value.id) {
    // 更新饲养规范
    updateStandard(submitData).then(res => {
      if (res.data.code === 200) {
        dialogVisible.value = false
        ElMessage.success('修改成功')
        getAllRuleList()
      } else {
        ElMessage.error(res.data.msg || '修改失败')
      }
    }).catch(error => {
      console.error('修改失败:', error)
      ElMessage.error('修改失败')
    })
  } else {
    // 新增饲养规范
    addStandard(submitData).then(res => {
      if (res.data.code === 200) {
        dialogVisible.value = false
        ElMessage.success('添加成功')
        getAllRuleList()
      } else {
        ElMessage.error(res.data.msg || '添加失败')
      }
    }).catch(error => {
      console.error('添加失败:', error)
      ElMessage.error('添加失败')
    })
  }
}

// 删除饲养规范
const handleDelete = (index: number, row: any) => {
  ElMessageBox.confirm(
      `确定要删除"${row.animalName}"的饲养规范吗？此操作不可恢复。`,
      '警告',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }
  ).then(() => {
    deleteStandard(row.id).then(res => {
      if (res.data.code === 200) {
        ElMessage.success('删除成功')
        getAllRuleList()
      } else {
        ElMessage.error(res.data.msg || '删除失败')
      }
    }).catch(() => {
      ElMessage.error('删除失败')
    })
  }).catch(() => {
    ElMessage.info('已取消删除')
  })
}
</script>

<template>
  <div class="animal">
    <el-card style="height: 100px">
      <div class="header-query">
        <el-select
            v-model="queryForm.id"
            filterable
            remote
            reserve-keyword
            placeholder="请选择动物"
            :remote-method="remoteMethod"
            :loading="loading"
            style="width: 240px"
            clearable
            @change="getAllRuleList"
        >
          <el-option
              v-for="item in options"
              :key="item.id"
              :label="item.name"
              :value="item.id"
          />
        </el-select>
        <el-button @click="getAllRuleList" style="margin-left: 20px" size="large" type="primary"> 搜 索</el-button>
      </div>
    </el-card>
    <el-card style="flex: 1;margin-top: 20px">
      <div>
        <el-button @click="showDialog({})" style="margin: 10px 0" size="large" type="primary">
          <el-icon><Plus /></el-icon> 新增饲养规范
        </el-button>
        <el-table
            :data="tableData"
            style="width: 100%"
            border
        >
          <el-table-column prop="animalName" label="动物名称" width="180"/>
          <el-table-column prop="food" label="所吃食物" width="180"/>
          <el-table-column prop="activeSpace" label="活动区域"/>
          <el-table-column prop="care" label="注意事项"/>
          <el-table-column label="操作" width="180">
            <template #default="scope">
              <el-button size="small" @click="showDialog(scope.row)">
                编辑
              </el-button>
              <el-button
                  size="small"
                  type="danger"
                  @click="handleDelete(scope.$index, scope.row)"
              >
                删除
              </el-button>
            </template>
          </el-table-column>
        </el-table>
        <el-pagination
            style="margin-top: 50px"
            v-model:current-page="queryForm.pageNum"
            v-model:page-size="queryForm.pageSize"
            :page-sizes="[6, 8, 10, 12]"
            layout="total, sizes, prev, pager, next, jumper"
            :total="total"
            @size-change="handleSizeChange"
            @current-change="handleCurrentChange"
        />
      </div>
    </el-card>
    <el-dialog v-model="dialogVisible" :title="title" width="600" >
      <el-form :model="ruleForm" label-width="100px">
        <el-form-item label="动物名称" required>
          <el-select v-model="ruleForm.aid" placeholder="请选择动物" style="width: 100%">
            <el-option
                v-for="item in list"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="喂养食物" required>
          <el-input v-model="ruleForm.food" placeholder="请输入喂养食物"></el-input>
        </el-form-item>
        <el-form-item label="活动区域" required>
          <el-input v-model="ruleForm.activeSpace" placeholder="请输入活动区域"></el-input>
        </el-form-item>
        <el-form-item label="注意事项" required>
          <el-input
              v-model="ruleForm.care"
              type="textarea"
              :rows="3"
              placeholder="请输入注意事项"
          ></el-input>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="saveRule">
            确定
          </el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<style scoped>
.animal {
  display: flex;
  flex-direction: column;
  height: 100%;
  box-sizing: content-box;
}

.header-query {
  display: flex;
  align-items: center;
  justify-content: flex-start;
}

:deep(.el-table .warning-row) {
  --el-table-tr-bg-color: var(--el-color-warning-light-9);
}

:deep(.el-table .success-row) {
  --el-table-tr-bg-color: var(--el-color-success-light-9);
}
</style>