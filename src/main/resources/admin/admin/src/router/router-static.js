import Vue from 'vue';
//配置路由
import VueRouter from 'vue-router'
Vue.use(VueRouter);
//1.创建组件
import Index from '@/views/index'
import Home from '@/views/home'
import Login from '@/views/login'
import NotFound from '@/views/404'
import UpdatePassword from '@/views/update-password'
import pay from '@/views/pay'
import register from '@/views/register'
import center from '@/views/center'
	import news from '@/views/modules/news/list'
	import yuangong from '@/views/modules/yuangong/list'
	import gongyingshang from '@/views/modules/gongyingshang/list'
	import dingdanpingjia from '@/views/modules/dingdanpingjia/list'
	import caigoushenqing from '@/views/modules/caigoushenqing/list'
	import dingdandaohuo from '@/views/modules/dingdandaohuo/list'
	import jingli from '@/views/modules/jingli/list'
	import dingdanyichang from '@/views/modules/dingdanyichang/list'
	import wuzixinxi from '@/views/modules/wuzixinxi/list'
	import wuziruku from '@/views/modules/wuziruku/list'
	import wuzichuku from '@/views/modules/wuzichuku/list'
	import dingdanfahuo from '@/views/modules/dingdanfahuo/list'
	import dingdanjieshou from '@/views/modules/dingdanjieshou/list'
	import caigoudingdan from '@/views/modules/caigoudingdan/list'
	import wuzifenlei from '@/views/modules/wuzifenlei/list'
	import yichangchuli from '@/views/modules/yichangchuli/list'
	import messages from '@/views/modules/messages/list'
	import config from '@/views/modules/config/list'
	import newstype from '@/views/modules/newstype/list'


//2.配置路由   注意：名字
export const routes = [{
	path: '/',
	name: '系统首页',
	component: Index,
	children: [{
		// 这里不设置值，是把main作为默认页面
		path: '/',
		name: '系统首页',
		component: Home,
		meta: {icon:'', title:'center', affix: true}
	}, {
		path: '/updatePassword',
		name: '修改密码',
		component: UpdatePassword,
		meta: {icon:'', title:'updatePassword'}
	}, {
		path: '/pay',
		name: '支付',
		component: pay,
		meta: {icon:'', title:'pay'}
	}, {
		path: '/center',
		name: '个人信息',
		component: center,
		meta: {icon:'', title:'center'}
	}
	,{
		path: '/news',
		name: '公告资讯',
		component: news
	}
	,{
		path: '/yuangong',
		name: '员工',
		component: yuangong
	}
	,{
		path: '/gongyingshang',
		name: '供应商',
		component: gongyingshang
	}
	,{
		path: '/dingdanpingjia',
		name: '订单评价',
		component: dingdanpingjia
	}
	,{
		path: '/caigoushenqing',
		name: '采购申请',
		component: caigoushenqing
	}
	,{
		path: '/dingdandaohuo',
		name: '订单到货',
		component: dingdandaohuo
	}
	,{
		path: '/jingli',
		name: '经理',
		component: jingli
	}
	,{
		path: '/dingdanyichang',
		name: '订单异常',
		component: dingdanyichang
	}
	,{
		path: '/wuzixinxi',
		name: '物资信息',
		component: wuzixinxi
	}
	,{
		path: '/wuziruku',
		name: '物资入库',
		component: wuziruku
	}
	,{
		path: '/wuzichuku',
		name: '物资出库',
		component: wuzichuku
	}
	,{
		path: '/dingdanfahuo',
		name: '订单发货',
		component: dingdanfahuo
	}
	,{
		path: '/dingdanjieshou',
		name: '订单接收',
		component: dingdanjieshou
	}
	,{
		path: '/caigoudingdan',
		name: '采购订单',
		component: caigoudingdan
	}
	,{
		path: '/wuzifenlei',
		name: '物资分类',
		component: wuzifenlei
	}
	,{
		path: '/yichangchuli',
		name: '异常处理',
		component: yichangchuli
	}
	,{
		path: '/messages',
		name: '留言板',
		component: messages
	}
	,{
		path: '/config',
		name: '轮播图管理',
		component: config
	}
	,{
		path: '/newstype',
		name: '公告资讯分类',
		component: newstype
	}
	]
	},
	{
		path: '/login',
		name: 'login',
		component: Login,
		meta: {icon:'', title:'login'}
	},
	{
		path: '/register',
		name: 'register',
		component: register,
		meta: {icon:'', title:'register'}
	},
	{
		path: '*',
		component: NotFound
	}
]
//3.实例化VueRouter  注意：名字
const router = new VueRouter({
	mode: 'hash',
	/*hash模式改为history*/
	routes // （缩写）相当于 routes: routes
})
const originalPush = VueRouter.prototype.push
//修改原型对象中的push方法
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}
export default router;
