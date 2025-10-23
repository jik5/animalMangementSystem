import { createRouter, createWebHistory } from 'vue-router'
/* 路由规则 （路由和页面之间的规则）  */
const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/home',//路由地址
      name: 'home',
      component: () => import('../views/Layout.vue'),
      redirect:'/sall',
      children:[
        {
          path: '/sall',
          name: 'sall',
          component: () => import('../views/Sall.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
        },
        {
          path: '/feedback',
          name: 'feedback',
          component: () => import('../views/Feedback.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
        },
        {
          path: '/sallDetails',
          name: 'sallDetails',
          component: () => import('../views/SallDetails.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
        },
        {
          path: '/attendance',
          name: 'attendance',
          component: () => import('../views/Attendance.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
        },
        {
          path: '/tongji',
          name: 'tongji',
          component: () => import('../views/Tongji.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
        },
        {
          path: '/chat',
          name: 'chat',
          component: () => import('../views/Chat.vue'),
        },
        {
          path: '/animalInfo',
          name: 'animalInfo',
          component: () => import('../views/AnimalInfo.vue'), //懒加载 （项目启动不会加载此页面，当贝调用时加载）
          children:[
            {
              path: '/animalList',
              name: 'animalList',
              component: () => import('../views/AnimalList.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
            },
            {
              path: '/animalDetails',
              name: 'animalDetails',
              component: () => import('../views/AnimalDetails.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
            }
          ]
        }
      ]
    },
   /* {
      path: '/',//路由地址
      name: 'home',
      component: HomeView //全局加载（项目一启动就会加载全部）
    },*/
    {
      path: '/about',
      name: 'about',
      component: () => import('../views/AboutView.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
    },
    {
      path: '/manager/layout',
      name: 'layout',
      component: () => import('../views/manager/Layout.vue'),
      redirect:'/animalManage',
      children:[
        {
          path: '/animalManage',
          name: 'animalManage',
          component: () => import('../views/manager/Animal.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
        } ,
        {
          path: '/people',
          name: 'people',
          component: () => import('../views/manager/People.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
        } ,

        {
          path: '/rule',
          name: 'rule',
          component: () => import('../views/manager/Rule.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
        } ,
        {
          path: '/healthy',
          name: 'healthy',
          component: () => import('../views/manager/Healthy.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
        }
      ]
    },
    {
      path: '/cart',
      name: 'cart',
      component: () => import('../views/Cart.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
    } ,
    {
      path: '/myBuyCard',
      name: 'myBuyCard',
      component: () => import('../views/MyBuycard.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
    },
    {
      path: '/',
      name: 'login',
      component: () => import('../views/Login.vue') //懒加载 （项目启动不会加载此页面，当贝调用时加载）
    }

  ]
})

export default router
