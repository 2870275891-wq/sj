<template>
	<div class="add-update-preview">
		<el-form
			class="add-update-form"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="100px"
			>
			<el-form-item class="add-item" label="物资名称" prop="wuzimingcheng">
				<el-input v-model="ruleForm.wuzimingcheng" 
					placeholder="物资名称" clearable :disabled=" false  ||ro.wuzimingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="物资图片" v-if="type!='cross' || (type=='cross' && !ro.wuzitupian)" prop="wuzitupian">
				<file-upload
					tip="点击上传物资图片"
					action="file/upload"
					:limit="3"
					:multiple="true"
					:fileUrls="ruleForm.wuzitupian?ruleForm.wuzitupian:''"
					@change="wuzitupianUploadChange"
					></file-upload>
			</el-form-item>
			<el-form-item class="add-item" v-else label="物资图片" prop="wuzitupian">
				<img v-if="ruleForm.wuzitupian.substring(0,4)=='http'" class="upload-img" v-bind:key="index" :src="ruleForm.wuzitupian.split(',')[0]">
				<img v-else class="upload-img" v-bind:key="index" v-for="(item,index) in ruleForm.wuzitupian.split(',')" :src="baseUrl+item">
			</el-form-item>
			<el-form-item class="add-item" label="物资分类" prop="wuzifenlei">
				<el-input v-model="ruleForm.wuzifenlei" 
					placeholder="物资分类" clearable :disabled=" false  ||ro.wuzifenlei"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="订单数量" prop="dingdanshuliang">
				<el-input v-model.number="ruleForm.dingdanshuliang" 
					placeholder="订单数量" clearable :disabled=" false  ||ro.dingdanshuliang"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="订单状态" prop="dingdanzhuangtai">
				<el-input v-model="ruleForm.dingdanzhuangtai" 
					placeholder="订单状态" clearable :disabled="true"></el-input>
			</el-form-item>
			<el-form-item class="add-item"  label="优先级" prop="youxianji">
				<el-select v-model="ruleForm.youxianji" placeholder="请选择优先级" :disabled=" false  ||ro.youxianji" >
					<el-option
						v-for="(item,index) in youxianjiOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="订单时间" prop="dingdanshijian">
				<el-date-picker
					:disabled=" false  ||ro.dingdanshijian"
					value-format="yyyy-MM-dd HH:mm:ss"
					v-model="ruleForm.dingdanshijian" 
					type="datetime"
					placeholder="订单时间">
				</el-date-picker>
			</el-form-item>
			<el-form-item class="add-item" label="订单附件" prop="dingdanfujian">
				<file-upload
					tip="点击上传订单附件"
					action="file/upload"
					:limit="1"
					:type="3"
					:multiple="true"
					:fileUrls="ruleForm.dingdanfujian?ruleForm.dingdanfujian:''"
					@change="dingdanfujianUploadChange"
					></file-upload>
			</el-form-item>  
			<el-form-item class="add-item" label="经理账号" prop="jinglizhanghao">
				<el-input v-model="ruleForm.jinglizhanghao" 
					placeholder="经理账号" clearable :disabled=" false  ||ro.jinglizhanghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="经理姓名" prop="jinglixingming">
				<el-input v-model="ruleForm.jinglixingming" 
					placeholder="经理姓名" clearable :disabled=" false  ||ro.jinglixingming"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="账号" prop="zhanghao">
				<el-input v-model="ruleForm.zhanghao" 
					placeholder="账号" clearable :disabled=" false  ||ro.zhanghao"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="姓名" prop="xingming">
				<el-input v-model="ruleForm.xingming" 
					placeholder="姓名" clearable :disabled=" false  ||ro.xingming"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="供应商账号" prop="gongyingshangzhanghao">
				<el-select  @change="gongyingshangzhanghaoChange" v-model="ruleForm.gongyingshangzhanghao" placeholder="请选择供应商账号">
					<el-option
						v-for="(item,index) in gongyingshangzhanghaoOptions"
						:key="index"
						:label="item"
						:value="item">
					</el-option>
				</el-select>
			</el-form-item>
			<el-form-item class="add-item" label="供应商名称" prop="gongyingshangmingcheng">
				<el-input v-model="ruleForm.gongyingshangmingcheng" 
					placeholder="供应商名称" clearable :disabled=" false  ||ro.gongyingshangmingcheng"></el-input>
			</el-form-item>
			<el-form-item class="add-item" label="订单详情" prop="dingdanxiangqing">
				<editor 
					v-model="ruleForm.dingdanxiangqing" 
					class="editor" 
					action="file/upload">
				</editor>
			</el-form-item>

			<el-form-item class="add-btn-item">
				<el-button class="submitBtn"  type="primary" @click="onSubmit">
					<span class="icon iconfont icon-kaitongfuwu"></span>
					<span class="text">提交</span>
				</el-button>
				<el-button class="closeBtn" @click="back()">
					<span class="icon iconfont icon-shanchu1"></span>
					<span class="text">取消</span>
				</el-button>
			</el-form-item>
		</el-form>
	</div>
</template>

<script>
	export default {
		data() {
			return {
				id: '',
				baseUrl: '',
				ro:{
					wuzimingcheng : false,
					wuzitupian : false,
					wuzifenlei : false,
					dingdanshuliang : false,
					dingdanzhuangtai : false,
					youxianji : false,
					dingdanshijian : false,
					dingdanxiangqing : false,
					dingdanfujian : false,
					jinglizhanghao : false,
					jinglixingming : false,
					zhanghao : false,
					xingming : false,
					gongyingshangzhanghao : false,
					gongyingshangmingcheng : false,
				},
				type: '',
				userTableName: localStorage.getItem('UserTableName'),
				ruleForm: {
					wuzimingcheng: '',
					wuzitupian: '',
					wuzifenlei: '',
					dingdanshuliang: '',
					dingdanzhuangtai: '待处理',
					youxianji: '',
					dingdanshijian: '',
					dingdanxiangqing: '',
					dingdanfujian: '',
					jinglizhanghao: '',
					jinglixingming: '',
					zhanghao: '',
					xingming: '',
					gongyingshangzhanghao: '',
					gongyingshangmingcheng: '',
				},
				youxianjiOptions: [],
				gongyingshangzhanghaoOptions: [],


				rules: {
					wuzimingcheng: [
					],
					wuzitupian: [
					],
					wuzifenlei: [
					],
					dingdanshuliang: [
						{ validator: this.$validate.isIntNumer, trigger: 'blur' },
					],
					dingdanzhuangtai: [
					],
					youxianji: [
					],
					dingdanshijian: [
					],
					dingdanxiangqing: [
					],
					dingdanfujian: [
					],
					jinglizhanghao: [
					],
					jinglixingming: [
					],
					zhanghao: [
					],
					xingming: [
					],
					gongyingshangzhanghao: [
					],
					gongyingshangmingcheng: [
					],
				},
				centerType: false,
			};
		},
		computed: {



		},
		components: {
		},
		created() {
			if(this.$route.query.centerType){
				this.centerType = true
			}
			//this.bg();
			let type = this.$route.query.type ? this.$route.query.type : '';
			this.init(type);
			this.baseUrl = this.$config.baseUrl;
		},
		methods: {
			getMakeZero(s) {
				return s < 10 ? '0' + s : s;
			},
			// 下载
			download(file){
				window.open(`${file}`)
			},
			// 初始化
			init(type) {
				this.type = type;
				if(type=='cross'){
					var obj = JSON.parse(localStorage.getItem('crossObj'));
					for (var o in obj){
						if(o=='wuzimingcheng'){
							this.ruleForm.wuzimingcheng = obj[o];
							this.ro.wuzimingcheng = true;
							continue;
						}
						if(o=='wuzitupian'){
							this.ruleForm.wuzitupian = obj[o].split(",")[0];
							this.ro.wuzitupian = true;
							continue;
						}
						if(o=='wuzifenlei'){
							this.ruleForm.wuzifenlei = obj[o];
							this.ro.wuzifenlei = true;
							continue;
						}
						if(o=='dingdanshuliang'){
							this.ruleForm.dingdanshuliang = obj[o];
							this.ro.dingdanshuliang = true;
							continue;
						}
						if(o=='dingdanzhuangtai'){
							this.ruleForm.dingdanzhuangtai = obj[o];
							this.ro.dingdanzhuangtai = true;
							continue;
						}
						if(o=='youxianji'){
							this.ruleForm.youxianji = obj[o];
							this.ro.youxianji = true;
							continue;
						}
						if(o=='dingdanshijian'){
							this.ruleForm.dingdanshijian = obj[o];
							this.ro.dingdanshijian = true;
							continue;
						}
						if(o=='dingdanxiangqing'){
							this.ruleForm.dingdanxiangqing = obj[o];
							this.ro.dingdanxiangqing = true;
							continue;
						}
						if(o=='dingdanfujian'){
							this.ruleForm.dingdanfujian = obj[o];
							this.ro.dingdanfujian = true;
							continue;
						}
						if(o=='jinglizhanghao'){
							this.ruleForm.jinglizhanghao = obj[o];
							this.ro.jinglizhanghao = true;
							continue;
						}
						if(o=='jinglixingming'){
							this.ruleForm.jinglixingming = obj[o];
							this.ro.jinglixingming = true;
							continue;
						}
						if(o=='zhanghao'){
							this.ruleForm.zhanghao = obj[o];
							this.ro.zhanghao = true;
							continue;
						}
						if(o=='xingming'){
							this.ruleForm.xingming = obj[o];
							this.ro.xingming = true;
							continue;
						}
						if(o=='gongyingshangzhanghao'){
							this.ruleForm.gongyingshangzhanghao = obj[o];
							this.ro.gongyingshangzhanghao = true;
							continue;
						}
						if(o=='gongyingshangmingcheng'){
							this.ruleForm.gongyingshangmingcheng = obj[o];
							this.ro.gongyingshangmingcheng = true;
							continue;
						}
					}
				}else if(type=='edit'){
					this.info()
				}
				// 获取用户信息
				this.$http.get(this.userTableName + '/session', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						var json = res.data.data;
					}
				});
				this.youxianjiOptions = "一级,二级,三级".split(',')
				this.$http.get('option/gongyingshang/gongyingshangzhanghao', {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.gongyingshangzhanghaoOptions = res.data.data;
					}
				});

				if (localStorage.getItem('raffleType') && localStorage.getItem('raffleType') != null) {
					localStorage.removeItem('raffleType')
					setTimeout(() => {
						this.onSubmit()
					}, 300)
				}
			},
			// 下二随
			gongyingshangzhanghaoChange () {
				this.$http.get('follow/gongyingshang/gongyingshangzhanghao?columnValue=' + this.ruleForm.gongyingshangzhanghao, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						if(res.data.data.gongyingshangmingcheng){
							this.ruleForm.gongyingshangmingcheng = res.data.data.gongyingshangmingcheng
						}
					}
				});
			},

			// 多级联动参数
			// 多级联动参数
			info() {
				this.$http.get(`caigoudingdan/detail/${this.$route.query.id}`, {emulateJSON: true}).then(res => {
					if (res.data.code == 0) {
						this.ruleForm = res.data.data;
					}
				});
			},
			// 提交
			async onSubmit() {
				await this.$refs["ruleForm"].validate(async valid => {
					if(valid) {
						if(this.type=='cross'){
							var statusColumnName = localStorage.getItem('statusColumnName');
							var statusColumnValue = localStorage.getItem('statusColumnValue');
							if(statusColumnName && statusColumnName!='') {
								var obj = JSON.parse(localStorage.getItem('crossObj'));
								if(!statusColumnName.startsWith("[")) {
									for (var o in obj){
										if(o==statusColumnName){
											obj[o] = statusColumnValue;
										}
									}
									var table = localStorage.getItem('crossTable');
									await this.$http.post(table+'/update', obj).then(res => {});
								}
							}
						}


						await this.$http.post(`caigoudingdan/${this.ruleForm.id?'update':this.centerType?'save':'add'}`, this.ruleForm).then(async res => {
							if (res.data.code == 0) {
								this.$message({
									message: '操作成功',
									type: 'success',
									duration: 1500,
									onClose: () => {
										this.$router.go(-1);
										
									}
								});
							} else {
								this.$message({
									message: res.data.msg,
									type: 'error',
									duration: 1500
								});
							}
						});
					}
				});
			},
			// 获取uuid
			getUUID () {
				return new Date().getTime();
			},
			// 返回
			back() {
				this.$router.go(-1);
			},
			wuzitupianUploadChange(fileUrls) {
				this.ruleForm.wuzitupian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
			dingdanfujianUploadChange(fileUrls) {
				this.ruleForm.dingdanfujian = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
			},
		}
	};
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.add-update-preview {
		padding: 20px 16%;
		margin: 10px auto;
		background: #fff;
		width: 100%;
		position: relative;
		.add-update-form {
			box-shadow: 0px 4px 4px 0px rgba(0, 0, 0, 0.25),0px -4px 4px 0px rgba(0, 0, 0, 0.25);
			padding: 15px 10px;
			width: 100%;
			position: relative;
			.add-item.el-form-item {
				padding: 10px;
				margin: 0 0 10px;
				background: none;
				/deep/ .el-form-item__label {
					padding: 0 10px 0 0;
					color: #2C3657;
					font-weight: 500;
					width: 100px;
					font-size: 14px;
					line-height: 40px;
					text-align: right;
				}
				/deep/ .el-form-item__content {
					margin-left: 100px;
				}
				.el-input {
					width: 70%;
				}
				.el-input /deep/ .el-input__inner {
					border: 1px solid #E8E8E8;
					border-radius: 10px;
					padding: 0 12px;
					box-shadow: 0 0 0px rgba(64, 158, 255, .5);
					outline: none;
					color: #000;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-input /deep/ .el-input__inner[readonly="readonly"] {
					border: 1px solid #E8E8E8;
					cursor: not-allowed;
					border-radius: 10px;
					padding: 0 12px;
					box-shadow: 0 0 0px rgba(85, 85, 127, 0.5);
					outline: none;
					color: #000;
					background: #eee;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input__inner {
					text-align: left;
					border: 1px solid #E8E8E8;
					border-radius: 10px;
					padding: 0 12px;
					box-shadow: 0 0 0px rgba(64, 158, 255, .5);
					outline: none;
					color: #000;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-input-number /deep/ .is-disabled .el-input__inner {
					text-align: left;
					border: 1px solid #E8E8E8;
					cursor: not-allowed;
					border-radius: 10px;
					padding: 0 12px;
					box-shadow: 0 0 0px rgba(85, 85, 127, 0.5);
					outline: none;
					color: #000;
					background: #eee;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-input-number /deep/ .el-input-number__decrease {
					display: none;
				}
				.el-input-number /deep/ .el-input-number__increase {
					display: none;
				}
				.el-select {
					width: 70%;
				}
				.el-select /deep/ .el-input__inner {
					border: 1px solid #E8E8E8;
					border-radius: 10px;
					padding: 0 10px;
					box-shadow: 0 0 0px rgba(64, 158, 255, .5);
					outline: none;
					color: #000;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-select /deep/ .is-disabled .el-input__inner {
					border: 1px solid #E8E8E8;
					cursor: not-allowed;
					border-radius: 10px;
					padding: 0 10px;
					box-shadow: 0 0 0px rgba(85, 85, 127, 0.5);
					outline: none;
					color: #000;
					background: #eee;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-date-editor {
					width: 70%;
				}
				.el-date-editor /deep/ .el-input__inner {
					border: 1px solid #E8E8E8;
					border-radius: 10px;
					padding: 0 10px 0 30px;
					box-shadow: 0 0 0px rgba(64, 158, 255, .5);
					outline: none;
					color: #000;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				.el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
					border: 1px solid #E8E8E8;
					cursor: not-allowed;
					border-radius: 10px;
					padding: 0 10px 0 30px;
					box-shadow: 0 0 0px rgba(85, 85, 127, 0.5);
					outline: none;
					color: #000;
					background: #eee;
					width: 100%;
					font-size: 14px;
					height: 40px;
				}
				/deep/ .el-upload--picture-card {
					background: transparent;
					border: 0;
					border-radius: 0;
					width: auto;
					height: auto;
					line-height: initial;
					vertical-align: middle;
				}
				/deep/ .upload .upload-img {
					border: 1px dashed #CCA05F;
					cursor: pointer;
					border-radius: 6px;
					color: #CCA05F;
					width: 100px;
					font-size: 32px;
					line-height: 100px;
					text-align: center;
					height: 100px;
				}
				/deep/ .el-upload-list .el-upload-list__item {
					border: 1px dashed #CCA05F;
					cursor: pointer;
					border-radius: 6px;
					color: #CCA05F;
					width: 100px;
					font-size: 32px;
					line-height: 100px;
					text-align: center;
					height: 100px;
					font-size: 14px;
					line-height: 1.8;
				}
				/deep/ .el-upload .el-icon-plus {
					border: 1px dashed #CCA05F;
					cursor: pointer;
					border-radius: 6px;
					color: #CCA05F;
					width: 100px;
					font-size: 32px;
					line-height: 100px;
					text-align: center;
					height: 100px;
				}
				/deep/ .el-upload__tip {
					color: #CCA05F;
				}
				.el-textarea /deep/ .el-textarea__inner {
					border: 1px solid #E8E8E8;
					border-radius: 10px;
					padding: 12px;
					box-shadow: 0 0 0px rgba(64, 158, 255, .5);
					outline: none;
					color: #000;
					width: 70%;
					font-size: 14px;
					height: 120px;
				}
				.el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
					border: 1px solid #E8E8E8;
					cursor: not-allowed;
					border-radius: 10px;
					padding: 12px;
					box-shadow: 0 0 0px rgba(85, 85, 127, 0.5);
					outline: none;
					color: #000;
					background: #eee;
					width: 70%;
					font-size: 14px;
					height: 120px;
				}
				/deep/ .el-input__inner::placeholder {
					color: #E0CFB5;
					font-size: 14px;
				}
				/deep/ textarea::placeholder {
					color: #E0CFB5;
					font-size: 14px;
				}
				.editor {
					background-color: #fff;
					border-radius: 0;
					padding: 0;
					box-shadow: 0 0 0px rgba(75,223,201,.5);
					margin: 0;
					width: 100%;
					border-color: #ccc;
					border-width: 0;
					border-style: solid;
					height: auto;
				}
				.upload-img {
					width: 100px;
					height: 100px;
				}
				.viewBtn {
					border: 0;
					cursor: pointer;
					padding: 0 10px;
					margin: 0;
					color: #fff;
					display: inline-block;
					font-size: 14px;
					line-height: 30px;
					border-radius: 0;
					outline: none;
					background: #CCA05F;
					width: auto;
					height: 30px;
				}
				.viewBtn:hover {
					opacity: 0.7;
				}
				.unviewBtn {
					border: 0;
					cursor: not-allowed;
					padding: 0 10px;
					margin: 0;
					color: #fff;
					display: inline-block;
					font-size: 14px;
					line-height: 30px;
					border-radius: 0;
					outline: none;
					background: #2C3657;
					width: auto;
					height: 30px;
				}
				.unviewBtn:hover {
					color: #fff;
					background: #2C3657;
				}
			}
			.add-btn-item {
				padding: 0;
				margin: 0;
				.submitBtn {
					border: 0;
					cursor: pointer;
					border-radius: 0;
					padding: 0 35px;
					margin: 0 20px 0 0;
					outline: none;
					background: #CCA05F;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
					.icon {
						color: rgba(255, 255, 255, 1);
						display: none;
					}
					.text {
						color: rgba(255, 255, 255, 1);
					}
				}
				.submitBtn:hover {
					opacity: 0.7;
					.icon {
						color: #fff;
					}
					.text {
						color: #fff;
					}
				}
				.closeBtn {
					border: 0px solid rgba(64, 158, 255, 1);
					cursor: pointer;
					border-radius: 0;
					padding: 0 35px;
					margin: 0 20px 0 0;
					outline: none;
					background: #E8E8E8;
					display: inline-block;
					width: auto;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
					.icon {
						color: #6E6E6E;
						display: none;
					}
					.text {
						color: #6E6E6E;
					}
				}
				.closeBtn:hover {
					opacity: 0.7;
					.icon {
						color: #6E6E6E;
					}
					.text {
						color: #6E6E6E;
					}
				}
			}
		}
	}
	.el-date-editor.el-input {
		width: auto;
	}
</style>
