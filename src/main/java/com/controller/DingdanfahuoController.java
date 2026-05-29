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

import com.entity.DingdanfahuoEntity;
import com.entity.CaigoudingdanEntity;
import com.entity.view.DingdanfahuoView;

import com.service.DingdanfahuoService;
import com.service.CaigoudingdanService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 订单发货
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-25 21:28:25
 */
@RestController
@RequestMapping("/dingdanfahuo")
public class DingdanfahuoController {
    @Autowired
    private DingdanfahuoService dingdanfahuoService;
    
    @Autowired
    private CaigoudingdanService caigoudingdanService;






    



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,DingdanfahuoEntity dingdanfahuo,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("jingli")) {
			dingdanfahuo.setJinglizhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yuangong")) {
			dingdanfahuo.setZhanghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("gongyingshang")) {
			dingdanfahuo.setGongyingshangzhanghao((String)request.getSession().getAttribute("username"));
		}
        //设置查询条件
        EntityWrapper<DingdanfahuoEntity> ew = new EntityWrapper<DingdanfahuoEntity>();


        //查询结果
		PageUtils page = dingdanfahuoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dingdanfahuo), params), params));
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
    public R list(@RequestParam Map<String, Object> params,DingdanfahuoEntity dingdanfahuo, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<DingdanfahuoEntity> ew = new EntityWrapper<DingdanfahuoEntity>();

        //查询结果
		PageUtils page = dingdanfahuoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dingdanfahuo), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( DingdanfahuoEntity dingdanfahuo){
       	EntityWrapper<DingdanfahuoEntity> ew = new EntityWrapper<DingdanfahuoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( dingdanfahuo, "dingdanfahuo")); 
        return R.ok().put("data", dingdanfahuoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(DingdanfahuoEntity dingdanfahuo){
        EntityWrapper< DingdanfahuoEntity> ew = new EntityWrapper< DingdanfahuoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( dingdanfahuo, "dingdanfahuo")); 
		DingdanfahuoView dingdanfahuoView =  dingdanfahuoService.selectView(ew);
		return R.ok("查询订单发货成功").put("data", dingdanfahuoView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        DingdanfahuoEntity dingdanfahuo = dingdanfahuoService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(dingdanfahuo,deSens);
        return R.ok().put("data", dingdanfahuo);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        DingdanfahuoEntity dingdanfahuo = dingdanfahuoService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(dingdanfahuo,deSens);
        return R.ok().put("data", dingdanfahuo);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    @Transactional
    public R save(@RequestBody DingdanfahuoEntity dingdanfahuo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dingdanfahuo);
        dingdanfahuoService.insert(dingdanfahuo);
        
        String wuzimingcheng = dingdanfahuo.getWuzimingcheng();
        if(wuzimingcheng != null && !wuzimingcheng.trim().isEmpty()) {
            EntityWrapper<CaigoudingdanEntity> ew = new EntityWrapper<CaigoudingdanEntity>();
            ew.eq("wuzimingcheng", wuzimingcheng);
            
            List<CaigoudingdanEntity> orders = caigoudingdanService.selectList(ew);
            if(orders != null && orders.size() > 0) {
                for(CaigoudingdanEntity caigoudingdan : orders) {
                    String currentStatus = caigoudingdan.getDingdanzhuangtai();
                    if(currentStatus == null || "待处理".equals(currentStatus) || "已接受".equals(currentStatus)) {
                        caigoudingdan.setDingdanzhuangtai("已发货");
                        caigoudingdanService.updateById(caigoudingdan);
                    }
                }
            }
        }
        
        return R.ok().put("data",dingdanfahuo.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    @Transactional
    public R add(@RequestBody DingdanfahuoEntity dingdanfahuo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dingdanfahuo);
        dingdanfahuoService.insert(dingdanfahuo);
        
        EntityWrapper<CaigoudingdanEntity> ew = new EntityWrapper<CaigoudingdanEntity>();
        ew.eq("wuzimingcheng", dingdanfahuo.getWuzimingcheng());
        if(dingdanfahuo.getGongyingshangzhanghao() != null && !dingdanfahuo.getGongyingshangzhanghao().isEmpty()) {
            ew.eq("gongyingshangzhanghao", dingdanfahuo.getGongyingshangzhanghao());
        }
        
        List<CaigoudingdanEntity> orders = caigoudingdanService.selectList(ew);
        if(orders != null && orders.size() > 0) {
            for(CaigoudingdanEntity caigoudingdan : orders) {
                if("待处理".equals(caigoudingdan.getDingdanzhuangtai()) || "已接受".equals(caigoudingdan.getDingdanzhuangtai())) {
                    caigoudingdan.setDingdanzhuangtai("已发货");
                    caigoudingdanService.updateById(caigoudingdan);
                }
            }
        }
        
        return R.ok().put("data",dingdanfahuo.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody DingdanfahuoEntity dingdanfahuo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(dingdanfahuo);
        //全部更新
        dingdanfahuoService.updateById(dingdanfahuo);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        dingdanfahuoService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,DingdanfahuoEntity dingdanfahuo, HttpServletRequest request){
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("jingli")) {
            dingdanfahuo.setJinglizhanghao((String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("yuangong")) {
            dingdanfahuo.setZhanghao((String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("gongyingshang")) {
            dingdanfahuo.setGongyingshangzhanghao((String)request.getSession().getAttribute("username"));
        }
        EntityWrapper<DingdanfahuoEntity> ew = new EntityWrapper<DingdanfahuoEntity>();
        int count = dingdanfahuoService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, dingdanfahuo), params), params));
        return R.ok().put("data", count);
    }

    /**
     * （按值统计）
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}")
    public R value(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName,HttpServletRequest request) throws IOException {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        EntityWrapper<DingdanfahuoEntity> ew = new EntityWrapper<DingdanfahuoEntity>();
        String tableName = request.getSession().getAttribute("tableName").toString();
        if(tableName.equals("jingli")) {
            ew.eq("jinglizhanghao", (String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("yuangong")) {
            ew.eq("zhanghao", (String)request.getSession().getAttribute("username"));
        }
        if(tableName.equals("gongyingshang")) {
            ew.eq("gongyingshangzhanghao", (String)request.getSession().getAttribute("username"));
        }
        List<Map<String, Object>> result = dingdanfahuoService.selectValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        Collections.sort(result, (map1, map2) -> {
            Number total1 = (Number) map1.get("total");
            Number total2 = (Number) map2.get("total");
            if(total1==null) {
                total1 = 0;
            }
            if(total2==null) {
                total2 = 0;
            }
            return Double.compare(total2.doubleValue(), total1.doubleValue());
        });
        return R.ok().put("data", result);
    }
    








}
