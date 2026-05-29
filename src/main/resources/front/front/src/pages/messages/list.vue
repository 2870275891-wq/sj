<template>
	<div :style='{"width":"100%","padding":"20px 16%","margin":"10px auto","position":"relative","background":"#fff"}'>
		<div class="section-title" :style='{"padding":"0 0 0 40px","margin":"10px 0","color":"#000","textAlign":"left","background":"url(http://codegen.caihongy.cn/20250122/2a1eaa59c7a44a8c8e3addf999921ca1.png) center center/100% 100%","width":"100%","fontSize":"20px","lineHeight":"54px","fontWeight":"bold"}'>留言板</div>
		<el-form :model="form" :rules="rules" ref="form" label-width="65px" label-position="left">
			<el-form-item label="留言" prop="content">
				<editor
					:style='{"padding":"0","boxShadow":"0 0 0px rgba(75,223,201,.5)","margin":"0","borderColor":"#ccc","backgroundColor":"#fff","borderRadius":"0","borderWidth":"0","width":"100%","borderStyle":"solid","height":"auto"}'
					v-model="form.content" 
					class="editor" 
					action="file/upload">
				</editor>
			</el-form-item>
			<el-form-item label="图片" prop="cpicture">
				<file-upload
					tip="点击上传图片"
					action="file/upload"
					:limit="1"
					:multiple="true"
					:fileUrls="form.cpicture?form.cpicture:''"
					@change="cpictureUploadChange"
				></file-upload>
			</el-form-item>
			<el-form-item>
				<el-button type="primary" @click="submitForm('form')">立即提交</el-button>
				<el-button @click="resetForm('form')">重置</el-button>
			</el-form-item>
		</el-form>
		<div class="section-content">
			<div v-for="item in infoList" :key="item.id" class="message-item">
				<div class="header-block">
					<el-avatar v-if="item.avatarurl" :size="50" :src="$config.baseUrl + item.avatarurl"></el-avatar>
					<el-avatar v-else :size="50" :src="require('@/assets/touxiang.png')"></el-avatar>
					<span class="userinfo">用户：{{item.username}}</span>
					<div class="actions">
						<el-button v-if="item.username == currentUsername" size="mini" type="text" @click="deleteMessage(item.id)" style="color: #f56c6c;">删除</el-button>
						<el-button v-else size="mini" type="text" @click="showReply(item.id)" style="color: #67c23a;">回复</el-button>
					</div>
				</div>
				<div class="content-block-ask">
					<div class="ql-snow ql-editor" v-html="item.content"></div>
				</div>
				<div v-if="item.cpicture" class="content">
					<img style="max-width: 300px;max-height: 300px;border: 2px solid #EEEEEE;margin:8px 0 0 50px;" :src="$config.baseUrl+item.cpicture">
				</div>
				<div class="content-block-reply" v-if="item.reply">
					回复：<div class="ql-snow ql-editor" v-html="item.reply"></div>
				</div>
				<div v-if="item.rpicture" class="content">
					<img style="max-width: 300px;max-height: 300px;border: 2px solid #EEEEEE;margin:8px 0 0 50px;" :src="$config.baseUrl+item.rpicture">
				</div>
				<div v-if="replyId == item.id" class="reply-form">
					<el-form :model="replyForm" ref="replyForm" label-width="50px">
						<el-form-item label="回复">
							<el-input v-model="replyForm.reply" type="textarea" rows="3" placeholder="请输入回复内容"></el-input>
						</el-form-item>
						<el-form-item>
							<el-button size="small" type="primary" @click="submitReply(item.id)">提交回复</el-button>
							<el-button size="small" @click="cancelReply">取消</el-button>
						</el-form-item>
					</el-form>
				</div>
				<el-divider></el-divider>
			</div>
		</div>
		<el-pagination
			background
			id="pagination" class="pagination"
			:pager-count="7"
			:page-size="pageSize"
			:page-sizes="pageSizes"
			prev-text="<"
			next-text=">"
			:hide-on-single-page="false"
			:layout='["prev","pager","next"].join()'
			:total="total"
			:style='{"padding":"0 16%","margin":"10px auto","whiteSpace":"nowrap","color":"#333","textAlign":"center","width":"100%","fontWeight":"500","order":"4"}'
			@current-change="curChange"
			@prev-click="prevClick"
			@next-click="nextClick"
		></el-pagination>
	  
	</div>
</template>

<script>
	export default {
		data() {
			return {
				layouts: '',
				currentUsername: '',
				currentAvatar: '',
				form: {
					content: '',
					cpicture: '',
					userid: '',
					username: ''
				},
				replyForm: {
					reply: ''
				},
				replyId: null,
				total: 1,
				pageSize: 20,
				pageSizes: [],
				totalPage: 1,
				rules: {
					content: [
						{ required: true, message: '请输入内容', trigger: 'blur' }
					]
				},
				infoList: [],
			}
		},
		created() {
			this.currentUsername = localStorage.getItem('username');
			this.currentAvatar = localStorage.getItem('frontHeadportrait');
			this.form.userid = localStorage.getItem('frontUserid');
			this.form.username = this.currentUsername;
			this.getInfo(1);
		},
		methods: {
			getInfo(page) {
				this.$http.get('messages/list', {params: {page, limit: this.pageSize, sort: 'addtime', order: 'desc'}}).then(res => {
					console.log('messages list response:', res);
					if (res.data && res.data.code == 0) {
						if (res.data.data && res.data.data.list) {
							this.infoList = res.data.data.list;
							this.total = res.data.data.total;
							this.pageSize = Number(res.data.data.pageSize);
							this.totalPage = res.data.data.totalPage;
							if (this.pageSizes.length == 0) {
								this.pageSizes = [this.pageSize, this.pageSize * 2, this.pageSize * 3, this.pageSize * 5];
							}
						} else {
							console.error('数据格式错误:', res.data);
						}
					} else {
						console.error('请求失败:', res);
					}
				}).catch(error => {
					console.error('网络请求错误:', error);
				});
			},
			curChange(page) {
				this.getInfo(page);
			},
			prevClick(page) {
				this.getInfo(page);
			},
			nextClick(page) {
				this.getInfo(page);
			},
			cpictureUploadChange(fileUrls) {
				this.form.cpicture = fileUrls;
			},
			submitForm(formName) {
				this.$refs[formName].validate((valid) => {
					if (valid) {
						if(this.form.cpicture!=null) {
							this.form.cpicture = this.form.cpicture.replace(new RegExp(this.$config.baseUrl,"g"),"");
						}
						this.form.avatarurl = this.currentAvatar || '';
						this.$http.post('messages/add', this.form).then(res => {
							if (res.data.code == 0) {
								this.$message({
									type: 'success',
									message: '留言成功!',
									duration: 1500,
									onClose: () => {
										window.location.reload();
									}
								});
							}
						});
					} else {
						return false;
					}
				});
			},
			resetForm(formName) {
				this.$refs[formName].resetFields();
			},
			showReply(id) {
				this.replyId = id;
				this.replyForm.reply = '';
			},
			cancelReply() {
				this.replyId = null;
				this.replyForm.reply = '';
			},
			submitReply(id) {
				if (!this.replyForm.reply.trim()) {
					this.$message({
						type: 'warning',
						message: '请输入回复内容'
					});
					return;
				}
				this.$http.post('messages/reply', {id: id, reply: this.replyForm.reply}).then(res => {
					if (res.data.code == 0) {
						this.$message({
							type: 'success',
							message: '回复成功!',
							duration: 1500,
							onClose: () => {
								this.replyId = null;
								this.replyForm.reply = '';
								this.getInfo(1);
							}
						});
					} else {
						this.$message({
							type: 'error',
							message: res.data.msg
						});
					}
				});
			},
			deleteMessage(id) {
				this.$confirm('确定要删除这条留言吗?', '提示', {
					confirmButtonText: '确定',
					cancelButtonText: '取消',
					type: 'warning'
				}).then(() => {
					this.$http.post('messages/delete', [id]).then(res => {
						if (res.data.code == 0) {
							this.$message({
								type: 'success',
								message: '删除成功!',
								duration: 1500,
								onClose: () => {
									this.getInfo(1);
								}
							});
						}
					});
				}).catch(() => {
					this.$message({
						type: 'info',
						message: '已取消删除'
					});
				});
			}
		}
	}
</script>

<style rel="stylesheet/scss" lang="scss" scoped>
	.section {
		width: 900px;
		margin: 0 auto;
	}

	.section-content {
		margin-top: 50px;
	}
	.section-pagination {
		margin-top: 30px;
		text-align: center;
	}
	.header-block {
		height: 50px;
		line-height: 50px;
		display: flex;
		justify-content: space-between;
	}
	.userinfo {
		align-self: center;
		margin-left: 15px;
	}
	.actions {
		display: flex;
		gap: 10px;
	}
	.content-block-ask, .content-block-reply {
		margin-left: 65px;
		margin-top: 15px;
	}
	.content-block-reply {
		margin-top: 30px;
	}
	.z-box {
		width: 100% !important;
	}
	.reply-form {
		margin-left: 65px;
		margin-top: 15px;
		padding: 15px;
		background: #f5f7fa;
		border-radius: 4px;
	}
  
</style>