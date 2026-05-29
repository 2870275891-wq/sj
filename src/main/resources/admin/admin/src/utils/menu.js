const menu = {
  list() {
    return [
      {
        backMenu: [
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "私聊"],
                appFrontIcon: "cuIcon-present",
                buttons: ["新增", "查看", "修改", "删除"],
                menu: "员工",
                menuJump: "列表",
                tableName: "yuangong",
              },
            ],
            menu: "员工管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "私聊"],
                appFrontIcon: "cuIcon-goodsnew",
                buttons: ["新增", "查看", "修改", "删除"],
                menu: "经理",
                menuJump: "列表",
                tableName: "jingli",
              },
            ],
            menu: "经理管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "私聊"],
                appFrontIcon: "cuIcon-clothes",
                buttons: ["新增", "查看", "修改", "删除"],
                menu: "供应商",
                menuJump: "列表",
                tableName: "gongyingshang",
              },
            ],
            menu: "供应商管理",
          },
          {
            child: [
              {
                allButtons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "库存统计",
                  "首页总数",
                  "首页统计",
                  "私聊",
                  "物资入库",
                  "物资出库",
                  "采购申请",
                ],
                appFrontIcon: "cuIcon-flashlightopen",
                buttons: ["查看", "修改", "删除", "首页总数", "首页统计"],
                menu: "物资信息",
                menuJump: "列表",
                tableName: "wuzixinxi",
              },
            ],
            menu: "物资信息管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除"],
                appFrontIcon: "cuIcon-medal",
                buttons: ["新增", "查看", "修改", "删除"],
                menu: "物资分类",
                menuJump: "列表",
                tableName: "wuzifenlei",
              },
            ],
            menu: "物资分类管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "审核"],
                appFrontIcon: "cuIcon-form",
                buttons: ["查看", "修改", "删除"],
                menu: "物资入库",
                menuJump: "列表",
                tableName: "wuziruku",
              },
            ],
            menu: "物资入库管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "审核"],
                appFrontIcon: "cuIcon-addressbook",
                buttons: ["查看", "修改", "删除"],
                menu: "物资出库",
                menuJump: "列表",
                tableName: "wuzichuku",
              },
            ],
            menu: "物资出库管理",
          },
          {
            child: [
              {
                allButtons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "审核",
                  "采购订单",
                ],
                appFrontIcon: "cuIcon-qrcode",
                buttons: ["查看", "修改", "删除"],
                menu: "采购申请",
                menuJump: "列表",
                tableName: "caigoushenqing",
              },
            ],
            menu: "采购申请管理",
          },
          {
            child: [
              {
                allButtons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "订单数量统计",
                  "首页总数",
                  "首页统计",
                  "订单异常",
                  "订单接收",
                ],
                appFrontIcon: "cuIcon-shop",
                buttons: ["查看", "修改", "删除", "首页总数", "首页统计"],
                menu: "采购订单",
                menuJump: "列表",
                tableName: "caigoudingdan",
              },
            ],
            menu: "采购订单管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "异常处理"],
                appFrontIcon: "cuIcon-qrcode",
                buttons: ["查看", "修改", "删除"],
                menu: "订单异常",
                menuJump: "列表",
                tableName: "dingdanyichang",
              },
            ],
            menu: "订单异常管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除"],
                appFrontIcon: "cuIcon-rank",
                buttons: ["查看", "删除", "修改"],
                menu: "异常处理",
                menuJump: "列表",
                tableName: "yichangchuli",
              },
            ],
            menu: "异常处理管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "订单发货"],
                appFrontIcon: "cuIcon-form",
                buttons: ["查看", "修改", "删除"],
                menu: "订单接收",
                menuJump: "列表",
                tableName: "dingdanjieshou",
              },
            ],
            menu: "订单接收管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "订单到货"],
                appFrontIcon: "cuIcon-copy",
                buttons: ["查看", "修改", "删除"],
                menu: "订单发货",
                menuJump: "列表",
                tableName: "dingdanfahuo",
              },
            ],
            menu: "订单发货管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "订单评价"],
                appFrontIcon: "cuIcon-phone",
                buttons: ["查看", "修改", "删除"],
                menu: "订单到货",
                menuJump: "列表",
                tableName: "dingdandaohuo",
              },
            ],
            menu: "订单到货管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除"],
                appFrontIcon: "cuIcon-goods",
                buttons: ["查看", "修改", "删除"],
                menu: "订单评价",
                menuJump: "列表",
                tableName: "dingdanpingjia",
              },
            ],
            menu: "订单评价管理",
          },
          {
            child: [
              {
                allButtons: ["查看", "修改", "回复", "删除"],
                appFrontIcon: "cuIcon-message",
                buttons: ["查看", "修改", "回复", "删除"],
                menu: "留言板",
                tableName: "messages",
              },
            ],
            menu: "留言板",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除"],
                appFrontIcon: "cuIcon-news",
                buttons: ["新增", "查看", "修改", "删除"],
                menu: "公告资讯分类",
                tableName: "newstype",
              },
              {
                allButtons: ["新增", "查看", "修改", "删除"],
                appFrontIcon: "cuIcon-pay",
                buttons: ["查看", "修改"],
                menu: "轮播图管理",
                tableName: "config",
              },
              {
                allButtons: ["新增", "查看", "修改", "删除"],
                appFrontIcon: "cuIcon-news",
                buttons: ["新增", "查看", "修改", "删除"],
                menu: "公告资讯",
                tableName: "news",
              },
            ],
            menu: "系统管理",
          },
        ],
        frontMenu: [
          {
            child: [
              {
                allButtons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "库存统计",
                  "首页总数",
                  "首页统计",
                  "私聊",
                  "物资入库",
                  "物资出库",
                  "采购申请",
                ],
                appFrontIcon: "cuIcon-keyboard",
                buttons: ["查看", "物资入库", "物资出库", "采购申请", "私聊"],
                menu: "物资信息列表",
                menuJump: "列表",
                tableName: "wuzixinxi",
              },
            ],
            menu: "物资信息模块",
          },
        ],
        hasBackLogin: "是",
        hasBackRegister: "否",
        hasFrontLogin: "否",
        hasFrontRegister: "否",
        roleName: "管理员",
        tableName: "users",
      },
      {
        backMenu: [
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "审核"],
                appFrontIcon: "cuIcon-form",
                buttons: ["查看", "删除"],
                menu: "物资入库",
                menuJump: "列表",
                tableName: "wuziruku",
              },
            ],
            menu: "物资入库管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "审核"],
                appFrontIcon: "cuIcon-addressbook",
                buttons: ["查看", "删除"],
                menu: "物资出库",
                menuJump: "列表",
                tableName: "wuzichuku",
              },
            ],
            menu: "物资出库管理",
          },
          {
            child: [
              {
                allButtons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "审核",
                  "采购订单",
                ],
                appFrontIcon: "cuIcon-qrcode",
                buttons: ["查看", "删除", "采购订单"],
                menu: "采购申请",
                menuJump: "列表",
                tableName: "caigoushenqing",
              },
            ],
            menu: "采购申请管理",
          },
          {
            child: [
              {
                allButtons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "订单数量统计",
                  "首页总数",
                  "首页统计",
                  "订单异常",
                  "订单接收",
                ],
                appFrontIcon: "cuIcon-shop",
                buttons: ["查看", "删除", "订单异常"],
                menu: "采购订单",
                menuJump: "列表",
                tableName: "caigoudingdan",
              },
            ],
            menu: "采购订单管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "异常处理"],
                appFrontIcon: "cuIcon-qrcode",
                buttons: ["查看", "删除"],
                menu: "订单异常",
                menuJump: "列表",
                tableName: "dingdanyichang",
              },
            ],
            menu: "订单异常管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除"],
                appFrontIcon: "cuIcon-rank",
                buttons: ["查看", "删除"],
                menu: "异常处理",
                menuJump: "列表",
                tableName: "yichangchuli",
              },
            ],
            menu: "异常处理管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "订单发货"],
                appFrontIcon: "cuIcon-form",
                buttons: ["查看", "删除"],
                menu: "订单接收",
                menuJump: "列表",
                tableName: "dingdanjieshou",
              },
            ],
            menu: "订单接收管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "订单到货"],
                appFrontIcon: "cuIcon-copy",
                buttons: ["查看", "删除"],
                menu: "订单发货",
                menuJump: "列表",
                tableName: "dingdanfahuo",
              },
            ],
            menu: "订单发货管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "订单评价"],
                appFrontIcon: "cuIcon-phone",
                buttons: ["查看", "删除"],
                menu: "订单到货",
                menuJump: "列表",
                tableName: "dingdandaohuo",
              },
            ],
            menu: "订单到货管理",
          },
        ],
        frontMenu: [
          {
            child: [
              {
                allButtons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "库存统计",
                  "首页总数",
                  "首页统计",
                  "私聊",
                  "物资入库",
                  "物资出库",
                  "采购申请",
                ],
                appFrontIcon: "cuIcon-keyboard",
                buttons: ["查看", "物资入库", "物资出库", "采购申请", "私聊"],
                menu: "物资信息列表",
                menuJump: "列表",
                tableName: "wuzixinxi",
              },
            ],
            menu: "物资信息模块",
          },
        ],
        hasBackLogin: "否",
        hasBackRegister: "否",
        hasFrontLogin: "是",
        hasFrontRegister: "是",
        roleName: "员工",
        tableName: "yuangong",
      },
      {
        backMenu: [
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "私聊"],
                appFrontIcon: "cuIcon-clothes",
                buttons: ["查看", "私聊"],
                menu: "供应商",
                menuJump: "列表",
                tableName: "gongyingshang",
              },
            ],
            menu: "供应商管理",
          },
          {
            child: [
              {
                allButtons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "库存统计",
                  "首页总数",
                  "首页统计",
                  "私聊",
                  "物资入库",
                  "物资出库",
                  "采购申请",
                ],
                appFrontIcon: "cuIcon-flashlightopen",
                buttons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "首页总数",
                  "首页统计",
                ],
                menu: "物资信息",
                menuJump: "列表",
                tableName: "wuzixinxi",
              },
            ],
            menu: "物资信息管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "审核"],
                appFrontIcon: "cuIcon-form",
                buttons: ["查看", "删除", "审核"],
                menu: "物资入库",
                menuJump: "列表",
                tableName: "wuziruku",
              },
            ],
            menu: "物资入库管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "审核"],
                appFrontIcon: "cuIcon-addressbook",
                buttons: ["查看", "删除", "审核"],
                menu: "物资出库",
                menuJump: "列表",
                tableName: "wuzichuku",
              },
            ],
            menu: "物资出库管理",
          },
          {
            child: [
              {
                allButtons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "审核",
                  "采购订单",
                ],
                appFrontIcon: "cuIcon-qrcode",
                buttons: ["查看", "删除", "审核"],
                menu: "采购申请",
                menuJump: "列表",
                tableName: "caigoushenqing",
              },
            ],
            menu: "采购申请管理",
          },
          {
            child: [
              {
                allButtons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "订单数量统计",
                  "首页总数",
                  "首页统计",
                  "订单异常",
                  "订单接收",
                ],
                appFrontIcon: "cuIcon-shop",
                buttons: ["查看", "修改", "删除", "首页统计", "首页总数"],
                menu: "采购订单",
                menuJump: "列表",
                tableName: "caigoudingdan",
              },
            ],
            menu: "采购订单管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "异常处理"],
                appFrontIcon: "cuIcon-qrcode",
                buttons: ["查看", "删除", "异常处理"],
                menu: "订单异常",
                menuJump: "列表",
                tableName: "dingdanyichang",
              },
            ],
            menu: "订单异常管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除"],
                appFrontIcon: "cuIcon-rank",
                buttons: ["查看", "删除"],
                menu: "异常处理",
                menuJump: "列表",
                tableName: "yichangchuli",
              },
            ],
            menu: "异常处理管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "订单发货"],
                appFrontIcon: "cuIcon-form",
                buttons: ["查看", "删除"],
                menu: "订单接收",
                menuJump: "列表",
                tableName: "dingdanjieshou",
              },
            ],
            menu: "订单接收管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "订单到货"],
                appFrontIcon: "cuIcon-copy",
                buttons: ["查看", "删除"],
                menu: "订单发货",
                menuJump: "列表",
                tableName: "dingdanfahuo",
              },
            ],
            menu: "订单发货管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "订单评价"],
                appFrontIcon: "cuIcon-phone",
                buttons: ["查看", "删除", "订单评价"],
                menu: "订单到货",
                menuJump: "列表",
                tableName: "dingdandaohuo",
              },
            ],
            menu: "订单到货管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除"],
                appFrontIcon: "cuIcon-goods",
                buttons: ["查看", "删除"],
                menu: "订单评价",
                menuJump: "列表",
                tableName: "dingdanpingjia",
              },
            ],
            menu: "订单评价管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除"],
                appFrontIcon: "cuIcon-news",
                buttons: ["新增", "查看", "修改", "删除"],
                menu: "公告资讯",
                tableName: "news",
              },
            ],
            menu: "系统管理",
          },
        ],
        frontMenu: [
          {
            child: [
              {
                allButtons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "库存统计",
                  "首页总数",
                  "首页统计",
                  "私聊",
                  "物资入库",
                  "物资出库",
                  "采购申请",
                ],
                appFrontIcon: "cuIcon-keyboard",
                buttons: ["查看", "物资入库", "物资出库", "采购申请", "私聊"],
                menu: "物资信息列表",
                menuJump: "列表",
                tableName: "wuzixinxi",
              },
            ],
            menu: "物资信息模块",
          },
        ],
        hasBackLogin: "是",
        hasBackRegister: "是",
        hasFrontLogin: "否",
        hasFrontRegister: "否",
        roleName: "经理",
        tableName: "jingli",
      },
      {
        backMenu: [
          {
            child: [
              {
                allButtons: [ "查看", "私聊"],
                appFrontIcon: "cuIcon-goodsnew",
                buttons: ["查看", "私聊"],
                menu: "经理",
                menuJump: "列表",
                tableName: "jingli",
              },
            ],
            menu: "经理管理",
          },
          {
            child: [
              {
                allButtons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "订单数量统计",
                  "首页总数",
                  "首页统计",
                  "订单异常",
                  "订单接收",
                ],
                appFrontIcon: "cuIcon-shop",
                buttons: ["查看", "删除", "订单接收", "首页总数", "首页统计"],
                menu: "采购订单",
                menuJump: "列表",
                tableName: "caigoudingdan",
              },
            ],
            menu: "采购订单管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "订单发货"],
                appFrontIcon: "cuIcon-form",
                buttons: ["查看", "删除", "订单发货"],
                menu: "订单接收",
                menuJump: "列表",
                tableName: "dingdanjieshou",
              },
            ],
            menu: "订单接收管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "订单到货"],
                appFrontIcon: "cuIcon-copy",
                buttons: ["查看", "删除", "订单到货", "首页总数", "首页统计"],
                menu: "订单发货",
                menuJump: "列表",
                tableName: "dingdanfahuo",
              },
            ],
            menu: "订单发货管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除", "订单评价"],
                appFrontIcon: "cuIcon-phone",
                buttons: ["查看", "删除"],
                menu: "订单到货",
                menuJump: "列表",
                tableName: "dingdandaohuo",
              },
            ],
            menu: "订单到货管理",
          },
          {
            child: [
              {
                allButtons: ["新增", "查看", "修改", "删除"],
                appFrontIcon: "cuIcon-goods",
                buttons: ["查看", "删除"],
                menu: "订单评价",
                menuJump: "列表",
                tableName: "dingdanpingjia",
              },
            ],
            menu: "订单评价管理",
          },
        ],
        frontMenu: [
          {
            child: [
              {
                allButtons: [
                  "新增",
                  "查看",
                  "修改",
                  "删除",
                  "库存统计",
                  "首页总数",
                  "首页统计",
                  "私聊",
                  "物资入库",
                  "物资出库",
                  "采购申请",
                ],
                appFrontIcon: "cuIcon-keyboard",
                buttons: ["查看", "物资入库", "物资出库", "采购申请", "私聊"],
                menu: "物资信息列表",
                menuJump: "列表",
                tableName: "wuzixinxi",
              },
            ],
            menu: "物资信息模块",
          },
        ],
        hasBackLogin: "是",
        hasBackRegister: "是",
        hasFrontLogin: "否",
        hasFrontRegister: "否",
        roleName: "供应商",
        tableName: "gongyingshang",
      },
    ];
  },
};
export default menu;
