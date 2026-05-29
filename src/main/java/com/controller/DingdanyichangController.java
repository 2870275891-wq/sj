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

import com.entity.DingdanyichangEntity;
import com.entity.view.DingdanyichangView;

import com.service.DingdanyichangService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 订单异常
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-25 21:28:25
 */
@RestController
@RequestMapping("/dingdanyichang")
public class DingdanyichangController {
    @Autowired
    private DingdanyichangService dingdanyichangService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DingdanyichangEntity dingdanyichang,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jingli")) {
			dingdanyichang.setJinglizhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yuangong")) {
			dingdanyichang.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<DingdanyichangEntity> ew = new EntityWrapper<DingdanyichangEntity>();


        //查询结果
		PageUtils page = dingdanyichangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dingdanyichang), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DingdanyichangEntity dingdanyichang, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DingdanyichangEntity> ew = new EntityWrapper<DingdanyichangEntity>();

        //查询结果
		PageUtils page = dingdanyichangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dingdanyichang), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DingdanyichangEntity dingdanyichang){
       	EntityWrapper<DingdanyichangEntity> ew = new EntityWrapper<DingdanyichangEntity>();
      	ew.allEq(MPUtil.allEQMapPre( dingdanyichang, "dingdanyichang")); 
        return R.ok().put("data", dingdanyichangService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DingdanyichangEntity dingdanyichang){
        EntityWrapper< DingdanyichangEntity> ew = new EntityWrapper< DingdanyichangEntity>();
 		ew.allEq(MPUtil.allEQMapPre( dingdanyichang, "dingdanyichang")); 
		DingdanyichangView dingdanyichangView =  dingdanyichangService.selectView(ew);
		return R.ok("查询订单异常成功").put("data", dingdanyichangView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DingdanyichangEntity dingdanyichang = dingdanyichangService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(dingdanyichang,deSens);
        return R.ok().put("data", dingdanyichang);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DingdanyichangEntity dingdanyichang = dingdanyichangService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(dingdanyichang,deSens);
        return R.ok().put("data", dingdanyichang);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody DingdanyichangEntity dingdanyichang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dingdanyichang);
        dingdanyichangService.insert(dingdanyichang);
        return R.ok().put("data",dingdanyichang.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody DingdanyichangEntity dingdanyichang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dingdanyichang);
        dingdanyichangService.insert(dingdanyichang);
        return R.ok().put("data",dingdanyichang.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DingdanyichangEntity dingdanyichang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dingdanyichang);
        //全部更新
        dingdanyichangService.updateById(dingdanyichang);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        dingdanyichangService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
