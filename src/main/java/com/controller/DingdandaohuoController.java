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

import com.entity.DingdandaohuoEntity;
import com.entity.CaigoudingdanEntity;
import com.entity.view.DingdandaohuoView;

import com.service.DingdandaohuoService;
import com.service.CaigoudingdanService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 订单到货
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-25 21:28:25
 */
@RestController
@RequestMapping("/dingdandaohuo")
public class DingdandaohuoController {
    @Autowired
    private DingdandaohuoService dingdandaohuoService;
    
    @Autowired
    private CaigoudingdanService caigoudingdanService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DingdandaohuoEntity dingdandaohuo,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jingli")) {
			dingdandaohuo.setJinglizhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yuangong")) {
			dingdandaohuo.setZhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("gongyingshang")) {
			dingdandaohuo.setGongyingshangzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<DingdandaohuoEntity> ew = new EntityWrapper<DingdandaohuoEntity>();


        //查询结果
		PageUtils page = dingdandaohuoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dingdandaohuo), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DingdandaohuoEntity dingdandaohuo, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DingdandaohuoEntity> ew = new EntityWrapper<DingdandaohuoEntity>();

        //查询结果
		PageUtils page = dingdandaohuoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dingdandaohuo), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DingdandaohuoEntity dingdandaohuo){
       	EntityWrapper<DingdandaohuoEntity> ew = new EntityWrapper<DingdandaohuoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( dingdandaohuo, "dingdandaohuo")); 
        return R.ok().put("data", dingdandaohuoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DingdandaohuoEntity dingdandaohuo){
        EntityWrapper< DingdandaohuoEntity> ew = new EntityWrapper< DingdandaohuoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( dingdandaohuo, "dingdandaohuo")); 
		DingdandaohuoView dingdandaohuoView =  dingdandaohuoService.selectView(ew);
		return R.ok("查询订单到货成功").put("data", dingdandaohuoView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DingdandaohuoEntity dingdandaohuo = dingdandaohuoService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(dingdandaohuo,deSens);
        return R.ok().put("data", dingdandaohuo);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DingdandaohuoEntity dingdandaohuo = dingdandaohuoService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(dingdandaohuo,deSens);
        return R.ok().put("data", dingdandaohuo);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @Transactional
    public R save(@RequestBody DingdandaohuoEntity dingdandaohuo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dingdandaohuo);
        dingdandaohuoService.insert(dingdandaohuo);
        
        String wuzimingcheng = dingdandaohuo.getWuzimingcheng();
        if(wuzimingcheng != null && !wuzimingcheng.trim().isEmpty()) {
            EntityWrapper<CaigoudingdanEntity> ew = new EntityWrapper<CaigoudingdanEntity>();
            ew.eq("wuzimingcheng", wuzimingcheng);
            List<CaigoudingdanEntity> orders = caigoudingdanService.selectList(ew);
            if(orders != null && orders.size() > 0) {
                for(CaigoudingdanEntity caigoudingdan : orders) {
                    String currentStatus = caigoudingdan.getDingdanzhuangtai();
                    if(currentStatus == null || "待处理".equals(currentStatus) || "已接受".equals(currentStatus) || "已发货".equals(currentStatus)) {
                        caigoudingdan.setDingdanzhuangtai("已到货");
                        caigoudingdanService.updateById(caigoudingdan);
                    }
                }
            }
        }
        
        return R.ok().put("data",dingdandaohuo.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    @Transactional
    public R add(@RequestBody DingdandaohuoEntity dingdandaohuo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dingdandaohuo);
        dingdandaohuoService.insert(dingdandaohuo);
        
        CaigoudingdanEntity caigoudingdan = caigoudingdanService.selectOne(
            new EntityWrapper<CaigoudingdanEntity>()
                .eq("wuzimingcheng", dingdandaohuo.getWuzimingcheng())
                .eq("dingdanzhuangtai", "已发货")
        );
        if(caigoudingdan != null) {
            caigoudingdan.setDingdanzhuangtai("已到货");
            caigoudingdanService.updateById(caigoudingdan);
        }
        
        return R.ok().put("data",dingdandaohuo.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DingdandaohuoEntity dingdandaohuo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dingdandaohuo);
        //全部更新
        dingdandaohuoService.updateById(dingdandaohuo);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        dingdandaohuoService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
