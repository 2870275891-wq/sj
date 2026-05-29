<template>
	<div class="home-preview">
		

		<!-- 新闻资讯 -->
		<div id="animate_newsnews" class="news animate__animated">
			<div class="news_title_box">
				<span class="news_title">公告资讯</span>
				<span class="news_subhead">{{'news'.toUpperCase()}}</span>
			</div>
			<!-- 样式五 -->
			<div v-if="newsList.length" class="list list5 index-pv1">
				<div @click="toDetail('newsDetail', newsList[0])" v-if="newsList.length>0" class="list-item animation-box">
					<img :src="baseUrl + newsList[0].picture" alt="">
					<div class="infoBox">
						<div class="name line1">{{newsList[0].title}}</div>
						<div class="desc line3">{{newsList[0].introduction}}</div>
						<div class="time_item">
							<span class="icon iconfont icon-shijian21"></span>
							<span class="label">发布时间：</span>
							<span class="text">{{newsList[0].addtime.split(' ')[0]}}</span>
						</div>
						<div class="publisher_item">
							<span class="icon iconfont icon-geren16"></span>
							<span class="label">发布人：</span>
							<span class="text">{{newsList[0].name}}</span>
						</div>
						<div class="like_item">
							<span class="icon iconfont icon-zan10"></span>
							<span class="label">点赞数：</span>
							<span class="text">{{newsList[0].thumbsupnum}}</span>
						</div>
						<div class="collect_item">
							<span class="icon iconfont icon-shoucang10"></span>
							<span class="label">收藏量：</span>
							<span class="text">{{newsList[0].storeupnum}}</span>
						</div>
						<div class="view_item">
							<span class="icon iconfont icon-chakan9"></span>
							<span class="label">点击量：</span>
							<span class="text">{{newsList[0].clicknum}}</span>
						</div>
					</div>
				</div>
				<div class="list-body">
					<div @click="toDetail('newsDetail', newsList[1])" v-if="newsList.length>1" class="list-item1 animation-box">
						<div class="name line1">{{newsList[1].title}}</div>
						<div class="desc line3">{{newsList[1].introduction}}</div>
						<div class="time_item">
							<span class="icon iconfont icon-shijian21"></span>
							<span class="label">发布时间：</span>
							<span class="text">{{newsList[1].addtime.split(' ')[0]}}</span>
						</div>
						<div class="publisher_item">
							<span class="icon iconfont icon-geren16"></span>
							<span class="label">发布人：</span>
							<span class="text">{{newsList[1].name}}</span>
						</div>
						<div class="like_item">
							<span class="icon iconfont icon-zan10"></span>
							<span class="label">点赞数：</span>
							<span class="text">{{newsList[1].thumbsupnum}}</span>
						</div>
						<div class="collect_item">
							<span class="icon iconfont icon-shoucang10"></span>
							<span class="label">收藏量：</span>
							<span class="text">{{newsList[1].storeupnum}}</span>
						</div>
						<div class="view_item">
							<span class="icon iconfont icon-chakan9"></span>
							<span class="label">点击量：</span>
							<span class="text">{{newsList[1].clicknum}}</span>
						</div>
					</div>
					<div @click="toDetail('newsDetail', newsList[2])" v-if="newsList.length>2" class="list-item2 animation-box">
						<div class="name line1">{{newsList[2].title}}</div>
						<div class="desc line3">{{newsList[2].introduction}}</div>
						<div class="time_item">
							<span class="icon iconfont icon-shijian21"></span>
							<span class="label">发布时间：</span>
							<span class="text">{{newsList[2].addtime.split(' ')[0]}}</span>
						</div>
						<div class="publisher_item">
							<span class="icon iconfont icon-geren16"></span>
							<span class="label">发布人：</span>
							<span class="text">{{newsList[2].name}}</span>
						</div>
						<div class="like_item">
							<span class="icon iconfont icon-zan10"></span>
							<span class="label">点赞数：</span>
							<span class="text">{{newsList[2].thumbsupnum}}</span>
						</div>
						<div class="collect_item">
							<span class="icon iconfont icon-shoucang10"></span>
							<span class="label">收藏量：</span>
							<span class="text">{{newsList[2].storeupnum}}</span>
						</div>
						<div class="view_item">
							<span class="icon iconfont icon-chakan9"></span>
							<span class="label">点击量：</span>
							<span class="text">{{newsList[2].clicknum}}</span>
						</div>
					</div>
					<div @click="toDetail('newsDetail', newsList[3])" v-if="newsList.length>3" class="list-item3 animation-box">
						<div class="name line1">{{newsList[3].title}}</div>
						<div class="desc line3">{{newsList[3].introduction}}</div>
						<div class="time_item">
							<span class="icon iconfont icon-shijian21"></span>
							<span class="label">发布时间：</span>
							<span class="text">{{newsList[3].addtime.split(' ')[0]}}</span>
						</div>
						<div class="publisher_item">
							<span class="icon iconfont icon-geren16"></span>
							<span class="label">发布人：</span>
							<span class="text">{{newsList[3].name}}</span>
						</div>
						<div class="like_item">
							<span class="icon iconfont icon-zan10"></span>
							<span class="label">点赞数：</span>
							<span class="text">{{newsList[3].thumbsupnum}}</span>
						</div>
						<div class="collect_item">
							<span class="icon iconfont icon-shoucang10"></span>
							<span class="label">收藏量：</span>
							<span class="text">{{newsList[3].storeupnum}}</span>
						</div>
						<div class="view_item">
							<span class="icon iconfont icon-chakan9"></span>
							<span class="label">点击量：</span>
							<span class="text">{{newsList[3].clicknum}}</span>
						</div>
					</div>
				</div>
			</div>
			<div class="moreBtn" @click="moreBtn('news')">
				<span class="text">查看更多</span>
				<i class="icon iconfont icon-gengduo1"></i>
			</div>
		</div>
	</div>
</template>

<script>
import 'animate.css'
import Swiper from "swiper";
import * as echarts from 'echarts'

export default {
	data() {
		return {
			baseUrl: '',
			newsList: [],
			wuzixinxiCount: 0,
			caigoudingdanCount: 0,
			boardBase: { barNum: 8 }
		};
	},
	created() {
		this.baseUrl = this.$config.baseUrl;
		this.getNewsList();
		this.getList();
	},
	mounted() {
		window.addEventListener('scroll', this.handleScroll);
		setTimeout(() => {
			this.handleScroll();
		}, 100);
		this.swiperChanges();
		this.getwuzixinxiCount();
		this.wuzixinxiChart1();
		this.getcaigoudingdanCount();
		this.caigoudingdanChart1();
	},
	beforeDestroy() {
		window.removeEventListener('scroll', this.handleScroll);
	},
	methods: {
		swiperChanges() {
			setTimeout(() => {}, 750);
		},
		handleScroll() {
			let arr = [
				{id:'about',css:'animate__bounce'},
				{id:'system',css:'animate__bounce'},
				{id:'statis1',css:'animate__fadeInUp'},
				{id:'statis2',css:'animate__fadeInUp'},
				{id:'wuzixinxiChart1',css:'animate__fadeInUp'},
				{id:'caigoudingdanChart1',css:'animate__fadeInUp'},
				{id:'animate_newsnews',css:'animate__bounce'}
			];
			for (let i in arr) {
				let doc = document.getElementById(arr[i].id);
				if (doc) {
					let top = doc.offsetTop;
					let win_top = window.innerHeight + window.pageYOffset;
					if (win_top > top && doc.classList.value.indexOf(arr[i].css) < 0) {
						doc.classList.add(arr[i].css);
					}
				}
			}
		},
		getwuzixinxiCount() {
			this.$http({
				url: 'wuzixinxi/count',
				method: 'get'
			}).then(({ data }) => {
				if (data && data.code == 0) {
					this.wuzixinxiCount = data.data;
				}
			});
		},
		wuzixinxiChart1() {
			this.$nextTick(() => {
				var wuzixinxiChart1 = echarts.init(document.getElementById('wuzixinxiChart1'), 'macarons');
				this.$http({
					url: 'wuzixinxi/value/wuzimingcheng/shuliang',
					method: 'get'
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data;
						let xAxis = [];
						let yAxis = [];
						for (let i = 0; i < res.length; i++) {
							if (this.boardBase && i == this.boardBase.barNum) {
								break;
							}
							xAxis.push(res[i].wuzimingcheng);
							yAxis.push(parseFloat(res[i].total));
						}
						var option = {
							backgroundColor: 'transparent',
							color: ['#02A79C', '#91cc75', '#fac858', '#ee6666', '#73c0de', '#3ba272', '#fc8452', '#9a60b4', '#ea7ccc'],
							title: { text: '库存统计', left: 'center', textStyle: { fontSize: 14, fontWeight: 600 } },
							tooltip: { trigger: 'item', formatter: '{b} : {c}' },
							grid: { left: '3%', right: '4%', bottom: '3%', top: '15%', containLabel: true },
							xAxis: { type: 'category', data: xAxis, axisLabel: { fontSize: 12 } },
							yAxis: { type: 'value', axisLabel: { fontSize: 12 } },
							series: [{ data: yAxis, type: 'bar' }]
						};
						wuzixinxiChart1.setOption(option);
						window.onresize = function() {
							wuzixinxiChart1.resize();
						};
					}
				});
			});
		},
		getcaigoudingdanCount() {
			this.$http({
				url: 'caigoudingdan/count',
				method: 'get'
			}).then(({ data }) => {
				if (data && data.code == 0) {
					this.caigoudingdanCount = data.data;
				}
			});
		},
		caigoudingdanChart1() {
			this.$nextTick(() => {
				var caigoudingdanChart1 = echarts.init(document.getElementById('caigoudingdanChart1'), 'macarons');
				this.$http({
					url: 'caigoudingdan/value/wuzimingcheng/dingdanshuliang',
					method: 'get'
				}).then(({ data }) => {
					if (data && data.code === 0) {
						let res = data.data;
						let xAxis = [];
						let yAxis = [];
						for (let i = 0; i < res.length; i++) {
							if (this.boardBase && i == this.boardBase.barNum) {
								break;
							}
							xAxis.push(res[i].wuzimingcheng);
							yAxis.push(parseFloat(res[i].total));
						}
						var option = {
							backgroundColor: 'transparent',
							color: ['#02A79C', '#91cc75', '#fac858', '#ee6666', '#73c0de', '#3ba272', '#fc8452', '#9a60b4', '#ea7ccc'],
							title: { text: '订单数量统计', left: 'center', textStyle: { fontSize: 14, fontWeight: 600 } },
							tooltip: { trigger: 'item', formatter: '{b} : {c}' },
							grid: { left: '3%', right: '4%', bottom: '3%', top: '15%', containLabel: true },
							xAxis: { type: 'value', axisLabel: { fontSize: 12 } },
							yAxis: { type: 'category', data: xAxis, axisLabel: { fontSize: 12 } },
							series: [{ data: yAxis, type: 'bar' }]
						};
						caigoudingdanChart1.setOption(option);
						window.onresize = function() {
							caigoudingdanChart1.resize();
						};
					}
				});
			});
		},
		preHttp(str) {
			return str && str.substr(0, 4) == 'http';
		},
		preHttp2(str) {
			return str && str.split(',w').length > 1;
		},
		getNewsList() {
			let data = {
				page: 1,
				limit: 6,
				sort: 'addtime',
				order: 'desc'
			};
			this.$http.get('news/list', { params: data }).then(res => {
				if (res.data.code == 0) {
					this.newsList = res.data.data.list;
				}
			});
		},
		getList() {
			let autoSortUrl = '';
			let data = {};
		},
		toDetail(path, item) {
			this.$router.push({ path: '/index/' + path, query: { id: item.id } });
		},
		moreBtn(path) {
			this.$router.push({ path: '/index/' + path });
		}
	}
};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.home-preview {
		margin: 10px auto;
		flex-direction: column;
		display: flex;
		width: 100%;
		.statis-box {
			padding: 30px 16%;
			margin: 0;
			background: #fff;
			display: flex;
			width: 100%;
			justify-content: center;
			align-items: center;
			height: 120px;
			.statis1 {
				border: 0px solid #ccc;
				border-radius: 10px;
				padding: 10px;
				margin: 0 10px;
				background: #fff;
				display: flex;
				width: 220px;
				align-items: center;
				transition: 0.3s;
				.left {
					border-radius: 15px ;
					background: #02A79C;
					display: flex;
					width: 50px;
					justify-content: center;
					align-items: center;
					height: 50px;
					order: 2;
					.iconfont {
						color: #fff;
						font-size: 40px;
						order: 1;
					}
				}
				.right {
					flex-direction: column;
					display: flex;
					width: 160px;
					justify-content: center;
					align-items: center;
					order: 1;
					.num {
						margin: 5px 0;
						color: #333;
						font-weight: bold;
						font-size: 30px;
						line-height: 24px;
						height: 24px;
					}
					.name {
						margin: 5px 0;
						color: #666;
						font-size: 15px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
			.statis2 {
				border: 0px solid #ccc;
				border-radius: 10px;
				padding: 10px;
				margin: 0 10px;
				background: #fff;
				display: flex;
				width: 220px;
				align-items: center;
				transition: 0.3s;
				.left {
					border-radius: 15px ;
					background: #02A79C;
					display: flex;
					width: 50px;
					justify-content: center;
					align-items: center;
					height: 50px;
					order: 2;
					.iconfont {
						color: #fff;
						font-size: 40px;
						order: 1;
					}
				}
				.right {
					flex-direction: column;
					display: flex;
					width: 160px;
					justify-content: center;
					align-items: center;
					.num {
						margin: 5px 0;
						color: #333;
						font-weight: bold;
						font-size: 30px;
						line-height: 24px;
						height: 24px;
					}
					.name {
						margin: 5px 0;
						color: #666;
						font-size: 15px;
						line-height: 24px;
						height: 24px;
					}
				}
			}
		}
		.type2 {
			padding: 30px 16%;
			margin: 0;
			background: #E6E6E6;
			display: flex;
			width: 100%;
			justify-content: space-between;
			flex-wrap: wrap;
			height: auto;
			.echarts1 {
				border: 0px solid #ccc;
				border-radius: 10px;
				padding: 20px;
				margin: 0;
				background: rgba(255,255,255,1);
				width: calc(50% - 10px);
				transition: 0.3s;
				height: 396px;
			}
			.echarts2 {
				border: 0px solid #ccc;
				border-radius: 10px;
				padding: 20px;
				margin: 0;
				background: rgba(255,255,255,1);
				width: calc(50% - 10px);
				transition: 0.3s;
				height: 396px;
			}
		}
		.news {
			padding: 30px 16%;
			margin: 0;
			background: #fff;
			width: 100%;
			border-color: #C4C4C4;
			border-width: 0 0 1px;
			position: relative;
			border-style: solid;
			order: 5;
			.news_title_box {
				padding: 0 0 0 40px;
				margin: 0;
				background: url(http://codegen.caihongy.cn/20250121/fd7c2d7b9f634bbebcb0a397964345cf.png) center center/100% 100%;
				display: flex;
				width: 400px;
				line-height: 1;
				flex-wrap: wrap;
				text-align: left;
				.news_title {
					color: #000;
					font-weight: bold;
					width: 100%;
					font-size: 24px;
					order: 1;
				}
				.news_subhead {
					margin: 0 0 5px;
					color: #AD8D58;
					font-weight: bold;
					width: 100%;
					font-size: 16px;
					line-height: 1.5;
					text-align: left;
				}
			}
			.index-pv1 .animation-box:hover {
				transform: rotate(0deg) scale(1) skew(0deg, 0deg) translate3d(0px, 10px, 0px);
				-webkit-perspective: 1000px;
				background: #2C3657;
				perspective: 1000px;
				transition: 0.3s;
				z-index: 1;
			}
			.index-pv1 .animation-box img:hover {
				transform: rotate(0deg) scale(1.1) skew(0deg, 0deg) translate3d(0px, 0px, 0px);
				-webkit-perspective: 1000px;
				perspective: 1000px;
				transition: 0.3s;
			}
			.list5 {
				padding: 50px 0;
				background: #fff;
				width: 100%;
				height: auto;
				.list-item {
					margin: 0 0 20px;
					background: #CCA05F;
					display: flex;
					width: 100%;
					align-items: center;
					height: 270px;
					img {
						object-fit: cover;
						width: 480px;
						float: left;
						height: 100%;
					}
					.infoBox {
						padding: 10px;
						background: none;
						display: flex;
						width: calc(100% - 480px);
						flex-wrap: wrap;
						height: auto;
						.name {
							padding: 0 10px;
							overflow: hidden;
							color: #fff;
							white-space: nowrap;
							font-weight: bold;
							width: 100%;
							font-size: 16px;
							line-height: 32px;
							text-overflow: ellipsis;
						}
						.desc {
							padding: 10px;
							overflow: hidden;
							color: #fff;
							white-space: nowrap;
							width: 100%;
							font-size: 14px;
							line-height: 32px;
							text-overflow: ellipsis;
						}
						.time_item {
							padding: 0 10px;
							order: 5;
							.icon {
								margin: 0 5px 0 0;
								color: #788DD0;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #788DD0;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.publisher_item {
							padding: 0 10px;
							order: 4;
							.icon {
								margin: 0 5px 0 0;
								color: #9BD5DE;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #9BD5DE;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.like_item {
							padding: 0 10px;
							order: 1;
							.icon {
								margin: 0 5px 0 0;
								color: #FFC5F5;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #FFC5F5;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.collect_item {
							padding: 0 10px;
							order: 2;
							.icon {
								margin: 0 5px 0 0;
								color: #F2DA67;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #F2DA67;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.view_item {
							padding: 0 10px;
							order: 3;
							.icon {
								margin: 0 5px 0 0;
								color: #A5BCD8;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #A5BCD8;
								font-size: 14px;
								line-height: 25px;
							}
						}
					}
				}
				.list-body {
					background: #fff;
					display: flex;
					width: 100%;
					justify-content: space-between;
					flex-wrap: wrap;
					height: auto;
					.list-item1 {
						padding: 10px;
						background: #CCA05F;
						display: flex;
						width: 32%;
						position: relative;
						flex-wrap: wrap;
						height: auto;
						.name {
							padding: 0 10px;
							overflow: hidden;
							color: #fff;
							white-space: nowrap;
							font-weight: bold;
							width: 100%;
							font-size: 16px;
							line-height: 32px;
							text-overflow: ellipsis;
						}
						.desc {
							padding: 10px;
							overflow: hidden;
							color: #fff;
							white-space: nowrap;
							width: 100%;
							font-size: 14px;
							line-height: 32px;
							text-overflow: ellipsis;
						}
						.time_item {
							padding: 0 10px;
							order: 5;
							.icon {
								margin: 0 5px 0 0;
								color: #788DD0;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #788DD0;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.publisher_item {
							padding: 0 10px;
							order: 4;
							.icon {
								margin: 0 5px 0 0;
								color: #9BD5DE;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #9BD5DE;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.like_item {
							padding: 0 10px;
							width: 30%;
							order: 1;
							.icon {
								margin: 0 5px 0 0;
								color: #FFC5F5;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #FFC5F5;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.collect_item {
							padding: 0 10px;
							width: 30%;
							order: 2;
							.icon {
								margin: 0 5px 0 0;
								color: #F2DA67;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #F2DA67;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.view_item {
							padding: 0 10px;
							width: 30%;
							order: 3;
							.icon {
								margin: 0 5px 0 0;
								color: #A5BCD8;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #A5BCD8;
								font-size: 14px;
								line-height: 25px;
							}
						}
					}
					.list-item2 {
						padding: 10px;
						background: #CCA05F;
						display: flex;
						width: 32%;
						position: relative;
						flex-wrap: wrap;
						height: auto;
						.name {
							padding: 0 10px;
							overflow: hidden;
							color: #fff;
							white-space: nowrap;
							font-weight: bold;
							width: 100%;
							font-size: 16px;
							line-height: 32px;
							text-overflow: ellipsis;
						}
						.desc {
							padding: 10px;
							overflow: hidden;
							color: #fff;
							white-space: nowrap;
							width: 100%;
							font-size: 14px;
							line-height: 32px;
							text-overflow: ellipsis;
						}
						.time_item {
							padding: 0 10px;
							order: 5;
							.icon {
								margin: 0 5px 0 0;
								color: #788DD0;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #788DD0;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.publisher_item {
							padding: 0 10px;
							order: 4;
							.icon {
								margin: 0 5px 0 0;
								color: #9BD5DE;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #9BD5DE;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.like_item {
							padding: 0 10px;
							width: 30%;
							order: 1;
							.icon {
								margin: 0 5px 0 0;
								color: #FFC5F5;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #FFC5F5;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.collect_item {
							padding: 0 10px;
							width: 30%;
							order: 2;
							.icon {
								margin: 0 5px 0 0;
								color: #F2DA67;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #F2DA67;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.view_item {
							padding: 0 10px;
							width: 30%;
							order: 3;
							.icon {
								margin: 0 5px 0 0;
								color: #A5BCD8;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #A5BCD8;
								font-size: 14px;
								line-height: 25px;
							}
						}
					}
					.list-item3 {
						padding: 10px;
						background: #CCA05F;
						display: flex;
						width: 32%;
						position: relative;
						flex-wrap: wrap;
						height: auto;
						.name {
							padding: 0 10px;
							overflow: hidden;
							color: #fff;
							white-space: nowrap;
							font-weight: bold;
							width: 100%;
							font-size: 16px;
							line-height: 32px;
							text-overflow: ellipsis;
						}
						.desc {
							padding: 10px;
							overflow: hidden;
							color: #fff;
							white-space: nowrap;
							width: 100%;
							font-size: 14px;
							line-height: 32px;
							text-overflow: ellipsis;
						}
						.time_item {
							padding: 0 10px;
							order: 5;
							.icon {
								margin: 0 5px 0 0;
								color: #788DD0;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #788DD0;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.publisher_item {
							padding: 0 10px;
							order: 4;
							.icon {
								margin: 0 5px 0 0;
								color: #9BD5DE;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #9BD5DE;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.like_item {
							padding: 0 10px;
							width: 30%;
							order: 1;
							.icon {
								margin: 0 5px 0 0;
								color: #FFC5F5;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #FFC5F5;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.collect_item {
							padding: 0 10px;
							width: 30%;
							order: 2;
							.icon {
								margin: 0 5px 0 0;
								color: #F2DA67;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #F2DA67;
								font-size: 14px;
								line-height: 25px;
							}
						}
						.view_item {
							padding: 0 10px;
							width: 30%;
							order: 3;
							.icon {
								margin: 0 5px 0 0;
								color: #A5BCD8;
								font-size: 14px;
								line-height: 25px;
							}
							.label {
								color: #666;
								display: none;
								font-size: 12px;
								line-height: 1.5;
							}
							.text {
								color: #A5BCD8;
								font-size: 14px;
								line-height: 25px;
							}
						}
					}
				}
			}
			.moreBtn {
				border: 0;
				margin: 10px auto;
				top: 20px;
				background: url(http://codegen.caihongy.cn/20250121/5944d798f2cb4e689b7839b8dfd1f945.png) bottom left/100% no-repeat;
				display: block;
				width: 150px;
				line-height: 50px;
				position: absolute;
				right: 16%;
				text-align: center;
				.text {
					color: #000;
					font-weight: bold;
					font-size: 14px;
				}
				.icon {
					color: #f5f5f5;
					display: none;
					font-size: 12px;
				}
			}
		}
	}
</style>
