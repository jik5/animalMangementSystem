import './assets/main.css'

import { createApp } from 'vue'
import { createPinia } from 'pinia'

import {createPersistedState} from 'pinia-plugin-persistedstate';
import App from './App.vue'
import router from './router'
import './style/element/index.scss'
/* 导入element-ui依赖库 */
import ElementPlus from 'element-plus'
// import 'element-plus/dist/index.css'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'

import zhCn from 'element-plus/es/locale/lang/zh-cn'


const app = createApp(App)
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
    app.component(key, component)
}
app.use(ElementPlus, {
    locale: zhCn,
})
app.config.globalProperties.$basePath = "http://localhost:9090"
app.use(ElementPlus)
const pinia = createPinia();
pinia.use(
    createPersistedState({
        // 所有 Store 都开启持久化存储
        auto: true
    })
)
app.use(pinia)
app.use(router)

app.mount('#app')
