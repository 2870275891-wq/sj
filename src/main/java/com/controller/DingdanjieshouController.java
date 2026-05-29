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

import com.entity.DingdanjieshouEntity;
import com.entity.CaigoudingdanEntity;
import com.entity.view.DingdanjieshouView;

import com.service.DingdanjieshouService;
import com.service.CaigoudingdanService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 订单接收
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-25 21:28:25
 */
@RestController
@RequestMapping("/dingdanjieshou")
public class DingdanjieshouController {
    @Autowired
    private DingdanjieshouService dingdanjieshouService;
    
    @Autowired
    private CaigoudingdanService caigoudingdanService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DingdanjieshouEntity dingdanjieshou,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jingli")) {
			dingdanjieshou.setJinglizhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yuangong")) {
			dingdanjieshou.setZhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("gongyingshang")) {
			dingdanjieshou.setGongyingshangzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<DingdanjieshouEntity> ew = new EntityWrapper<DingdanjieshouEntity>();


        //查询结果
		PageUtils page = dingdanjieshouService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dingdanjieshou), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DingdanjieshouEntity dingdanjieshou, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DingdanjieshouEntity> ew = new EntityWrapper<DingdanjieshouEntity>();

        //查询结果
		PageUtils page = dingdanjieshouService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dingdanjieshou), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DingdanjieshouEntity dingdanjieshou){
       	EntityWrapper<DingdanjieshouEntity> ew = new EntityWrapper<DingdanjieshouEntity>();
      	ew.allEq(MPUtil.allEQMapPre( dingdanjieshou, "dingdanjieshou")); 
        return R.ok().put("data", dingdanjieshouService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DingdanjieshouEntity dingdanjieshou){
        EntityWrapper< DingdanjieshouEntity> ew = new EntityWrapper< DingdanjieshouEntity>();
 		ew.allEq(MPUtil.allEQMapPre( dingdanjieshou, "dingdanjieshou")); 
		DingdanjieshouView dingdanjieshouView =  dingdanjieshouService.selectView(ew);
		return R.ok("查询订单接收成功").put("data", dingdanjieshouView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DingdanjieshouEntity dingdanjieshou = dingdanjieshouService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(dingdanjieshou,deSens);
        return R.ok().put("data", dingdanjieshou);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DingdanjieshouEntity dingdanjieshou = dingdanjieshouService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(dingdanjieshou,deSens);
        return R.ok().put("data", dingdanjieshou);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @Transactional
    public R save(@RequestBody DingdanjieshouEntity dingdanjieshou, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dingdanjieshou);
        dingdanjieshouService.insert(dingdanjieshou);
        
        String wuzimingcheng = dingdanjieshou.getWuzimingcheng();
        if(wuzimingcheng != null && !wuzimingcheng.trim().isEmpty()) {
            EntityWrapper<CaigoudingdanEntity> ew = new EntityWrapper<CaigoudingdanEntity>();
            ew.eq("wuzimingcheng", wuzimingcheng);
            
            List<CaigoudingdanEntity> orders = caigoudingdanService.selectList(ew);
            if(orders != null && orders.size() > 0) {
                for(CaigoudingdanEntity caigoudingdan : orders) {
                    String currentStatus = caigoudingdan.getDingdanzhuangtai();
                    if(currentStatus == null || "待处理".equals(currentStatus) || "已接受".equals(currentStatus)) {
                        caigoudingdan.setDingdanzhuangtai("已接受");
                        caigoudingdanService.updateById(caigoudingdan);
                    }
                }
            }
        }
        
        return R.ok().put("data",dingdanjieshou.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    @Transactional
    public R add(@RequestBody DingdanjieshouEntity dingdanjieshou, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dingdanjieshou);
        dingdanjieshouService.insert(dingdanjieshou);
        
        String wuzimingcheng = dingdanjieshou.getWuzimingcheng();
        if(wuzimingcheng != null && !wuzimingcheng.trim().isEmpty()) {
            EntityWrapper<CaigoudingdanEntity> ew = new EntityWrapper<CaigoudingdanEntity>();
            ew.eq("wuzimingcheng", wuzimingcheng);
            
            List<CaigoudingdanEntity> orders = caigoudingdanService.selectList(ew);
            if(orders != null && orders.size() > 0) {
                for(CaigoudingdanEntity caigoudingdan : orders) {
                    String currentStatus = caigoudingdan.getDingdanzhuangtai();
                    if(currentStatus == null || "待处理".equals(currentStatus) || "已接受".equals(currentStatus)) {
                        caigoudingdan.setDingdanzhuangtai("已接受");
                        caigoudingdanService.updateById(caigoudingdan);
                    }
                }
            }
        }
        
        return R.ok().put("data",dingdanjieshou.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DingdanjieshouEntity dingdanjieshou, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dingdanjieshou);
        //全部更新
        dingdanjieshouService.updateById(dingdanjieshou);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        dingdanjieshouService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
