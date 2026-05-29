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

import com.entity.WuzirukuEntity;
import com.entity.WuzixinxiEntity;
import com.entity.view.WuzirukuView;

import com.service.WuzirukuService;
import com.service.WuzixinxiService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 物资入库
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-25 21:28:24
 */
@RestController
@RequestMapping("/wuziruku")
public class WuzirukuController {
    @Autowired
    private WuzirukuService wuzirukuService;
    
    @Autowired
    private WuzixinxiService wuzixinxiService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,WuzirukuEntity wuziruku,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jingli")) {
			wuziruku.setJinglizhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yuangong")) {
			wuziruku.setZhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<WuzirukuEntity> ew = new EntityWrapper<WuzirukuEntity>();


        //查询结果
		PageUtils page = wuzirukuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wuziruku), params), params));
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
    public R list(@RequestParam Map<String, Object> params,WuzirukuEntity wuziruku, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<WuzirukuEntity> ew = new EntityWrapper<WuzirukuEntity>();

        //查询结果
		PageUtils page = wuzirukuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wuziruku), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( WuzirukuEntity wuziruku){
       	EntityWrapper<WuzirukuEntity> ew = new EntityWrapper<WuzirukuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( wuziruku, "wuziruku")); 
        return R.ok().put("data", wuzirukuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(WuzirukuEntity wuziruku){
        EntityWrapper< WuzirukuEntity> ew = new EntityWrapper< WuzirukuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( wuziruku, "wuziruku")); 
		WuzirukuView wuzirukuView =  wuzirukuService.selectView(ew);
		return R.ok("查询物资入库成功").put("data", wuzirukuView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        WuzirukuEntity wuziruku = wuzirukuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(wuziruku,deSens);
        return R.ok().put("data", wuziruku);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        WuzirukuEntity wuziruku = wuzirukuService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(wuziruku,deSens);
        return R.ok().put("data", wuziruku);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody WuzirukuEntity wuziruku, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wuziruku);
        wuzirukuService.insert(wuziruku);
        return R.ok().put("data",wuziruku.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody WuzirukuEntity wuziruku, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wuziruku);
        wuzirukuService.insert(wuziruku);
        return R.ok().put("data",wuziruku.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody WuzirukuEntity wuziruku, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wuziruku);
        //全部更新
        wuzirukuService.updateById(wuziruku);
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional
    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<WuzirukuEntity> list = new ArrayList<WuzirukuEntity>();
        for(Long id : ids) {
            WuzirukuEntity wuziruku = wuzirukuService.selectById(id);
            
            if("是".equals(wuziruku.getSfsh())) {
                return R.error("该记录已审核通过，无法重复审核");
            }
            
            wuziruku.setSfsh(sfsh);
            wuziruku.setShhf(shhf);
            list.add(wuziruku);
            
            // 审核通过时更新物资库存
            if("是".equals(sfsh)) {
                WuzixinxiEntity wuzixinxi = wuzixinxiService.selectOne(
                    new EntityWrapper<WuzixinxiEntity>().eq("wuzimingcheng", wuziruku.getWuzimingcheng())
                );
                if(wuzixinxi != null) {
                    wuzixinxi.setShuliang(wuzixinxi.getShuliang() + wuziruku.getShuliang());
                    wuzixinxiService.updateById(wuzixinxi);
                }
            }
        }
        wuzirukuService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        wuzirukuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    








}
