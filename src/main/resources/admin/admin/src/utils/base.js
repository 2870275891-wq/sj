const base = {
    get() {
        return {
            url : "http://localhost:8080/springbootf405v72a/",
            name: "springbootf405v72a",
            // 退出到首页链接
            indexUrl: 'http://localhost:8080/springbootf405v72a/front/dist/index.html'
        };
    },
    getProjectName(){
        return {
            projectName: "采购流程管理平台"
        } 
    }
}
export default base
