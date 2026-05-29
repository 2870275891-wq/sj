package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.utils.ValidatorUtils;
import com.utils.DeSensUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.WuzichukuEntity;
import com.entity.WuzixinxiEntity;          // 物资信息实体
import com.entity.view.WuzichukuView;

import com.service.WuzichukuService;
import com.service.WuzixinxiService;        // 物资信息Service
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 物资出库
 * 后端接口
 * @author
 * @email
 * @date 2026-03-25 21:28:24
 */
@RestController
@RequestMapping("/wuzichuku")
public class WuzichukuController {
    @Autowired
    private WuzichukuService wuzichukuService;

    @Autowired
    private WuzixinxiService wuzixinxiService;  // 用于更新库存

    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,WuzichukuEntity wuzichuku,
                  HttpServletRequest request){
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("jingli")) {
            wuzichuku.setJinglizhanghao((String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("yuangong")) {
            wuzichuku.setZhanghao((String)request.getSession().getAttribute("username"));
        }
        //设置查询条件
        EntityWrapper<WuzichukuEntity> ew = new EntityWrapper<WuzichukuEntity>();

        //查询结果
        PageUtils page = wuzichukuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wuzichuku), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

    /**
     * 前台列表
     */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,WuzichukuEntity wuzichuku,
                  HttpServletRequest request){
        //设置查询条件
        EntityWrapper<WuzichukuEntity> ew = new EntityWrapper<WuzichukuEntity>();

        //查询结果
        PageUtils page = wuzichukuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wuzichuku), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

    /**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( WuzichukuEntity wuzichuku){
        EntityWrapper<WuzichukuEntity> ew = new EntityWrapper<WuzichukuEntity>();
        ew.allEq(MPUtil.allEQMapPre( wuzichuku, "wuzichuku"));
        return R.ok().put("data", wuzichukuService.selectListView(ew));
    }

    /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(WuzichukuEntity wuzichuku){
        EntityWrapper< WuzichukuEntity> ew = new EntityWrapper< WuzichukuEntity>();
        ew.allEq(MPUtil.allEQMapPre( wuzichuku, "wuzichuku"));
        WuzichukuView wuzichukuView =  wuzichukuService.selectView(ew);
        return R.ok("查询物资出库成功").put("data", wuzichukuView);
    }

    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        WuzichukuEntity wuzichuku = wuzichukuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(wuzichuku,deSens);
        return R.ok().put("data", wuzichuku);
    }

    /**
     * 前台详情
     */
    @IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        WuzichukuEntity wuzichuku = wuzichukuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(wuzichuku,deSens);
        return R.ok().put("data", wuzichuku);
    }

    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody WuzichukuEntity wuzichuku, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wuzichuku);
        wuzichukuService.insert(wuzichuku);
        return R.ok().put("data",wuzichuku.getId());
    }

    /**
     * 前台保存（提交出库申请）
     */
    @RequestMapping("/add")
    public R add(@RequestBody WuzichukuEntity wuzichuku, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wuzichuku);
        wuzichukuService.insert(wuzichuku);
        return R.ok().put("data",wuzichuku.getId());
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody WuzichukuEntity wuzichuku, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wuzichuku);
        //全部更新
        wuzichukuService.updateById(wuzichuku);
        return R.ok();
    }

    /**
     * 审核（批量）——审核通过时自动扣减库存
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<WuzichukuEntity> list = new ArrayList<WuzichukuEntity>();
        for(Long id : ids) {
            WuzichukuEntity record = wuzichukuService.selectById(id);

            // 防止重复审核
            if("是".equals(record.getSfsh())) {
                return R.error("该记录已审核通过，无法重复审核");
            }

            record.setSfsh(sfsh);
            record.setShhf(shhf);
            list.add(record);

            // 审核通过时扣减库存
            if("是".equals(sfsh)) {
                // 根据物资名称查询物资信息
                WuzixinxiEntity material = wuzixinxiService.selectOne(
                        new EntityWrapper<WuzixinxiEntity>().eq("wuzimingcheng", record.getWuzimingcheng())
                );
                if(material == null) {
                    return R.error("物资不存在：" + record.getWuzimingcheng());
                }
                int newQuantity = material.getShuliang() - record.getShuliang();
                if(newQuantity < 0) {
                    return R.error("库存不足，当前库存为 " + material.getShuliang() +
                            "，出库数量为 " + record.getShuliang());
                }
                material.setShuliang(newQuantity);
                wuzixinxiService.updateById(material);
            }
        }
        wuzichukuService.updateBatchById(list);
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        wuzichukuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
}