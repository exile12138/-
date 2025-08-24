import { type RouteRecordRaw, createRouter } from "vue-router"
import { history, flatMultiLevelRoutes } from "./helper"
import routeSettings from "@/config/route"

const Layouts = () => import("@/layouts/index.vue")

/**
 * 常驻路由
 * 除了 redirect/403/404/login 等隐藏页面，其他页面建议设置 Name 属性
 */
export const constantRoutes: RouteRecordRaw[] = [
  {
    path: "/redirect",
    component: Layouts,
    meta: {
      hidden: true
    },
    children: [
      {
        path: ":path(.*)",
        component: () => import("@/views/redirect/index.vue")
      }
    ]
  },
  {
    path: "/403",
    component: () => import("@/views/error-page/403.vue"),
    meta: {
      hidden: true
    }
  },
  {
    path: "/404",
    component: () => import("@/views/error-page/404.vue"),
    meta: {
      hidden: true
    },
    alias: "/:pathMatch(.*)*"
  },
  {
    path: "/login",
    component: () => import("@/views/login/index.vue"),
    meta: {
      hidden: true
    }
  },
  {
    path: "/",
    component: Layouts,
    redirect: "/dashboard",
    children: [
      {
        path: "dashboard",
        component: () => import("@/views/dashboard/index.vue"),
        name: "Dashboard",
        meta: {
          title: "首页",
          svgIcon: "dashboard",
          affix: true
        }
      }
    ]
  },
  {
    path: "/table",
    component: Layouts,
    redirect: "/table",
    name: "Table",
    meta: {
      title: "文件",
      // elIcon: "Grid"
      elIcon: "Folder"
    },
    children: [
      {
        path: "file",
        component: () => import("@/views/table/file/index.vue"),
        name: "我的文件",
        meta: {
          title: "我的文件",
          keepAlive: true,
          elIcon: "Files"
        }
      },
      {
        path: "picture",
        component: () => import("@/views/table/picture/picture.vue"),
        name: "图片",
        meta: {
          title: "图片",
          keepAlive: true,
          elIcon: "Picture"
        }
      },
      {
        path: "views",
        component: () => import("@/views/table/view/view.vue"),
        name: "视频",
        meta: {
          title: "视频",
          keepAlive: true,
          elIcon: "View"
        }
      },
      {
        path: "document",
        component: () => import("@/views/table/document/document.vue"),
        name: "文档",
        meta: {
          title: "文档",
          keepAlive: true,
          elIcon: "Document"
        }
      }
    ]
  },
  {
    path: "/share",
    component: Layouts,
    redirect: "/share",
    name: "share",
    meta: {
      title: "我的分享",
      // elIcon: "Grid"
      elIcon: "share"
    },
    children: [
      {
        path: "share",
        component: () => import("@/views/share/share/myshare.vue"),
        name: "我的分享",
        meta: {
          title: "我的分享",
          keepAlive: true
        }
      },
      {
        path: "reciveshare",
        component: () => import("@/views/share/reciveshare/reciveshare.vue"),
        name: "我收到的分享",
        meta: {
          title: "我收到的分享",
          keepAlive: true
        }
      }
    ]
  },

  {
    path: "/PDF",
    component: Layouts,
    redirect: "/PDF-view",
    children: [
      {
        path: "PDF-view",
        component: () => import("@/views/PDF/PDF-view/index.vue"),
        name: "PDF预览",
        meta: {
          title: "PDF预览",
          svgIcon: "sysNotice"
        }
      }
    ]
  },
  {
    path: "/setting",
    component: Layouts,
    redirect: "/setting",
    name: "setting",
    meta: {
      title: "设置",
      // elIcon: "Grid"
      elIcon: "Setting"
    },
    children: [
      {
        path: "setting",
        component: () => import("@/views/setting/setting/base.vue"),
        name: "基础设置",
        meta: {
          title: "基础设置",
          keepAlive: true
        }
      },
      {
        path: "security",
        component: () => import("@/views/setting/security/security.vue"),
        name: "安全设置",
        meta: {
          title: "安全设置",
          keepAlive: true
        }
      }
    ]
  }
]

/**
 * 动态路由
 * 用来放置有权限 (Roles 属性) 的路由
 * 必须带有 Name 属性
 */
export const dynamicRoutes: RouteRecordRaw[] = [
  {
    path: "/permission",
    component: Layouts,
    redirect: "/permission/page",
    name: "Permission",
    meta: {
      title: "权限",
      svgIcon: "lock",
      roles: ["admin", "editor"], // 可以在根路由中设置角色
      alwaysShow: true // 将始终显示根菜单
    },
    children: [
      {
        path: "page",
        component: () => import("@/views/permission/page.vue"),
        name: "PagePermission",
        meta: {
          title: "页面级",
          roles: ["admin"] // 或者在子导航中设置角色
        }
      },
      {
        path: "directive",
        component: () => import("@/views/permission/directive.vue"),
        name: "DirectivePermission",
        meta: {
          title: "按钮级" // 如果未设置角色，则表示：该页面不需要权限，但会继承根路由的角色
        }
      }
    ]
  }
]

const router = createRouter({
  history,
  routes: routeSettings.thirdLevelRouteCache ? flatMultiLevelRoutes(constantRoutes) : constantRoutes
})

/** 重置路由 */
export function resetRouter() {
  // 注意：所有动态路由路由必须带有 Name 属性，否则可能会不能完全重置干净
  window.location.reload()
  try {
    router.getRoutes().forEach((route) => {
      const { name, meta } = route
      if (name && meta.roles?.length) {
        router.hasRoute(name) && router.removeRoute(name)
      }
    })
  } catch {
    // 强制刷新浏览器也行，只是交互体验不是很好
    window.location.reload()
  }
}

export default router
