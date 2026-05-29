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

import com.entity.CaigoushenqingEntity;
import com.entity.view.CaigoushenqingView;

import com.service.CaigoushenqingService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 采购申请
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-25 21:28:24
 */
@RestController
@RequestMapping("/caigoushenqing")
public class CaigoushenqingController {
    @Autowired
    private CaigoushenqingService caigoushenqingService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,CaigoushenqingEntity caigoushenqing,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jingli")) {
			caigoushenqing.setJinglizhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yuangong")) {
			caigoushenqing.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<CaigoushenqingEntity> ew = new EntityWrapper<CaigoushenqingEntity>();


        //查询结果
		PageUtils page = caigoushenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, caigoushenqing), params), params));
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
    public R list(@RequestParam Map<String, Object> params,CaigoushenqingEntity caigoushenqing, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<CaigoushenqingEntity> ew = new EntityWrapper<CaigoushenqingEntity>();

        //查询结果
		PageUtils page = caigoushenqingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, caigoushenqing), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( CaigoushenqingEntity caigoushenqing){
       	EntityWrapper<CaigoushenqingEntity> ew = new EntityWrapper<CaigoushenqingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( caigoushenqing, "caigoushenqing")); 
        return R.ok().put("data", caigoushenqingService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(CaigoushenqingEntity caigoushenqing){
        EntityWrapper< CaigoushenqingEntity> ew = new EntityWrapper< CaigoushenqingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( caigoushenqing, "caigoushenqing")); 
		CaigoushenqingView caigoushenqingView =  caigoushenqingService.selectView(ew);
		return R.ok("查询采购申请成功").put("data", caigoushenqingView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        CaigoushenqingEntity caigoushenqing = caigoushenqingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(caigoushenqing,deSens);
        return R.ok().put("data", caigoushenqing);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        CaigoushenqingEntity caigoushenqing = caigoushenqingService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(caigoushenqing,deSens);
        return R.ok().put("data", caigoushenqing);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CaigoushenqingEntity caigoushenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(caigoushenqing);
        caigoushenqingService.insert(caigoushenqing);
        return R.ok().put("data",caigoushenqing.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody CaigoushenqingEntity caigoushenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(caigoushenqing);
        caigoushenqingService.insert(caigoushenqing);
        return R.ok().put("data",caigoushenqing.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody CaigoushenqingEntity caigoushenqing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(caigoushenqing);
        //全部更新
        caigoushenqingService.updateById(caigoushenqing);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<CaigoushenqingEntity> list = new ArrayList<CaigoushenqingEntity>();
        for(Long id : ids) {
            CaigoushenqingEntity caigoushenqing = caigoushenqingService.selectById(id);
            caigoushenqing.setSfsh(sfsh);
            caigoushenqing.setShhf(shhf);
            list.add(caigoushenqing);
        }
        caigoushenqingService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        caigoushenqingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
