<script setup lang="ts">
import {onMounted, ref} from "vue";
import {getAllAnimal, getAllStadium, getAllAnimalType, addAnimal, updateAnimal, deleteAnimal} from "@/api/animal";
import type {UploadFile} from "element-plus";
import {ElMessage, ElMessageBox} from "element-plus";
import {storeToRefs} from "pinia";
import {useAnimalStore} from "@/stores/counter";

// 引入store获取basePath - 与People.vue保持一致
const store = useAnimalStore()
const {basePath} = storeToRefs(store)

const queryForm = ref({
  name: '',
  typeId: '',
  stadiumId: '',
  pageNum:1,
  pageSize:6
})
const total = ref(0)
const tableData = ref([])

const getAnimalList = ()=>{
  getAllAnimal(queryForm.value).then(res=>{
    tableData.value = res.data.data.rows
    total.value = res.data.data.total
  })
}

const handleSizeChange = (val: number) => {
  queryForm.value.pageSize = val
  getAnimalList()
}

const handleCurrentChange = (val: number) => {
  queryForm.value.pageNum = val
  getAnimalList()
}

const animalTypeList = ref([])
const stadiumList = ref([])

onMounted(()=>{
  getAnimalList()
  getAllStadium().then(res=>{
    stadiumList.value = res.data.data
  })
  getAllAnimalType().then(res=>{
    animalTypeList.value = res.data.data
  })
})

/* 新增动物功能 */
const dialogVisible = ref(false)
const title = ref('')
const animalForm = ref({
  id: '',
  name: '',
  typeId: '',
  stadiumId: '',
  gender: 0,
  habitat: '',
  age: '',
  health: 0,
  pic: '',
  introduce: ''
})

// 显示新增/编辑对话框
const showDialog = (item: any) => {
  // 先重置表单
  animalForm.value = {
    id: '',
    name: '',
    typeId: '',
    stadiumId: '',
    gender: 0,
    habitat: '',
    age: '',
    health: 0,
    pic: '',
    introduce: ''
  }

  dialogVisible.value = true
  if (item.id) {
    title.value = '编辑动物信息'
    animalForm.value = {
      ...item,
      typeId: item.typeId || '',
      stadiumId: item.stadiumId || '',
      gender: item.gender || 0,
      health: item.health || 0,
      introduce: item.introduce || ''
    }
  } else {
    title.value = "新增动物"
  }
}

// 处理图片上传成功
const handleAvatarSuccess = (response: any, uploadFile: UploadFile)=>{
  console.log('图片上传成功响应:', response)
  if (response.code === 200) {
    animalForm.value.pic = response.data
    ElMessage.success('图片上传成功')
  } else {
    ElMessage.error(response.msg || '图片上传失败')
  }
}

// 处理上传错误
const handleUploadError = (error: any) => {
  console.error('上传错误:', error)
  ElMessage.error('上传失败，请检查网络连接')
}

// 保存动物信息
const saveAnimal = () => {
  // 表单验证
  if (!animalForm.value.name) {
    ElMessage.error('请输入动物名称')
    return
  }
  if (!animalForm.value.typeId) {
    ElMessage.error('请选择动物种类')
    return
  }
  if (!animalForm.value.stadiumId) {
    ElMessage.error('请选择动物场馆')
    return
  }
  if (!animalForm.value.habitat) {
    ElMessage.error('请输入栖息地')
    return
  }
  if (!animalForm.value.age) {
    ElMessage.error('请输入年龄')
    return
  }

  // 准备提交数据
  const submitData = {
    ...animalForm.value,
    age: Number(animalForm.value.age),
    gender: Number(animalForm.value.gender),
    health: Number(animalForm.value.health)
  }

  console.log('提交的动物数据:', submitData)

  if (animalForm.value.id) {
    // 编辑动物
    updateAnimal(submitData).then(res => {
      console.log('编辑动物响应:', res.data)
      if (res.data.code === 200) {
        dialogVisible.value = false
        ElMessage.success('修改成功')
        getAnimalList()
      } else {
        ElMessage.error(res.data.msg || '修改失败')
      }
    }).catch(error => {
      console.error('修改失败:', error)
      ElMessage.error('修改失败')
    })
  } else {
    // 新增动物
    addAnimal(submitData).then(res => {
      console.log('新增动物响应:', res.data)
      if (res.data.code === 200) {
        dialogVisible.value = false
        ElMessage.success('新增成功')
        getAnimalList()
      } else {
        ElMessage.error(res.data.msg || '新增失败')
      }
    }).catch(error => {
      console.error('新增失败:', error)
      ElMessage.error('新增失败')
    })
  }
}

// 删除加载状态
const deleteLoading = ref(false)

// 删除动物 - 修复版本
const handleDelete = async (index: number, row: any) => {
  try {
    await ElMessageBox.confirm(
        `确定要删除动物"${row.name}"吗？此操作不可恢复。`,
        '警告',
        {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning',
        }
    )

    deleteLoading.value = true
    const res = await deleteAnimal(row.id)

    if (res.data.code === 200) {
      ElMessage.success('删除成功')
      // 如果删除的是当前页的最后一条数据，需要调整页码
      if (tableData.value.length === 1 && queryForm.value.pageNum > 1) {
        queryForm.value.pageNum--
      }
      getAnimalList()
    } else {
      ElMessage.error(res.data.msg || '删除失败')
    }
  } catch (error: any) {
    if (error === 'cancel' || error.toString().includes('cancel')) {
      ElMessage.info('已取消删除')
    } else {
      console.error('删除失败:', error)
      ElMessage.error('删除失败，请稍后重试')
    }
  } finally {
    deleteLoading.value = false
  }
}

// 编辑动物
const handleEdit = (index: number, row: any) => {
  showDialog(row)
}
</script>

<template>
  <div class="animal">
    <el-card style="height: 100px">
      <div class="header-query">
        <el-input v-model="queryForm.name" style="width: 300px;" size="large" placeholder="请输入动物名称"></el-input>
        <el-select
            v-model="queryForm.typeId"
            placeholder="请选择动物种类"
            size="large"
            style="width: 240px;margin: 0 20px"
        >
          <el-option
              v-for="item in animalTypeList"
              :key="item.id"
              :label="item.name"
              :value="item.id"
          />
        </el-select>
        <el-select
            v-model="queryForm.stadiumId"
            placeholder="请选择动物场馆"
            size="large"
            style="width: 240px"
        >
          <el-option
              v-for="item in stadiumList"
              :key="item.id"
              :label="item.name"
              :value="item.id"
          />
        </el-select>
        <el-button style="margin-left: 20px" size="large" type="primary" @click="getAnimalList"> 搜 索</el-button>
      </div>
    </el-card>
    <el-card style="flex: 1;margin-top: 20px">
      <div>
        <el-button @click="showDialog({})" style="margin: 10px 0" size="large" type="primary">
          <el-icon><Plus /></el-icon> 新增动物
        </el-button>
        <el-table
            :data="tableData"
            style="width: 100%"
            border
        >
          <el-table-column prop="pic" label="动物图片" width="180">
            <template #default="scoped">
              <img
                  v-if="scoped.row.pic"
                  width="80px"
                  height="80px"
                  style="border-radius: 10px;object-fit: cover"
                  :src="basePath + scoped.row.pic"
                  :alt="scoped.row.name"
              >
              <div v-else style="width: 80px;height: 80px;background: #f5f5f5;border-radius: 10px;display: flex;align-items: center;justify-content: center;">
                <el-icon><Picture /></el-icon>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="name" label="动物名称" width="180"/>
          <el-table-column prop="typeName" label="动物种类" width="180"/>
          <el-table-column label="性别" width="80">
            <template #default="scoped">
              <el-tag >{{scoped.row.gender == 0?'女':'男'}}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="habitat" label="栖息地" width="180"/>
          <el-table-column label="年龄" width="80">
            <template #default="scoped">
              {{scoped.row.age}}岁
            </template>
          </el-table-column>
          <el-table-column prop="stadiumName" label="场馆名称" width="180"/>
<!--          <el-table-column  label="建议饮食" width="180">-->
<!--            <template #default="scoped">-->
<!--              <el-tag >{{scoped.row.foodName || scoped.row.food_name }}</el-tag>-->
<!--            </template>-->
<!--          </el-table-column>-->
          <el-table-column  label="健康状态" width="180">
            <template #default="scoped">
              <el-tag :type="scoped.row.health == 0?'success':'danger'">{{scoped.row.health == 0?'健康':'异常' }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="introduce" label="动物介绍" width="200" show-overflow-tooltip />
          <el-table-column label="操作" width="180">
            <template #default="scope">
              <el-button size="small" @click="handleEdit(scope.$index, scope.row)">
                编辑
              </el-button>
              <el-button
                  size="small"
                  type="danger"
                  :loading="deleteLoading"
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

    <!-- 新增/编辑动物对话框 -->
    <el-dialog v-model="dialogVisible" :title="title" width="600px">
      <el-form :model="animalForm" label-width="100px">
        <el-form-item label="动物名称" required>
          <el-input v-model="animalForm.name" placeholder="请输入动物名称"></el-input>
        </el-form-item>
        <el-form-item label="动物种类" required>
          <el-select v-model="animalForm.typeId" placeholder="请选择动物种类" style="width: 100%">
            <el-option
                v-for="item in animalTypeList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="所属场馆" required>
          <el-select v-model="animalForm.stadiumId" placeholder="请选择动物场馆" style="width: 100%">
            <el-option
                v-for="item in stadiumList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="性别">
          <el-radio-group v-model="animalForm.gender">
            <el-radio :value="0">雌性</el-radio>
            <el-radio :value="1">雄性</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="栖息地" required>
          <el-input v-model="animalForm.habitat" placeholder="请输入栖息地"></el-input>
        </el-form-item>
        <el-form-item label="年龄" required>
          <el-input v-model="animalForm.age" type="number" placeholder="请输入年龄">
            <template #append>岁</template>
          </el-input>
        </el-form-item>
        <el-form-item label="健康状态">
          <el-radio-group v-model="animalForm.health">
            <el-radio :value="0">健康</el-radio>
            <el-radio :value="1">异常</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="动物介绍">
          <el-input
              v-model="animalForm.introduce"
              type="textarea"
              :rows="3"
              placeholder="请输入动物介绍"
              maxlength="200"
              show-word-limit
          ></el-input>
        </el-form-item>
        <el-form-item label="动物图片">
          <el-upload
              class="avatar-uploader"
              action="http://localhost:9090/upload/uploadImg?type=animal"
              :show-file-list="false"
              :on-success="handleAvatarSuccess"
              :on-error="handleUploadError"
          >
            <img v-if="animalForm.pic" :src="basePath + animalForm.pic" style="width: 178px; height: 178px; object-fit: cover" />
            <el-icon v-else class="avatar-uploader-icon">
              <Plus />
            </el-icon>
          </el-upload>
          <div class="el-upload__tip">只能上传jpg/png文件，且不超过2MB</div>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="saveAnimal">确定</el-button>
        </span>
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

:deep(.avatar-uploader .el-upload) {
  border: 1px dashed var(--el-border-color);
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: var(--el-transition-duration-fast);
}

:deep(.avatar-uploader .el-upload:hover) {
  border-color: var(--el-color-primary);
}

:deep(.el-icon.avatar-uploader-icon) {
  font-size: 28px;
  color: #8c939d;
  width: 178px;
  height: 178px;
  text-align: center;
  line-height: 178px;
}

:deep(.el-upload__tip) {
  font-size: 12px;
  color: #606266;
  margin-top: 7px;
}
</style>