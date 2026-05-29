<template>
	<div class="addEdit-block">
		<el-form
			class="add-update-preview"
			ref="ruleForm"
			:model="ruleForm"
			:rules="rules"
			label-width="180px"
		>
			<template >
				<el-form-item class="input" v-if="type!='info'"  label="物资名称" prop="wuzimingcheng" >
					<el-input v-model="ruleForm.wuzimingcheng" placeholder="物资名称" clearable  :readonly="ro.wuzimingcheng"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="物资名称" prop="wuzimingcheng" >
					<el-input v-model="ruleForm.wuzimingcheng" placeholder="物资名称" readonly></el-input>
				</el-form-item>
				<el-form-item class="upload" v-if="type!='info' && !ro.wuzitupian" label="物资图片" prop="wuzitupian" >
					<file-upload
						tip="点击上传物资图片"
						action="file/upload"
						:limit="3"
						:multiple="true"
						:fileUrls="ruleForm.wuzitupian?ruleForm.wuzitupian:''"
						@change="wuzitupianUploadChange"
					></file-upload>
				</el-form-item>
				<el-form-item class="upload" v-else-if="ruleForm.wuzitupian" label="物资图片" prop="wuzitupian" >
					<img v-if="ruleForm.wuzitupian.substring(0,4)=='http'&&ruleForm.wuzitupian.split(',w').length>1" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.wuzitupian" width="100" height="100">
					<img v-else-if="ruleForm.wuzitupian.substring(0,4)=='http'" class="upload-img" style="margin-right:20px;" v-bind:key="index" :src="ruleForm.wuzitupian.split(',')[0]" width="100" height="100">
					<img v-else class="upload-img" style="margin-right:20px;" v-bind:key="index" v-for="(item,index) in ruleForm.wuzitupian.split(',')" :src="$base.url+item" width="100" height="100">
				</el-form-item>
				<el-form-item class="select" v-if="type!='info'"  label="物资分类" prop="wuzifenlei" >
					<el-select :disabled="ro.wuzifenlei" v-model="ruleForm.wuzifenlei" placeholder="请选择物资分类" >
						<el-option
							v-for="(item,index) in wuzifenleiOptions"
							v-bind:key="index"
							:label="item"
							:value="item">
						</el-option>
					</el-select>
				</el-form-item>
				<el-form-item v-else class="input" label="物资分类" prop="wuzifenlei" >
					<el-input v-model="ruleForm.wuzifenlei"
						placeholder="物资分类" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="规格" prop="guige" >
					<el-input v-model="ruleForm.guige" placeholder="规格" clearable  :readonly="ro.guige"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="规格" prop="guige" >
					<el-input v-model="ruleForm.guige" placeholder="规格" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="数量" prop="shuliang" >
					<el-input v-model.number="ruleForm.shuliang" placeholder="数量" clearable  :readonly="ro.shuliang"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="数量" prop="shuliang" >
					<el-input v-model="ruleForm.shuliang" placeholder="数量" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="库存位置" prop="kucunweizhi" >
					<el-input v-model="ruleForm.kucunweizhi" placeholder="库存位置" clearable  :readonly="ro.kucunweizhi"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="库存位置" prop="kucunweizhi" >
					<el-input v-model="ruleForm.kucunweizhi" placeholder="库存位置" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="经理账号" prop="jinglizhanghao" >
					<el-input v-model="ruleForm.jinglizhanghao" placeholder="经理账号" clearable  :readonly="ro.jinglizhanghao"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="经理账号" prop="jinglizhanghao" >
					<el-input v-model="ruleForm.jinglizhanghao" placeholder="经理账号" readonly></el-input>
				</el-form-item>
				<el-form-item class="input" v-if="type!='info'"  label="经理姓名" prop="jinglixingming" >
					<el-input v-model="ruleForm.jinglixingming" placeholder="经理姓名" clearable  :readonly="ro.jinglixingming"></el-input>
				</el-form-item>
				<el-form-item v-else class="input" label="经理姓名" prop="jinglixingming" >
					<el-input v-model="ruleForm.jinglixingming" placeholder="经理姓名" readonly></el-input>
				</el-form-item>
			</template>
			<el-form-item v-if="type!='info'"  label="物资详情" prop="wuzixiangqing" >
				<editor 
					style="min-width: 200px; max-width: 600px;"
					v-model="ruleForm.wuzixiangqing" 
					class="editor" 
					action="file/upload">
				</editor>
			</el-form-item>
			<el-form-item v-else-if="ruleForm.wuzixiangqing" label="物资详情" prop="wuzixiangqing" >
				<span class="text ql-snow ql-editor" v-html="ruleForm.wuzixiangqing"></span>
			</el-form-item>
			<el-form-item class="btn">
				<el-button class="btn3"  v-if="type!='info'" type="success" @click="onSubmit">
					<span class="icon iconfont icon-xihuan"></span>
					提交
				</el-button>
				<el-button class="btn4" v-if="type!='info'" type="success" @click="back()">
					<span class="icon iconfont icon-xihuan"></span>
					取消
				</el-button>
				<el-button class="btn5" v-if="type=='info'" type="success" @click="back()">
					<span class="icon iconfont icon-xihuan"></span>
					返回
				</el-button>
			</el-form-item>
		</el-form>
    

	</div>
</template>
<script>
	import { 
		isIntNumer,
	} from "@/utils/validate";
	export default {
		data() {
			var validateIntNumber = (rule, value, callback) => {
				if(!value){
					callback();
				} else if (!isIntNumer(value)) {
					callback(new Error("请输入整数"));
				} else {
					callback();
				}
			};
			return {
				id: '',
				type: '',
			
			
				ro:{
					wuzimingcheng : false,
					wuzitupian : false,
					wuzifenlei : false,
					guige : false,
					shuliang : false,
					kucunweizhi : false,
					wuzixiangqing : false,
					jinglizhanghao : false,
					jinglixingming : false,
				},
			
				ruleForm: {
					wuzimingcheng: '',
					wuzitupian: '',
					wuzifenlei: '',
					guige: '',
					shuliang: '',
					kucunweizhi: '',
					wuzixiangqing: '',
					jinglizhanghao: '',
					jinglixingming: '',
				},
				wuzifenleiOptions: [],

				rules: {
					wuzimingcheng: [
					],
					wuzitupian: [
					],
					wuzifenlei: [
					],
					guige: [
					],
					shuliang: [
						{ validator: validateIntNumber, trigger: 'blur' },
					],
					kucunweizhi: [
					],
					wuzixiangqing: [
					],
					jinglizhanghao: [
					],
					jinglixingming: [
					],
				},
			};
		},
		props: ["parent"],
		computed: {



		},
		components: {
		},
		created() {
		},
		methods: {
			// 下载
			download(file){
				window.open(`${file}`)
			},
			// 初始化
			init(id,type) {
				if (id) {
					this.id = id;
					this.type = type;
				}
				if(this.type=='info'||this.type=='else'||this.type=='msg'){
					this.info(id);
				}else if(this.type=='logistics'){
					for(let x in this.ro) {
						this.ro[x] = true
					}
					this.logistics=false;
					this.info(id);
				}else if(this.type=='cross'){
					var obj = this.$storage.getObj('crossObj');
					for (var o in obj){
						if(o=='wuzimingcheng'){
							this.ruleForm.wuzimingcheng = obj[o];
							this.ro.wuzimingcheng = true;
							continue;
						}
						if(o=='wuzitupian'){
							this.ruleForm.wuzitupian = obj[o];
							this.ro.wuzitupian = true;
							continue;
						}
						if(o=='wuzifenlei'){
							this.ruleForm.wuzifenlei = obj[o];
							this.ro.wuzifenlei = true;
							continue;
						}
						if(o=='guige'){
							this.ruleForm.guige = obj[o];
							this.ro.guige = true;
							continue;
						}
						if(o=='shuliang'){
							this.ruleForm.shuliang = obj[o];
							this.ro.shuliang = true;
							continue;
						}
						if(o=='kucunweizhi'){
							this.ruleForm.kucunweizhi = obj[o];
							this.ro.kucunweizhi = true;
							continue;
						}
						if(o=='wuzixiangqing'){
							this.ruleForm.wuzixiangqing = obj[o];
							this.ro.wuzixiangqing = true;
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
					}
				}
				// 获取用户信息
				this.$http({
					url: `${this.$storage.get('sessionTable')}/session`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						var json = data.data;
						if(((json.jinglizhanghao!=''&&json.jinglizhanghao) || json.jinglizhanghao==0) && this.$storage.get("role")!="管理员"){
							this.ruleForm.jinglizhanghao = json.jinglizhanghao
							this.ro.jinglizhanghao = true;
						}
						if(((json.jinglixingming!=''&&json.jinglixingming) || json.jinglixingming==0) && this.$storage.get("role")!="管理员"){
							this.ruleForm.jinglixingming = json.jinglixingming
							this.ro.jinglixingming = true;
						}
					} else {
						this.$message.error(data.msg);
					}
				});
				this.$http({
					url: `option/wuzifenlei/wuzifenlei`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.wuzifenleiOptions = data.data;
					} else {
						this.$message.error(data.msg);
					}
				});
			
			},
			// 多级联动参数

			info(id) {
				this.$http({
					url: `wuzixinxi/info/${id}`,
					method: "get"
				}).then(({ data }) => {
					if (data && data.code === 0) {
						this.ruleForm = data.data;
						//解决前台上传图片后台不显示的问题
						let reg=new RegExp('../../../upload','g')//g代表全部
						this.ruleForm.wuzixiangqing = this.ruleForm.wuzixiangqing.replace(reg,'../../../caigouliuchengguanli/upload');
					} else {
						this.$message.error(data.msg);
					}
				});
			},

			// 提交
			async onSubmit() {
					if(this.ruleForm.wuzitupian!=null) {
						this.ruleForm.wuzitupian = this.ruleForm.wuzitupian.replace(new RegExp(this.$base.url,"g"),"");
					}
					var objcross = this.$storage.getObj('crossObj');
					await this.$refs["ruleForm"].validate(async valid => {
						if (valid) {
							if(this.type=='cross'){
								var statusColumnName = this.$storage.get('statusColumnName');
								var statusColumnValue = this.$storage.get('statusColumnValue');
								if(statusColumnName!='') {
									var obj = this.$storage.getObj('crossObj');
									if(statusColumnName && !statusColumnName.startsWith("[")) {
										for (var o in obj){
											if(o==statusColumnName){
												obj[o] = statusColumnValue;
											}
										}
										var table = this.$storage.get('crossTable');
										await this.$http({
											url: `${table}/update`,
											method: "post",
											data: obj
										}).then(({ data }) => {});
									}
								}
							}
							
							await this.$http({
								url: `wuzixinxi/${!this.ruleForm.id ? "save" : "update"}`,
								method: "post",
								data: this.ruleForm
							}).then(async ({ data }) => {
								if (data && data.code === 0) {
									this.$message({
										message: "操作成功",
										type: "success",
										duration: 1500,
										onClose: () => {
											this.parent.showFlag = true;
											this.parent.addOrUpdateFlag = false;
											this.parent.wuzixinxiCrossAddOrUpdateFlag = false;
											this.parent.search();
											this.parent.contentStyleChange();
										}
									});
								} else {
									this.$message.error(data.msg);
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
				this.parent.showFlag = true;
				this.parent.addOrUpdateFlag = false;
				this.parent.wuzixinxiCrossAddOrUpdateFlag = false;
				this.parent.contentStyleChange();
			},
			wuzitupianUploadChange(fileUrls) {
				this.ruleForm.wuzitupian = fileUrls;
			},
		}
	};
</script>
<style lang="scss" scoped>
	.addEdit-block {
		padding: 50px 20px 20px;
		background: none;
	}
	.add-update-preview {
		border: 1px solid #BFBFBF;
		padding: 42px  25% 42px  15%;
		margin: 0 auto;
		background: #fff;
		display: flex;
		flex-wrap: wrap;
	}
	.amap-wrapper {
		width: 100%;
		height: 500px;
	}
	
	.search-box {
		position: absolute;
	}
	
	.el-date-editor.el-input {
		width: auto;
	}
	.add-update-preview /deep/ .el-form-item {
		border: 0px solid #eee;
		padding: 0;
		margin: 0 0 20px!important;
		width: 100%;
	}
	.add-update-preview .el-form-item /deep/ .el-form-item__label {
		border: 0px solid #B1DBE0;
		padding: 0 10px 0 0;
		margin: 0;
		color: #02A79C;
		background: none;
		font-weight: 400;
		width: 180px;
		font-size: 16px;
		line-height: 24px;
		text-align: right;
		height: auto;
	}
	
	.add-update-preview .el-form-item /deep/ .el-form-item__content {
		margin-left: 180px;
	}
	.add-update-preview .el-form-item span.text {
		border: 1px solid #85B3B9;
		cursor: pointer;
		padding: 10px;
		margin: 0 0px 0 0;
		color: #85B3B9;
		font-weight: 400;
		display: block;
		font-size: 14px;
		line-height: 24px;
		border-radius: 0px;
		background: #fff;
		width: 100%;
		text-align: left;
		height: auto;
	}
	
	.add-update-preview .el-input {
		width: 100%;
	}
	.add-update-preview .el-input /deep/ .el-input__inner {
		border-radius: 0px;
		padding: 0 12px;
		margin: 0;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 44px;
	}
	.add-update-preview .el-input /deep/ .el-input__inner[readonly="readonly"] {
		border-radius: 0px;
		padding: 0 12px;
		margin: 0;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 44px;
	}
	.add-update-preview .el-input-number {
		text-align: left;
		width: 100%;
	}
	.add-update-preview .el-input-number /deep/ .el-input__inner {
		text-align: left;
		border-radius: 0px;
		padding: 0 12px;
		margin: 0;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 44px;
	}
	.add-update-preview .el-input-number /deep/ .is-disabled .el-input__inner {
		text-align: left;
		border-radius: 0px;
		padding: 0 12px;
		margin: 0;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 44px;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__decrease {
		display: none;
	}
	.add-update-preview .el-input-number /deep/ .el-input-number__increase {
		display: none;
	}
	.add-update-preview .el-select {
		width: 100%;
	}
	.add-update-preview .el-select /deep/ .el-input__inner {
		border-radius: 0px;
		padding: 0 12px;
		margin: 0;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 44px;
	}
	.add-update-preview .el-select /deep/ .is-disabled .el-input__inner {
		border-radius: 0px;
		padding: 0 12px;
		margin: 0;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 44px;
	}
	.add-update-preview .el-date-editor {
		width: 100%;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner {
		border-radius: 0px;
		padding: 0 30px;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 44px;
	}
	.add-update-preview .el-date-editor /deep/ .el-input__inner[readonly="readonly"] {
		border-radius: 0px;
		padding: 0 30px;
		color: #85B3B9;
		width: auto;
		font-size: 14px;
		border-color: #B1DBE0;
		border-width: 1px;
		border-style: solid ;
		min-width: 100%;
		height: 44px;
	}
	.add-update-preview .viewBtn {
		border: 1px solid #85B3B9;
		cursor: pointer;
		padding: 0 15px;
		margin: 0 20px 0 0;
		color: #85B3B9;
		font-weight: 400;
		font-size: 14px;
		line-height: 44px;
		border-radius: 0px;
		background: #fff;
		width: 100%;
		text-align: left;
		height: 44px;
		.iconfont {
			margin: 0 2px;
			color: #85B3B9;
			font-size: 14px;
			height: 70px;
		}
	}
	.add-update-preview .viewBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .downBtn {
		border: 1px solid #85B3B9;
		cursor: pointer;
		padding: 0 15px;
		margin: 0 20px 0 0;
		color: #85B3B9;
		font-weight: 400;
		font-size: 14px;
		line-height: 44px;
		border-radius: 0px;
		background: #fff;
		width: 100%;
		text-align: left;
		height: 44px;
		.iconfont {
			margin: 0 2px;
			color: #85B3B9;
			font-size: 14px;
			height: 70px;
		}
	}
	.add-update-preview .downBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview .unBtn {
		border: 1px solid #85B3B9;
		cursor: pointer;
		padding: 0 15px;
		margin: 0 20px 0 0;
		color: #85B3B9;
		font-weight: 400;
		font-size: 14px;
		line-height: 44px;
		border-radius: 0px;
		background: #fff;
		width: 100%;
		text-align: left;
		height: 44px;
		.iconfont {
			margin: 0 2px;
			color: #fff;
			display: none;
			font-size: 14px;
			height: 34px;
		}
	}
	.add-update-preview .unBtn:hover {
		opacity: 0.8;
	}
	.add-update-preview /deep/ .el-upload--picture-card {
		background: transparent;
		border: 0;
		border-radius: 0;
		width: auto;
		height: auto;
		line-height: initial;
		vertical-align: middle;
	}
	
	.add-update-preview /deep/ .upload .upload-img {
		border-radius: 0px;
		padding: 0 12px;
		color: #85B3B9;
		font-weight: 500;
		object-fit: cover;
		width: 100px;
		font-size: 32px;
		border-color: #B1DBE0;
		border-width: 1px;
		line-height: 70px;
		border-style: solid ;
		height: 70px;
	}
	
	.add-update-preview /deep/ .el-upload-list .el-upload-list__item {
		border-radius: 0px;
		padding: 0 12px;
		color: #85B3B9;
		font-weight: 500;
		object-fit: cover;
		width: 100px;
		font-size: 32px;
		border-color: #B1DBE0;
		border-width: 1px;
		line-height: 70px;
		border-style: solid ;
		height: 70px;
	}
	
	.add-update-preview /deep/ .el-upload .el-icon-plus {
		border-radius: 0px;
		padding: 0 12px;
		color: #85B3B9;
		font-weight: 500;
		object-fit: cover;
		width: 100px;
		font-size: 32px;
		border-color: #B1DBE0;
		border-width: 1px;
		line-height: 70px;
		border-style: solid ;
		height: 70px;
	}
	.add-update-preview /deep/ .el-upload__tip {
		color: #666;
		white-space: nowrap;
		font-size: 14px;
		min-width: 100px;
	}
	
	.add-update-preview .el-textarea /deep/ .el-textarea__inner {
		border: 1px solid #B1DBE0;
		border-radius: 0px;
		padding: 12px;
		color: #85B3B9;
		background: #fff;
		width: 100%;
		font-size: 14px;
		min-height: 150px;
		height: auto;
	}
	.add-update-preview .el-textarea /deep/ .el-textarea__inner[readonly="readonly"] {
				border: 1px solid #B1DBE0;
				border-radius: 0px;
				padding: 12px;
				color: #85B3B9;
				background: #fff;
				width: 100%;
				font-size: 14px;
				height: auto;
			}
	.add-update-preview .el-form-item.btn {
		padding: 0;
		margin: 30px 0;
		width: 100%;
		.btn1 {
			border: 0px solid #ccc;
			cursor: pointer;
			border-radius: 5px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #fff;
			background: #02A79C;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn1:hover {
			opacity: 0.8;
		}
		.btn2 {
			border: 2px solid #02A79C;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #02A79C;
			background: none;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 34px;
			}
		}
		.btn2:hover {
			opacity: 0.8;
		}
		.btn3 {
			border: 2px solid #02A79C;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #02A79C;
			background: none;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn3:hover {
			opacity: 0.8;
		}
		.btn4 {
			border: 2px solid #02A79C;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #02A79C;
			background: none;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn4:hover {
			opacity: 0.8;
		}
		.btn5 {
			border: 2px solid #02A79C;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 10px;
			margin: 0 10px 0 0;
			color: #02A79C;
			background: none;
			width: auto;
			font-size: 16px;
			min-width: 110px;
			height: 40px;
			.iconfont {
				margin: 0 2px;
				color: #fff;
				display: none;
				font-size: 14px;
				height: 40px;
			}
		}
		.btn5:hover {
			opacity: 0.8;
		}
	}
</style>
