<script setup lang="ts">
import {ref} from "vue";

const queryForm = ref({
  name: '',
  typeId: '',
  stadiumId: ''
})

const tableData =ref( [
  {
    date: '2016-05-03',
    name: 'Tom',
    address: 'No. 189, Grove St, Los Angeles',
  },
  {
    date: '2016-05-02',
    name: 'Tom',
    address: 'No. 189, Grove St, Los Angeles',
  },
  {
    date: '2016-05-04',
    name: 'Tom',
    address: 'No. 189, Grove St, Los Angeles',
  },
  {
    date: '2016-05-01',
    name: 'Tom',
    address: 'No. 189, Grove St, Los Angeles',
  },
])
</script>

<template>
  <div class="animal">
    <el-card style="height: 100px">
      <div class="header-query">
        <el-input style="width: 300px;" size="large" placeholder="请输入动物名称"></el-input>
        <el-select
            v-model="queryForm.typeId"
            placeholder="请选择动物种类"
            size="large"
            style="width: 240px;margin: 0 20px"
        >
          <el-option
              v-for="item in options"
              :key="item.value"
              :label="item.label"
              :value="item.value"
          />
        </el-select>
        <el-select
            v-model="queryForm.stadiumId"
            placeholder="请选择动物场馆"
            size="large"
            style="width: 240px"
        >
          <el-option
              v-for="item in options"
              :key="item.value"
              :label="item.label"
              :value="item.value"
          />
        </el-select>
        <el-button style="margin-left: 20px" size="large" type="primary"> 搜 索</el-button>
      </div>
    </el-card>
    <el-card style="flex: 1;margin-top: 20px">
      <div>
        <el-button style="margin: 10px 0" size="large" type="primary"><el-icon><Plus /></el-icon> 新增动物</el-button>
        <el-table
            :data="tableData"
            style="width: 100%"
            border
        >
          <el-table-column prop="date" label="Date" width="180"/>
          <el-table-column prop="name" label="Name" width="180"/>
          <el-table-column prop="address" label="Address"/>
          <el-table-column label="Operations">
            <template #default="scope">
              <el-button size="small" @click="handleEdit(scope.$index, scope.row)">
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
      </div>
    </el-card>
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