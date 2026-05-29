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

import com.entity.WuzifenleiEntity;
import com.entity.view.WuzifenleiView;

import com.service.WuzifenleiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 物资分类
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-25 21:28:24
 */
@RestController
@RequestMapping("/wuzifenlei")
public class WuzifenleiController {
    @Autowired
    private WuzifenleiService wuzifenleiService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,WuzifenleiEntity wuzifenlei,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<WuzifenleiEntity> ew = new EntityWrapper<WuzifenleiEntity>();


        //查询结果
		PageUtils page = wuzifenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wuzifenlei), params), params));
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
    public R list(@RequestParam Map<String, Object> params,WuzifenleiEntity wuzifenlei, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<WuzifenleiEntity> ew = new EntityWrapper<WuzifenleiEntity>();

        //查询结果
		PageUtils page = wuzifenleiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wuzifenlei), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( WuzifenleiEntity wuzifenlei){
       	EntityWrapper<WuzifenleiEntity> ew = new EntityWrapper<WuzifenleiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( wuzifenlei, "wuzifenlei")); 
        return R.ok().put("data", wuzifenleiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(WuzifenleiEntity wuzifenlei){
        EntityWrapper< WuzifenleiEntity> ew = new EntityWrapper< WuzifenleiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( wuzifenlei, "wuzifenlei")); 
		WuzifenleiView wuzifenleiView =  wuzifenleiService.selectView(ew);
		return R.ok("查询物资分类成功").put("data", wuzifenleiView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        WuzifenleiEntity wuzifenlei = wuzifenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(wuzifenlei,deSens);
        return R.ok().put("data", wuzifenlei);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        WuzifenleiEntity wuzifenlei = wuzifenleiService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(wuzifenlei,deSens);
        return R.ok().put("data", wuzifenlei);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody WuzifenleiEntity wuzifenlei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(wuzifenleiService.selectCount(new EntityWrapper<WuzifenleiEntity>().eq("wuzifenlei", wuzifenlei.getWuzifenlei()))>0) {
            return R.error("物资分类已存在");
        }
        //ValidatorUtils.validateEntity(wuzifenlei);
        wuzifenleiService.insert(wuzifenlei);
        return R.ok().put("data",wuzifenlei.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody WuzifenleiEntity wuzifenlei, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(wuzifenleiService.selectCount(new EntityWrapper<WuzifenleiEntity>().eq("wuzifenlei", wuzifenlei.getWuzifenlei()))>0) {
            return R.error("物资分类已存在");
        }
        //ValidatorUtils.validateEntity(wuzifenlei);
        wuzifenleiService.insert(wuzifenlei);
        return R.ok().put("data",wuzifenlei.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody WuzifenleiEntity wuzifenlei, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wuzifenlei);
        //验证字段唯一性，否则返回错误信息
        if(wuzifenleiService.selectCount(new EntityWrapper<WuzifenleiEntity>().ne("id", wuzifenlei.getId()).eq("wuzifenlei", wuzifenlei.getWuzifenlei()))>0) {
            return R.error("物资分类已存在");
        }
        //全部更新
        wuzifenleiService.updateById(wuzifenlei);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        wuzifenleiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
