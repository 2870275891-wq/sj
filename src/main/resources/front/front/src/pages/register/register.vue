<template>
	<div>

		<div class="container">
			<el-form class='rgs-form animate__animated animate__' v-if="pageFlag=='register'" ref="registerForm" :model="registerForm" :rules="rules">
				<div class="rgs-form2">
					<div class="title">采购流程管理平台注册</p></div>
					<el-form-item class="list-item" v-if="tableName=='yuangong'" prop="zhanghao">
						<div class="label" :class="changeRules('zhanghao')?'required':''">账号：</div>
						<el-input v-model="registerForm.zhanghao"  placeholder="请输入账号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yuangong'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yuangong'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yuangong'" prop="xingming">
						<div class="label" :class="changeRules('xingming')?'required':''">姓名：</div>
						<el-input v-model="registerForm.xingming"  placeholder="请输入姓名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yuangong'" prop="xingbie">
						<div class="label" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select v-model="registerForm.xingbie" placeholder="请选择性别" >
							<el-option
								v-for="(item,index) in yuangongxingbieOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yuangong'" prop="shouji">
						<div class="label" :class="changeRules('shouji')?'required':''">手机：</div>
						<el-input v-model="registerForm.shouji"  placeholder="请输入手机" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='yuangong'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="yuangongtouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jingli'" prop="jinglizhanghao">
						<div class="label" :class="changeRules('jinglizhanghao')?'required':''">经理账号：</div>
						<el-input v-model="registerForm.jinglizhanghao"  placeholder="请输入经理账号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jingli'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jingli'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jingli'" prop="jinglixingming">
						<div class="label" :class="changeRules('jinglixingming')?'required':''">经理姓名：</div>
						<el-input v-model="registerForm.jinglixingming"  placeholder="请输入经理姓名" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jingli'" prop="xingbie">
						<div class="label" :class="changeRules('xingbie')?'required':''">性别：</div>
						<el-select v-model="registerForm.xingbie" placeholder="请选择性别" >
							<el-option
								v-for="(item,index) in jinglixingbieOptions"
								:key="index"
								:label="item"
								:value="item">
							</el-option>
						</el-select>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jingli'" prop="jinglishouji">
						<div class="label" :class="changeRules('jinglishouji')?'required':''">经理手机：</div>
						<el-input v-model="registerForm.jinglishouji"  placeholder="请输入经理手机" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='jingli'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="jinglitouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='gongyingshang'" prop="gongyingshangzhanghao">
						<div class="label" :class="changeRules('gongyingshangzhanghao')?'required':''">供应商账号：</div>
						<el-input v-model="registerForm.gongyingshangzhanghao"  placeholder="请输入供应商账号" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='gongyingshang'" prop="mima">
						<div class="label" :class="changeRules('mima')?'required':''">密码：</div>
						<el-input v-model="registerForm.mima" type="password" placeholder="请输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='gongyingshang'" prop="mima2">
						<div class="label" :class="changeRules('mima')?'required':''">确认密码：</div>
						<el-input v-model="registerForm.mima2" type="password" placeholder="请再次输入密码" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='gongyingshang'" prop="gongyingshangmingcheng">
						<div class="label" :class="changeRules('gongyingshangmingcheng')?'required':''">供应商名称：</div>
						<el-input v-model="registerForm.gongyingshangmingcheng"  placeholder="请输入供应商名称" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='gongyingshang'" prop="dizhi">
						<div class="label" :class="changeRules('dizhi')?'required':''">地址：</div>
						<el-input v-model="registerForm.dizhi"  placeholder="请输入地址" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='gongyingshang'" prop="lianxifangshi">
						<div class="label" :class="changeRules('lianxifangshi')?'required':''">联系方式：</div>
						<el-input v-model="registerForm.lianxifangshi"  placeholder="请输入联系方式" />
					</el-form-item>
					<el-form-item class="list-item" v-if="tableName=='gongyingshang'" prop="touxiang">
						<div class="label" :class="changeRules('touxiang')?'required':''">头像：</div>
						<file-upload
							tip="点击上传头像"
							action="file/upload"
							:limit="1"
							:multiple="true"
							:fileUrls="registerForm.touxiang?registerForm.touxiang:''"
							@change="gongyingshangtouxiangUploadChange"
						></file-upload>
					</el-form-item>
					<div class="register-btn">
						<div class="register-btn1">
							<el-button class="register_btn" type="primary" @click="submitForm('registerForm')">注册</el-button>
						</div>
						<div class="register-btn2">
							<router-link class="has_btn" to="/login">已有账号，直接登录</router-link>
						</div>
					</div>
				</div>
				<div class="idea1"></div>
				<div class="idea2"></div>
			</el-form>
		</div>
	</div>
</div>
</template>

<script>
	import 'animate.css';

export default {
    //数据集合
    data() {
		return {
            pageFlag : '',
			tableName: '',
			registerForm: {},
			forgetForm: {},
			rules: {},
			requiredRules: {},
            yuangongxingbieOptions: [],
            jinglixingbieOptions: [],
		}
    },
	mounted() {
		if(this.$route.query.pageFlag=='register'){
			this.tableName = this.$route.query.role;
			if(this.tableName=='yuangong'){
				this.registerForm = {
					zhanghao: '',
					mima: '',
					mima2: '',
					xingming: '',
					xingbie: '',
					shouji: '',
					touxiang: '',
				}
			}
			if(this.tableName=='jingli'){
				this.registerForm = {
					jinglizhanghao: '',
					mima: '',
					mima2: '',
					jinglixingming: '',
					xingbie: '',
					jinglishouji: '',
					touxiang: '',
				}
			}
			if(this.tableName=='gongyingshang'){
				this.registerForm = {
					gongyingshangzhanghao: '',
					mima: '',
					mima2: '',
					gongyingshangmingcheng: '',
					dizhi: '',
					lianxifangshi: '',
					touxiang: '',
				}
			}
			if ('yuangong' == this.tableName) {
				this.rules.zhanghao = [{ required: true, message: '请输入账号', trigger: 'blur' }];
				this.requiredRules.zhanghao = [{ required: true, message: '请输入账号', trigger: 'blur' }]
			}
			if ('yuangong' == this.tableName) {
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('yuangong' == this.tableName) {
				this.rules.xingming = [{ required: true, message: '请输入姓名', trigger: 'blur' }];
				this.requiredRules.xingming = [{ required: true, message: '请输入姓名', trigger: 'blur' }]
			}
			this.yuangongxingbieOptions = "男,女".split(',');
			if ('yuangong' == this.tableName) {
				this.rules.shouji = [{ required: true, validator: this.$validate.isMobile, trigger: 'blur' }];
			}
			if ('jingli' == this.tableName) {
				this.rules.jinglizhanghao = [{ required: true, message: '请输入经理账号', trigger: 'blur' }];
				this.requiredRules.jinglizhanghao = [{ required: true, message: '请输入经理账号', trigger: 'blur' }]
			}
			if ('jingli' == this.tableName) {
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('jingli' == this.tableName) {
				this.rules.jinglixingming = [{ required: true, message: '请输入经理姓名', trigger: 'blur' }];
				this.requiredRules.jinglixingming = [{ required: true, message: '请输入经理姓名', trigger: 'blur' }]
			}
			this.jinglixingbieOptions = "男,女".split(',');
			if ('jingli' == this.tableName) {
				this.rules.jinglishouji = [{ required: true, validator: this.$validate.isMobile, trigger: 'blur' }];
			}
			if ('gongyingshang' == this.tableName) {
				this.rules.gongyingshangzhanghao = [{ required: true, message: '请输入供应商账号', trigger: 'blur' }];
				this.requiredRules.gongyingshangzhanghao = [{ required: true, message: '请输入供应商账号', trigger: 'blur' }]
			}
			if ('gongyingshang' == this.tableName) {
				this.rules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }];
				this.requiredRules.mima = [{ required: true, message: '请输入密码', trigger: 'blur' }]
			}
			if ('gongyingshang' == this.tableName) {
				this.rules.gongyingshangmingcheng = [{ required: true, message: '请输入供应商名称', trigger: 'blur' }];
				this.requiredRules.gongyingshangmingcheng = [{ required: true, message: '请输入供应商名称', trigger: 'blur' }]
			}
			if ('gongyingshang' == this.tableName) {
				this.rules.lianxifangshi = [{ required: true, validator: this.$validate.isMobile, trigger: 'blur' }];
			}
		}
	},
    created() {
		this.pageFlag = this.$route.query.pageFlag;
    },
    //方法集合
    methods: {
		changeRules(name){
			if(this.requiredRules[name]){
				return true
			}
			return false
		},
		// 获取uuid
		getUUID () {
			return new Date().getTime();
		},
        // 下二随
		yuangongtouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		jinglitouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},
		gongyingshangtouxiangUploadChange(fileUrls) {
			this.registerForm.touxiang = fileUrls.replace(new RegExp(this.$config.baseUrl,"g"),"");
		},

		// 多级联动参数


		submitForm(formName) {
			this.$refs[formName].validate((valid) => {
				if (valid) {
					var url=this.tableName+"/register";
					if(`yuangong` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					if(`jingli` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					if(`gongyingshang` == this.tableName && this.registerForm.mima!=this.registerForm.mima2) {
						this.$message.error(`两次密码输入不一致`);
						return
					}
					this.$http.post(url, this.registerForm).then(res => {
						if (res.data.code === 0) {
							this.$message({
								message: '注册成功',
								type: 'success',
								duration: 1500,
								onClose: () => {
									this.$router.push('/login');
								}
							});
						} else {
							this.$message.error(res.data.msg);
						}
					});
				} else {
					return false;
				}
			});
		},
		resetForm(formName) {
			this.$refs[formName].resetFields();
		}
    }
}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.container {
		background: url(http://codegen.caihongy.cn/20250121/5efb30f4401d4206a74236835582087a.png) center center/100% 100%;
		display: flex;
		width: 100%;
		min-height: 100vh;
		justify-content: flex-end;
		align-items: center;
		position: relative;
		position: relative;
		background: url(http://codegen.caihongy.cn/20250121/5efb30f4401d4206a74236835582087a.png) center center/100% 100%;
		.rgs-form {
			border-radius: 0;
			padding: 0;
			box-shadow: 0px 4px 4px 0px rgb(204, 160, 95);
			max-height: 80vh;
			margin: 0 10% 0 0;
			z-index: 3;
			overflow: auto;
			background: #fff;
			width: 30%;
			position: relative;
			height: auto;
			.rgs-form2 {
				padding: 80px 40px;
				background: #fff;
				width: 100%;
				.title {
					padding: 0 0 0 10%;
					margin: -160px 0 0;
					z-index: -1;
					color: #fff;
					font-size: 30px;
					line-height: 300px;
					top: 50%;
					left: 0;
					background: #CCA05F;
					width: 100%;
					position: fixed;
					text-align: left;
					height: 320px;
				}
				.subtitle {
					margin: 0 0 10px 0;
					text-shadow: 4px 4px 2px rgba(64, 158, 255, .5);
					color: rgba(64, 158, 255, 1);
					width: 100%;
					font-size: 20px;
					line-height: 44px;
					text-align: center;
				}
				.list-item {
					padding: 0;
					margin: 0 auto 10px;
					width: 80%;
					height: auto;
					/deep/.el-form-item__content {
						display: flex;
						align-items: flex-start;
						flex-wrap: wrap;
						.label {
							padding: 0 0 0 10px;
							color: #CCA05F;
							width: 100%;
							font-size: 14px;
							line-height: 30px;
						}
						
						.required {
							position: relative;
						}
						.required::after{
							color: red;
							left: -10px;
							position: absolute;
							content: "*";
						}
						.el-input {
							width: 100%;
						}
						.el-input .el-input__inner {
							border: 0px solid rgba(64, 158, 255, 1);
							border-radius: 0;
							padding: 0 10px;
							box-shadow: 0px 2px 4px 0px rgba(0, 0, 0, 0.25),0px -2px 4px 0px rgba(0, 0, 0, 0.25);
							color: #CCA05F;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-input .el-input__inner:focus {
							border: 0px solid rgba(64, 158, 255, 1);
							border-radius: 0;
							padding: 0 10px;
							box-shadow: 0px 2px 4px 0px rgba(0, 0, 0, 0.25),0px -2px 4px 0px rgba(0, 0, 0, 0.25);
							color: #CCA05F;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-input-number {
							width: 100%;
						}
						.el-input-number .el-input__inner {
							text-align: left;
							border: 0px solid rgba(64, 158, 255, 1);
							border-radius: 0;
							padding: 0 10px;
							box-shadow: 0px 2px 4px 0px rgba(0, 0, 0, 0.25),0px -2px 4px 0px rgba(0, 0, 0, 0.25);
							color: #CCA05F;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-input-number .el-input-number__decrease {
							display: none;
						}
						.el-input-number .el-input-number__increase {
							display: none;
						}
						.el-select {
							width: 100%;
						}
						.el-select .el-input__inner {
							border: 0;
							border-radius: 0;
							padding: 0 10px;
							box-shadow: 0px 2px 4px 0px rgba(0, 0, 0, 0.25),0px -2px 4px 0px rgba(0, 0, 0, 0.25);
							outline: none;
							color: #CCA05F;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-select .el-input__inner:focus {
							border: 0;
							border-radius: 0;
							padding: 0 10px;
							box-shadow: 0px 2px 4px 0px rgba(0, 0, 0, 0.25),0px -2px 4px 0px rgba(0, 0, 0, 0.25);
							outline: none;
							color: #CCA05F;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-date-editor {
							width: 100%;
						}
						.el-date-editor .el-input__inner {
							border: 0;
							border-radius: 0;
							padding: 0 10px 0 30px;
							box-shadow: 0px 2px 4px 0px rgba(0, 0, 0, 0.25),0px -2px 4px 0px rgba(0, 0, 0, 0.25);
							outline: none;
							color: #CCA05F;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-date-editor .el-input__inner:focus {
							border: 0;
							border-radius: 0;
							padding: 0 10px 0 30px;
							box-shadow: 0px 2px 4px 0px rgba(0, 0, 0, 0.25),0px -2px 4px 0px rgba(0, 0, 0, 0.25);
							outline: none;
							color: #CCA05F;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-upload--picture-card {
							background: transparent;
							border: 0;
							border-radius: 0;
							width: auto;
							height: auto;
							line-height: initial;
							vertical-align: middle;
						}
						.upload .upload-img {
							border: 1px dashed #CCA05F;
							cursor: pointer;
							border-radius: 8px;
							color: #CCA05F;
							width: 80px;
							font-size: 32px;
							line-height: 80px;
							text-align: center;
							height: 80px;
						}
						.el-upload-list .el-upload-list__item {
							border: 1px dashed #CCA05F;
							cursor: pointer;
							border-radius: 8px;
							color: #CCA05F;
							width: 80px;
							font-size: 32px;
							line-height: 80px;
							text-align: center;
							height: 80px;
							font-size: 14px;
							line-height: 1.8;
						}
						.el-upload .el-icon-plus {
							border: 1px dashed #CCA05F;
							cursor: pointer;
							border-radius: 8px;
							color: #CCA05F;
							width: 80px;
							font-size: 32px;
							line-height: 80px;
							text-align: center;
							height: 80px;
						}
						.el-upload__tip {
							color: #CCA05F;
						}
						.emailInput {
							border: 0px solid rgba(64, 158, 255, 1);
							border-radius: 0;
							padding: 0 10px;
							box-shadow: 0px 2px 4px 0px rgba(0, 0, 0, 0.25),0px -2px 4px 0px rgba(0, 0, 0, 0.25);
							color: #CCA05F;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.emailInput:focus {
							border: 0px solid rgba(64, 158, 255, 1);
							border-radius: 0;
							padding: 0 10px;
							box-shadow: 0px 2px 4px 0px rgba(0, 0, 0, 0.25),0px -2px 4px 0px rgba(0, 0, 0, 0.25);
							color: #CCA05F;
							width: 100%;
							font-size: 14px;
							height: 44px;
						}
						.el-btn {
							border: 0;
							cursor: pointer;
							border-radius: 0;
							padding: 0;
							box-shadow: 0 0 0px rgba(64, 158, 255, .5);
							margin: 0;
							outline: none;
							color: #fff;
							background: #2C3657;
							width: 80px;
							font-size: 12px;
							height: 44px;
						}
						.el-btn:hover {
							opacity: 0.5;
						}
						
						.el-input__inner::placeholder {
							color: #E0CFB5;
							font-size: 14px;
						}
						input::placeholder {
							color: #E0CFB5;
							font-size: 14px;
						}
						.editor {
							width: 100%;
							height: auto;
						}
					}
				}
				.register-btn {
					width: 100%;
				}
				.register-btn1 {
					width: 100%;
				}
				.register-btn2 {
					width: 100%;
				}
				.register_btn {
					border: 0;
					cursor: pointer;
					padding: 0 10px;
					margin: 20px auto 5px;
					color: #fff;
					display: block;
					font-size: 18px;
					border-radius: 0;
					box-shadow: 0 0 0px rgba(64, 158, 255, .5);
					outline: none;
					background: #2C3657;
					width: 80%;
					height: 50px;
				}
				.register_btn:hover {
					opacity: 0.5;
				}
				.has_btn {
					cursor: pointer;
					padding: 0 10%;
					color: #CCA05F;
					display: inline-block;
					text-decoration: none;
					font-size: 12px;
					line-height: 1;
				}
				.has_btn:hover {
					opacity: 0.5;
				}
			}
			.idea1 {
				background: red;
				display: none;
				width: 100%;
				height: 40px;
			}
			.idea2 {
				background: blue;
				display: none;
				width: 100%;
				height: 40px;
			}
		}
	}
	
	::-webkit-scrollbar {
		display: none;
	}
</style>
