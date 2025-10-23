<script setup lang="ts">
import {onMounted, ref, nextTick} from "vue";
import {getAllUserInfo,addUserInfo,updateUserInfo,deleteUserInfo} from "@/api/user";
import {getAllAnimalByUid,getAllAnimalByNotUid,addMyAnimals, getAllAnimals} from "@/api/animal";
import type {UploadFile, UploadFiles} from "element-plus";
import {ElMessage, ElMessageBox, ElNotification} from "element-plus";
import {storeToRefs} from "pinia";
import {useAnimalStore} from "@/stores/counter";

const store = useAnimalStore()
const {basePath,user} = storeToRefs(store)

const queryForm = ref({
  username: '',
  role: null,
  pageNum: 1,
  pageSize: 6
})
const total = ref(0)
const tableData = ref([])

const getAllUserList = () => {
  // 创建一个新的查询对象，过滤掉空值
  const queryParams = {
    ...queryForm.value,
    role: queryForm.value.role || undefined // 如果是 null 或空值，设为 undefined
  }

  getAllUserInfo(queryParams).then(res => {
    tableData.value = res.data.data.rows
    total.value = res.data.data.total
  })
}

const dialogTableVisible = ref(false)
const attendanceList = ref([])
const showAttendanceList = (list: any, username: any) => {
  dialogTableVisible.value = true
  attendanceList.value = list
  attendanceList.value.forEach(x => {
    x.username = username
  })
}

const handleDelete = (index: number, row: any) => {
  ElMessageBox.confirm(
      `确定要删除员工"${row.username}"吗？此操作不可恢复。`,
      '警告',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }
  ).then(() => {
    deleteUserInfo(row.id).then(res => {
      if (res.data.code === 200) {
        ElMessage.success('删除成功')
        getAllUserList()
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

const handleSizeChange = (val: number) => {
  queryForm.value.pageSize = val
  getAllUserList()
}

const handleCurrentChange = (val: number) => {
  queryForm.value.pageNum = val
  getAllUserList()
}

onMounted(() => {
  getAllUserList()
})

/* 添加或删除 */
const dialogVisible = ref(false)
const title = ref('')
const userForm = ref({
  id: '',
  username: '',
  email: '',
  workTime: '',
  role:'',
  pic: '',
  certificatePic: ''
})

const showDialog = (item: any) => {
  fileList.value = []
  userForm.value= {}
  dialogVisible.value = true
  if (item.id) {
    title.value = '修改员工信息'
    userForm.value = {...item}
    if (item.certificatePic) {
      fileList.value.push({name:item.certificatePic,url:basePath.value + item.certificatePic})
    }
  } else {
    title.value = "添加员工信息"
  }
}

// 简化的头像上传处理 - 模仿成功版本
const handleAvatarSuccess = (response: any, uploadFile: UploadFile)=>{
  userForm.value.pic = response.data
  ElMessage.success('头像上传成功')
}

// 简化的证书上传处理 - 模仿成功版本
const bookSuccess = (response: any, uploadFile: UploadFile)=>{
  userForm.value.certificatePic = response.data
  ElMessage.success('证书上传成功')
}

// 简化的错误处理
const handleUploadError = (error: any) => {
  console.error('上传错误:', error)
  ElMessage.error('上传失败，请检查网络连接')
}

const addUser = ()=>{
  // 添加表单验证
  if (!userForm.value.username) {
    ElMessage.error('请输入员工姓名')
    return
  }
  if (!userForm.value.email) {
    ElMessage.error('请输入邮箱')
    return
  }
  if (!userForm.value.role) {
    ElMessage.error('请选择人员权限')
    return
  }

  // 确保数据格式正确
  const submitData = {
    ...userForm.value,
    workTime: userForm.value.workTime || '0'
  }

  if(userForm.value.id){
    updateUserInfo(submitData).then(res=>{
      if (res.data.code === 200) {
        dialogVisible.value = false
        ElMessage.success('修改成功')
        getAllUserList()
      } else {
        ElMessage.error(res.data.msg || '修改失败')
      }
    }).catch(error => {
      console.error('修改失败:', error)
      ElMessage.error('修改失败')
    })
  }else{
    addUserInfo(submitData).then(res=>{
      if (res.data.code === 200) {
        dialogVisible.value = false
        userForm.value = {
          id: '',
          username: '',
          email: '',
          workTime: '',
          role:'',
          pic: '',
          certificatePic: ''
        }
        fileList.value = []
        ElMessage.success('添加成功')
        getAllUserList()
      } else {
        ElMessage.error(res.data.msg || '添加失败')
      }
    }).catch(error => {
      console.error('添加失败:', error)
      ElMessage.error('添加失败')
    })
  }
}

const fileList = ref([])
const dialogVisibleImg = ref(false)
const bookPic = ref('')
const showZhengShu = (item:any)=>{
  dialogVisibleImg.value = true
  bookPic.value = item
}

/* 修改后的动物分配功能 */
const drawer = ref(false)
const currentEmployee = ref<any>(null) // 当前操作的员工

// 修改 showDrawer 方法，接收员工参数
const showDrawer = (row: any) => {
  currentEmployee.value = row
  drawer.value = true

  // 重置数据
  myAnimals.value = []
  allAnimals.value = []
  selectedAnimalIds.value = []

  // 获取该员工当前的动物
  getAllAnimalByUid(row.id).then(res => {
    const animals = res.data.data || [];

    // 对当前员工的动物进行去重
    const uniqueMyAnimals = [];
    const seenMyIds = new Set();

    animals.forEach(current => {
      const animalId = current.aid || current.id;
      if (animalId && !seenMyIds.has(animalId)) {
        seenMyIds.add(animalId);
        uniqueMyAnimals.push(current);
      }
    });

    myAnimals.value = uniqueMyAnimals;
    // 设置初始选中的动物ID
    selectedAnimalIds.value = uniqueMyAnimals.map((animal: any) => animal.aid || animal.id);

    // 获取所有动物用于选择
    getAllAllAnimals()
  })
}

// 获取所有动物的方法 - 修复版本
const getAllAllAnimals = () => {
  return getAllAnimals().then(res => {
    if (res.data.code === 200) {
      // 确保数据是数组格式
      let animals = [];

      // 处理不同的数据结构
      if (Array.isArray(res.data.data)) {
        animals = res.data.data;
      } else if (res.data.data && Array.isArray(res.data.data.rows)) {
        animals = res.data.data.rows;
      } else if (res.data.data && Array.isArray(res.data.data.list)) {
        animals = res.data.data.list;
      } else {
        animals = res.data.data || [];
      }

      // 严格的去重处理：基于动物ID去重
      const uniqueAnimals = [];
      const seenIds = new Set();

      animals.forEach(current => {
        // 尝试获取动物ID，优先使用 aid，其次使用 id
        const animalId = current.aid || current.id;

        if (animalId && !seenIds.has(animalId)) {
          seenIds.add(animalId);
          uniqueAnimals.push(current);
        } else if (!animalId) {
          // 如果没有ID，使用名称和场馆作为唯一标识
          const uniqueKey = `${current.animalName}-${current.stadiumName}`;
          if (!seenIds.has(uniqueKey)) {
            seenIds.add(uniqueKey);
            uniqueAnimals.push(current);
          }
        }
      });

      allAnimals.value = uniqueAnimals;
    } else {
      // 使用更安全的备用方案
      return getSafeAnimalList();
    }
  }).catch(error => {
    console.error('获取所有动物失败:', error);
    // 使用备用方案
    return getSafeAnimalList();
  });
}

// 添加安全的备用方案
const getSafeAnimalList = () => {
  return getAllAnimalByNotUid(currentEmployee.value?.id || 0).then(res => {
    const animals = res.data.data || [];

    // 严格的去重处理
    const uniqueAnimals = [];
    const seenIds = new Set();

    animals.forEach(current => {
      const animalId = current.aid || current.id;
      if (animalId && !seenIds.has(animalId)) {
        seenIds.add(animalId);
        uniqueAnimals.push(current);
      }
    });

    allAnimals.value = uniqueAnimals;
  }).catch(backupError => {
    console.error('备用方案也失败:', backupError);
    allAnimals.value = [];
  });
}

const allAnimals = ref([]) // 所有动物列表
const myAnimals = ref([]) // 当前员工的动物
const selectedAnimalIds = ref<number[]>([]) // 选中的动物ID数组

// 提交修改
const confirmClick = () => {
  if (!currentEmployee.value) return

  // 严格的去重处理
  const uniqueAidList = [...new Set(selectedAnimalIds.value)]

  if (uniqueAidList.length === 0) {
    ElMessage.warning('请至少选择一个动物')
    return
  }

  const obj = {
    uid: currentEmployee.value.id,
    aidList: uniqueAidList
  }

  addMyAnimals(obj).then(res => {
    if (res.data.code === 200) {
      ElNotification.success({
        title: '成功',
        message: `已成功更新${uniqueAidList.length}个动物的分配`,
        offset: 100,
      })

      // 刷新当前员工的动物列表
      setTimeout(() => {
        getAllAnimalByUid(currentEmployee.value.id).then(res => {
          const animals = res.data.data || [];

          // 严格的去重处理
          const uniqueAnimals = [];
          const seenIds = new Set();

          animals.forEach(current => {
            const animalId = current.aid || current.id;
            if (animalId && !seenIds.has(animalId)) {
              seenIds.add(animalId);
              uniqueAnimals.push(current);
            }
          });

          myAnimals.value = uniqueAnimals;
          // 更新选中状态
          selectedAnimalIds.value = uniqueAnimals.map((animal: any) => animal.aid || animal.id);
        })
      }, 500)
    } else {
      ElMessage.error(res.data.msg || '更新失败')
    }
  }).catch(error => {
    console.error('分配动物失败:', error)
    ElMessage.error('更新失败，请检查网络连接')
  })
}

// 判断动物是否被选中
const isAnimalSelected = (animal: any) => {
  return selectedAnimalIds.value.includes(animal.aid || animal.id)
}

// 切换动物选择状态
const toggleAnimalSelection = (animal: any) => {
  const animalId = animal.aid || animal.id
  const index = selectedAnimalIds.value.indexOf(animalId)

  if (index > -1) {
    // 如果已选中，则取消选中
    selectedAnimalIds.value.splice(index, 1)
  } else {
    // 如果未选中，则选中
    selectedAnimalIds.value.push(animalId)
  }
}

// 全选当前员工的动物
const selectAllCurrent = () => {
  const currentAnimalIds = myAnimals.value.map((animal: any) => animal.aid || animal.id)
  selectedAnimalIds.value = [...new Set([...selectedAnimalIds.value, ...currentAnimalIds])]
}

// 取消全选当前员工的动物
const deselectAllCurrent = () => {
  const currentAnimalIds = myAnimals.value.map((animal: any) => animal.aid || animal.id)
  selectedAnimalIds.value = selectedAnimalIds.value.filter(id => !currentAnimalIds.includes(id))
}

// 全选所有动物
const selectAllAnimals = () => {
  const allAnimalIds = allAnimals.value.map((animal: any) => animal.aid || animal.id)
  selectedAnimalIds.value = [...new Set([...selectedAnimalIds.value, ...allAnimalIds])]
}

// 取消全选所有动物
const deselectAllAnimals = () => {
  const allAnimalIds = allAnimals.value.map((animal: any) => animal.aid || animal.id)
  selectedAnimalIds.value = selectedAnimalIds.value.filter(id => !allAnimalIds.includes(id))
}
</script>

<template>
  <div class="animal">
    <el-card style="height: 100px">
      <div class="header-query">
        <el-input v-model="queryForm.username" style="width: 300px;" size="large"
                  placeholder="请输入员工姓名"></el-input>
        <el-select
            v-model="queryForm.role"
            placeholder="请选择人员职责"
            size="large"
            style="width: 240px;margin: 0 20px"
        >
          <el-option label="管理员" :value="1"/>
          <el-option label="饲养员" :value="2"/>
          <el-option label="普通用户" :value="3"/>
        </el-select>
        <el-button @click="getAllUserList" style="margin-left: 20px" size="large" type="primary"> 搜 索</el-button>
      </div>
    </el-card>
    <el-card style="flex: 1;margin-top: 20px">
      <div>
        <el-button @click="showDialog({})" style="margin: 10px 0" size="large" type="primary">
          <el-icon>
            <Plus/>
          </el-icon>
          新增员工
        </el-button>
        <el-table
            :data="tableData"
            style="width: 100%"
            border
        >
          <el-table-column prop="date" label="头像" width="180">
            <template #default="scoped">
              <img
                  v-if="scoped.row.pic"
                  style="width: 60px;height: 60px;border-radius: 10px;object-fit: cover"
                  :src="basePath + scoped.row.pic"
                  :alt="scoped.row.username"
              >
              <div v-else style="width: 60px;height: 60px;background: #f5f5f5;border-radius: 10px;display: flex;align-items: center;justify-content: center;">
                <el-icon><User /></el-icon>
              </div>
            </template>
          </el-table-column>
          <el-table-column prop="username" label="员工姓名" width="180"/>
          <el-table-column label="工作年限" width="100">
            <template #default="scoped">
              <div>{{ scoped.row.workTime }}年</div>
            </template>
          </el-table-column>
          <el-table-column label="员工证书">
            <template #default="scoped">
              <el-button v-if="scoped.row.role == 2 && scoped.row.certificatePic" @click="showZhengShu(basePath + scoped.row.certificatePic)" type="text">点击查看证书</el-button>
              <div v-else style="color: gray">非员工无证书</div>
            </template>
          </el-table-column>
          <el-table-column label="员工考勤">
            <template #default="scoped">
              <el-button v-if="scoped.row.role == 1 || scoped.row.role == 2" @click="showAttendanceList(scoped.row.attendanceList,scoped.row.username)" type="text">
                点击查看考勤
              </el-button>
              <div v-else style="color: gray">非员工无需考勤</div>
            </template>
          </el-table-column>
          <el-table-column prop="email" label="邮箱账号" width="180"/>
          <el-table-column label="人员权限">
            <template #default="scoped">
              <el-tag :type="scoped.row.role == 1 ? 'danger' : scoped.row.role == 2 ? 'warning' : 'success'">
                {{scoped.row.role ==3?'普通用户':scoped.row.role ==2?'饲养员':'管理员'}}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="Operations">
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
              <el-button v-show="scope.row.role == 2" type="primary" size="small" @click="showDrawer(scope.row)">
                分配动物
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

    <!-- 新增/编辑员工对话框 -->
    <el-dialog v-model="dialogVisible" :title="title" width="500px" @closed="fileList = []">
      <el-form :model="userForm" label-width="100px">
        <el-form-item label="员工姓名" required>
          <el-input v-model="userForm.username" placeholder="请输入员工姓名"></el-input>
        </el-form-item>
        <el-form-item label="邮箱" required>
          <el-input v-model="userForm.email" placeholder="请输入邮箱"></el-input>
        </el-form-item>
        <el-form-item label="工作年限">
          <el-input v-model="userForm.workTime" placeholder="请输入工作年限" type="number" min="0">
            <template #append>年</template>
          </el-input>
        </el-form-item>
        <el-form-item label="人员权限" required>
          <el-select v-model="userForm.role" placeholder="请选择权限" style="width: 100%">
            <el-option label="管理员" :value="1"></el-option>
            <el-option label="饲养员" :value="2"></el-option>
            <el-option label="普通用户" :value="3"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="头像">
          <el-upload
              class="avatar-uploader"
              action="http://localhost:9090/upload/uploadImg?type=user"
              :show-file-list="false"
              :on-success="handleAvatarSuccess"
              :on-error="handleUploadError"
          >
            <img v-if="userForm.pic" :src="basePath + userForm.pic" class="avatar" />
            <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
          </el-upload>
          <div class="el-upload__tip">只能上传jpg/png文件，且不超过2MB</div>
        </el-form-item>
        <el-form-item label="员工证书" v-if="userForm.role == 2">
          <el-upload
              v-model:file-list="fileList"
              action="http://localhost:9090/upload/uploadImg?type=user"
              list-type="picture"
              :on-success="bookSuccess"
              :on-error="handleUploadError"
              :limit="1"
          >
            <el-button type="primary">点击上传</el-button>
            <template #tip>
              <div class="el-upload__tip">
                只能上传jpg/png文件，且不超过5MB
              </div>
            </template>
          </el-upload>
        </el-form-item>
      </el-form>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="addUser">确定</el-button>
        </span>
      </template>
    </el-dialog>

    <!-- 查看证书图片对话框 -->
    <el-dialog v-model="dialogVisibleImg" title="员工证书" width="400px">
      <img :src="bookPic" style="width: 100%; height: auto; max-height: 500px; object-fit: contain" />
    </el-dialog>

    <!-- 考勤列表对话框 -->
    <el-dialog v-model="dialogTableVisible" title="员工考勤" width="700px">
      <el-table :data="attendanceList">
        <el-table-column property="username" label="员工姓名" width="120" />
        <el-table-column property="date" label="考勤日期" width="120" />
        <el-table-column property="status" label="考勤状态" width="120">
          <template #default="scope">
            <el-tag :type="scope.row.status === '正常' ? 'success' : 'danger'">
              {{ scope.row.status }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column property="remark" label="备注" />
      </el-table>
    </el-dialog>

    <!-- 修改后的动物分配抽屉 -->
    <el-drawer v-model="drawer" size="50%">
      <template #header>
        <h3>分配动物 - {{ currentEmployee?.username }}</h3>
      </template>
      <template #default>
        <div class="animal-assignment">
          <div class="current-animals">
            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 10px;">
              <h4>当前已分配动物 ({{ myAnimals.length }})</h4>
              <div>
                <el-button size="small" @click="selectAllCurrent">全选</el-button>
                <el-button size="small" @click="deselectAllCurrent">取消全选</el-button>
              </div>
            </div>
            <el-scrollbar style="height: 200px; border: 1px solid #e4e7ed; padding: 10px; border-radius: 4px;">
              <div v-if="myAnimals.length === 0" style="text-align: center; color: #909399; padding: 20px;">
                暂无分配的动物
              </div>
              <div
                  v-else
                  v-for="(item,index) in myAnimals"
                  :key="`my-${item.aid || item.id || index}`"
                  class="animal-item"
                  :class="{ 'selected': isAnimalSelected(item) }"
                  @click="toggleAnimalSelection(item)"
              >
                <img
                    v-if="item.pic"
                    style="width: 40px;height: 40px;border-radius: 5px;object-fit: cover"
                    :src="basePath + item.pic"
                    :alt="item.animalName"
                >
                <div v-else style="width: 40px;height: 40px;background: #f5f5f5;border-radius: 5px;display: flex;align-items: center;justify-content: center;">
                  <el-icon><Picture /></el-icon>
                </div>
                <div style="margin-left: 15px; flex: 1">
                  <div style="font-weight: bold">{{ item.animalName }}</div>
                  <div style="font-size: 12px; color: #666">{{ item.stadiumName }}</div>
                </div>
                <el-icon v-if="isAnimalSelected(item)" style="color: #409EFF;">
                  <Check />
                </el-icon>
              </div>
            </el-scrollbar>
          </div>

          <div class="all-animals" style="margin-top: 20px">
            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 10px;">
              <h4>所有动物列表 ({{ allAnimals.length }})</h4>
              <div>
                <el-button size="small" @click="selectAllAnimals">全选</el-button>
                <el-button size="small" @click="deselectAllAnimals">取消全选</el-button>
              </div>
            </div>
            <el-scrollbar style="height: 300px; border: 1px solid #e4e7ed; padding: 10px; border-radius: 4px;">
              <div v-if="allAnimals.length === 0" style="text-align: center; color: #909399; padding: 20px;">
                暂无动物数据
              </div>
              <div
                  v-else
                  v-for="(item,index) in allAnimals"
                  :key="`all-${item.aid || item.id || index}`"
                  class="animal-item"
                  :class="{ 'selected': isAnimalSelected(item) }"
                  @click="toggleAnimalSelection(item)"
              >
                <img
                    v-if="item.pic"
                    style="width: 40px;height: 40px;border-radius: 5px;object-fit: cover"
                    :src="basePath + item.pic"
                    :alt="item.animalName"
                >
                <div v-else style="width: 40px;height: 40px;background: #f5f5f5;border-radius: 5px;display: flex;align-items: center;justify-content: center;">
                  <el-icon><Picture /></el-icon>
                </div>
                <div style="margin-left: 15px; flex: 1">
                  <div style="font-weight: bold">{{ item.animalName }}</div>
                  <div style="font-size: 12px; color: #666">{{ item.stadiumName }}</div>
                </div>
                <el-icon v-if="isAnimalSelected(item)" style="color: #409EFF;">
                  <Check />
                </el-icon>
              </div>
            </el-scrollbar>
          </div>

          <div class="selection-info" style="margin-top: 20px; padding: 15px; background: #f5f7fa; border-radius: 4px;">
            <div>已选中 <span style="color: #409EFF; font-weight: bold">{{ selectedAnimalIds.length }}</span> 个动物</div>
            <div style="font-size: 12px; color: #666; margin-top: 5px">
              当前员工动物: {{ myAnimals.length }} 个 | 所有动物: {{ allAnimals.length }} 个
            </div>
            <div style="font-size: 12px; color: #666; margin-top: 5px">
              点击动物可以选中或取消选中，提交后将会更新员工的动物分配
            </div>
          </div>
        </div>
      </template>

      <template #footer>
        <div style="flex: auto; display: flex; justify-content: flex-end; gap: 10px">
          <el-button @click="drawer = false">取消</el-button>
          <el-button type="primary" @click="confirmClick">保存分配</el-button>
        </div>
      </template>
    </el-drawer>
  </div>
</template>

<style scoped>
:deep(.el-scrollbar){
  height: 450px;
}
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

:deep(.avatar-uploader .avatar) {
  width: 178px;
  height: 178px;
  display: block;
  object-fit: cover;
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

/* 动物分配样式 */
.animal-item {
  display: flex;
  align-items: center;
  padding: 10px;
  margin: 5px 0;
  border: 1px solid #e4e7ed;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s;
}

.animal-item:hover {
  background-color: #f5f7fa;
  border-color: #c0c4cc;
}

.animal-item.selected {
  background-color: #ecf5ff;
  border-color: #409EFF;
}

.current-animals h4,
.all-animals h4 {
  margin-bottom: 10px;
  color: #303133;
}

.selection-info {
  border-left: 4px solid #409EFF;
}

/* 上传提示样式 */
:deep(.el-upload__tip) {
  font-size: 12px;
  color: #606266;
  margin-top: 7px;
}

/* 表单必填项样式 */
:deep(.el-form-item.is-required .el-form-item__label:before) {
  content: '*';
  color: #F56C6C;
  margin-right: 4px;
}
</style>