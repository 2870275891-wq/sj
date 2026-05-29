import VueRouter from 'vue-router'
//引入组件
import Index from '../pages'
import Home from '../pages/home/home'
import Login from '../pages/login/login'
import Register from '../pages/register/register'
import Center from '../pages/center/center'
import Messages from '../pages/messages/list'
import Storeup from '../pages/storeup/list'
import News from '../pages/news/news-list'
import NewsDetail from '../pages/news/news-detail'
import payList from '../pages/pay'

import yuangongList from '../pages/yuangong/list'
import yuangongDetail from '../pages/yuangong/detail'
import yuangongAdd from '../pages/yuangong/add'
import jingliList from '../pages/jingli/list'
import jingliDetail from '../pages/jingli/detail'
import jingliAdd from '../pages/jingli/add'
import gongyingshangList from '../pages/gongyingshang/list'
import gongyingshangDetail from '../pages/gongyingshang/detail'
import gongyingshangAdd from '../pages/gongyingshang/add'
import wuzixinxiList from '../pages/wuzixinxi/list'
import wuzixinxiDetail from '../pages/wuzixinxi/detail'
import wuzixinxiAdd from '../pages/wuzixinxi/add'
import wuzifenleiList from '../pages/wuzifenlei/list'
import wuzifenleiDetail from '../pages/wuzifenlei/detail'
import wuzifenleiAdd from '../pages/wuzifenlei/add'
import wuzirukuList from '../pages/wuziruku/list'
import wuzirukuDetail from '../pages/wuziruku/detail'
import wuzirukuAdd from '../pages/wuziruku/add'
import wuzichukuList from '../pages/wuzichuku/list'
import wuzichukuDetail from '../pages/wuzichuku/detail'
import wuzichukuAdd from '../pages/wuzichuku/add'
import caigoushenqingList from '../pages/caigoushenqing/list'
import caigoushenqingDetail from '../pages/caigoushenqing/detail'
import caigoushenqingAdd from '../pages/caigoushenqing/add'
import caigoudingdanList from '../pages/caigoudingdan/list'
import caigoudingdanDetail from '../pages/caigoudingdan/detail'
import caigoudingdanAdd from '../pages/caigoudingdan/add'
import dingdanyichangList from '../pages/dingdanyichang/list'
import dingdanyichangDetail from '../pages/dingdanyichang/detail'
import dingdanyichangAdd from '../pages/dingdanyichang/add'
import yichangchuliList from '../pages/yichangchuli/list'
import yichangchuliDetail from '../pages/yichangchuli/detail'
import yichangchuliAdd from '../pages/yichangchuli/add'
import dingdanjieshouList from '../pages/dingdanjieshou/list'
import dingdanjieshouDetail from '../pages/dingdanjieshou/detail'
import dingdanjieshouAdd from '../pages/dingdanjieshou/add'
import dingdanfahuoList from '../pages/dingdanfahuo/list'
import dingdanfahuoDetail from '../pages/dingdanfahuo/detail'
import dingdanfahuoAdd from '../pages/dingdanfahuo/add'
import dingdandaohuoList from '../pages/dingdandaohuo/list'
import dingdandaohuoDetail from '../pages/dingdandaohuo/detail'
import dingdandaohuoAdd from '../pages/dingdandaohuo/add'
import dingdanpingjiaList from '../pages/dingdanpingjia/list'
import dingdanpingjiaDetail from '../pages/dingdanpingjia/detail'
import dingdanpingjiaAdd from '../pages/dingdanpingjia/add'
import chatmessageList from '../pages/chatmessage/list'
import chatmessageDetail from '../pages/chatmessage/detail'
import chatmessageAdd from '../pages/chatmessage/add'
import friendList from '../pages/friend/list'
import friendDetail from '../pages/friend/detail'
import friendAdd from '../pages/friend/add'
import newstypeList from '../pages/newstype/list'
import newstypeDetail from '../pages/newstype/detail'
import newstypeAdd from '../pages/newstype/add'

const originalPush = VueRouter.prototype.push
VueRouter.prototype.push = function push(location) {
	return originalPush.call(this, location).catch(err => err)
}

//配置路由
export default new VueRouter({
	routes:[
		{
      path: '/',
      redirect: '/index/home'
    },
		{
			path: '/index',
			component: Index,
			children:[
				{
					path: 'home',
					component: Home
				},
				{
					path: 'center',
					component: Center,
				},
				{
					path: 'pay',
					component: payList,
				},
				{
					path: 'messages',
					component: Messages
				},
				{
					path: 'storeup',
					component: Storeup
				},
				{
					path: 'news',
					component: News
				},
				{
					path: 'newsDetail',
					component: NewsDetail
				},
				{
					path: 'yuangong',
					component: yuangongList
				},
				{
					path: 'yuangongDetail',
					component: yuangongDetail
				},
				{
					path: 'yuangongAdd',
					component: yuangongAdd
				},
				{
					path: 'jingli',
					component: jingliList
				},
				{
					path: 'jingliDetail',
					component: jingliDetail
				},
				{
					path: 'jingliAdd',
					component: jingliAdd
				},
				{
					path: 'gongyingshang',
					component: gongyingshangList
				},
				{
					path: 'gongyingshangDetail',
					component: gongyingshangDetail
				},
				{
					path: 'gongyingshangAdd',
					component: gongyingshangAdd
				},
				{
					path: 'wuzixinxi',
					component: wuzixinxiList
				},
				{
					path: 'wuzixinxiDetail',
					component: wuzixinxiDetail
				},
				{
					path: 'wuzixinxiAdd',
					component: wuzixinxiAdd
				},
				{
					path: 'wuzifenlei',
					component: wuzifenleiList
				},
				{
					path: 'wuzifenleiDetail',
					component: wuzifenleiDetail
				},
				{
					path: 'wuzifenleiAdd',
					component: wuzifenleiAdd
				},
				{
					path: 'wuziruku',
					component: wuzirukuList
				},
				{
					path: 'wuzirukuDetail',
					component: wuzirukuDetail
				},
				{
					path: 'wuzirukuAdd',
					component: wuzirukuAdd
				},
				{
					path: 'wuzichuku',
					component: wuzichukuList
				},
				{
					path: 'wuzichukuDetail',
					component: wuzichukuDetail
				},
				{
					path: 'wuzichukuAdd',
					component: wuzichukuAdd
				},
				{
					path: 'caigoushenqing',
					component: caigoushenqingList
				},
				{
					path: 'caigoushenqingDetail',
					component: caigoushenqingDetail
				},
				{
					path: 'caigoushenqingAdd',
					component: caigoushenqingAdd
				},
				{
					path: 'caigoudingdan',
					component: caigoudingdanList
				},
				{
					path: 'caigoudingdanDetail',
					component: caigoudingdanDetail
				},
				{
					path: 'caigoudingdanAdd',
					component: caigoudingdanAdd
				},
				{
					path: 'dingdanyichang',
					component: dingdanyichangList
				},
				{
					path: 'dingdanyichangDetail',
					component: dingdanyichangDetail
				},
				{
					path: 'dingdanyichangAdd',
					component: dingdanyichangAdd
				},
				{
					path: 'yichangchuli',
					component: yichangchuliList
				},
				{
					path: 'yichangchuliDetail',
					component: yichangchuliDetail
				},
				{
					path: 'yichangchuliAdd',
					component: yichangchuliAdd
				},
				{
					path: 'dingdanjieshou',
					component: dingdanjieshouList
				},
				{
					path: 'dingdanjieshouDetail',
					component: dingdanjieshouDetail
				},
				{
					path: 'dingdanjieshouAdd',
					component: dingdanjieshouAdd
				},
				{
					path: 'dingdanfahuo',
					component: dingdanfahuoList
				},
				{
					path: 'dingdanfahuoDetail',
					component: dingdanfahuoDetail
				},
				{
					path: 'dingdanfahuoAdd',
					component: dingdanfahuoAdd
				},
				{
					path: 'dingdandaohuo',
					component: dingdandaohuoList
				},
				{
					path: 'dingdandaohuoDetail',
					component: dingdandaohuoDetail
				},
				{
					path: 'dingdandaohuoAdd',
					component: dingdandaohuoAdd
				},
				{
					path: 'dingdanpingjia',
					component: dingdanpingjiaList
				},
				{
					path: 'dingdanpingjiaDetail',
					component: dingdanpingjiaDetail
				},
				{
					path: 'dingdanpingjiaAdd',
					component: dingdanpingjiaAdd
				},
				{
					path: 'chatmessage',
					component: chatmessageList
				},
				{
					path: 'chatmessageDetail',
					component: chatmessageDetail
				},
				{
					path: 'chatmessageAdd',
					component: chatmessageAdd
				},
				{
					path: 'friend',
					component: friendList
				},
				{
					path: 'friendDetail',
					component: friendDetail
				},
				{
					path: 'friendAdd',
					component: friendAdd
				},
				{
					path: 'newstype',
					component: newstypeList
				},
				{
					path: 'newstypeDetail',
					component: newstypeDetail
				},
				{
					path: 'newstypeAdd',
					component: newstypeAdd
				},
			]
		},
		{
			path: '/login',
			component: Login
		},
		{
			path: '/register',
			component: Register
		},
	]
})
