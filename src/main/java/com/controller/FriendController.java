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

import com.entity.FriendEntity;
import com.entity.JingliEntity;
import com.entity.GongyingshangEntity;
import com.entity.view.FriendView;

import com.service.FriendService;
import com.service.JingliService;
import com.service.GongyingshangService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 好友表
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-25 21:28:26
 */
@RestController
@RequestMapping("/friend")
public class FriendController {
    @Autowired
    private FriendService friendService;
    
    @Autowired
    private JingliService jingliService;
    
    @Autowired
    private GongyingshangService gongyingshangService;






    


     /**
     * 后台列表
     */
    @RequestMapping("/page2")
    @IgnoreAuth
    public R page2(@RequestParam Map<String, Object> params, HttpServletRequest request){
        PageUtils page = friendService.queryFriendPage(params);
        Map<String, String> deSens = new HashMap<>();
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }

    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,FriendEntity friend,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<FriendEntity> ew = new EntityWrapper<FriendEntity>();


        //查询结果
		PageUtils page = friendService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, friend), params), params));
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
    public R list(@RequestParam Map<String, Object> params,FriendEntity friend, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<FriendEntity> ew = new EntityWrapper<FriendEntity>();

        //查询结果
		PageUtils page = friendService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, friend), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( FriendEntity friend){
       	EntityWrapper<FriendEntity> ew = new EntityWrapper<FriendEntity>();
      	ew.allEq(MPUtil.allEQMapPre( friend, "friend")); 
        return R.ok().put("data", friendService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(FriendEntity friend){
        EntityWrapper< FriendEntity> ew = new EntityWrapper< FriendEntity>();
 		ew.allEq(MPUtil.allEQMapPre( friend, "friend")); 
		FriendView friendView =  friendService.selectView(ew);
		return R.ok("查询好友表成功").put("data", friendView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        FriendEntity friend = friendService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(friend,deSens);
        return R.ok().put("data", friend);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        FriendEntity friend = friendService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(friend,deSens);
        return R.ok().put("data", friend);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody FriendEntity friend, HttpServletRequest request){
        //ValidatorUtils.validateEntity(friend);
        friendService.insert(friend);
        return R.ok().put("data",friend.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody FriendEntity friend, HttpServletRequest request){
        //ValidatorUtils.validateEntity(friend);
        friendService.insert(friend);
        return R.ok().put("data",friend.getId());
    }



     /**
     * 获取用户密保
     */
    @RequestMapping("/security")
    @IgnoreAuth
    public R security(@RequestParam String username){
        FriendEntity friend = friendService.selectOne(new EntityWrapper<FriendEntity>().eq("", username));
        return R.ok().put("data", friend);
    }


    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @IgnoreAuth
    public R update(@RequestBody FriendEntity friend, HttpServletRequest request){
        //ValidatorUtils.validateEntity(friend);
        //全部更新
        friendService.updateById(friend);
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        friendService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 供应商发起与经理的聊天
     */
    @RequestMapping("/createChatWithManager")
    @Transactional
    public R createChatWithManager(@RequestParam String gongyingshangzhanghao, @RequestParam String jinglizhanghao, HttpServletRequest request){
        GongyingshangEntity gongyingshang = gongyingshangService.selectOne(
            new EntityWrapper<GongyingshangEntity>().eq("gongyingshangzhanghao", gongyingshangzhanghao)
        );
        JingliEntity jingli = jingliService.selectOne(
            new EntityWrapper<JingliEntity>().eq("jinglizhanghao", jinglizhanghao)
        );
        
        if(gongyingshang == null) {
            return R.error("供应商不存在");
        }
        if(jingli == null) {
            return R.error("经理不存在");
        }
        
        FriendEntity friend1 = friendService.selectOne(
            new EntityWrapper<FriendEntity>()
                .eq("uid", gongyingshang.getId())
                .eq("fid", jingli.getId())
        );
        
        if(friend1 == null) {
            friend1 = new FriendEntity();
            friend1.setUid(gongyingshang.getId());
            friend1.setFid(jingli.getId());
            friend1.setName(jingli.getJinglixingming());
            friend1.setPicture(jingli.getTouxiang());
            friend1.setTablename("jingli");
            friend1.setType(2);
            friendService.insert(friend1);
        }
        
        FriendEntity friend2 = friendService.selectOne(
            new EntityWrapper<FriendEntity>()
                .eq("uid", jingli.getId())
                .eq("fid", gongyingshang.getId())
        );
        
        if(friend2 == null) {
            friend2 = new FriendEntity();
            friend2.setUid(jingli.getId());
            friend2.setFid(gongyingshang.getId());
            friend2.setName(gongyingshang.getGongyingshangmingcheng());
            friend2.setPicture(gongyingshang.getTouxiang());
            friend2.setTablename("gongyingshang");
            friend2.setType(2);
            friendService.insert(friend2);
        }
        
        return R.ok("聊天关系建立成功").put("data", friend1);
    }
    
	/**
     * 前台智能排序
     */
	@IgnoreAuth
    @RequestMapping("/autoSort")
    public R autoSort(@RequestParam Map<String, Object> params,FriendEntity friend, HttpServletRequest request,String pre){
        EntityWrapper<FriendEntity> ew = new EntityWrapper<FriendEntity>();
        Map<String, Object> newMap = new HashMap<String, Object>();
        Map<String, Object> param = new HashMap<String, Object>();
        // 组装参数
		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
		while (it.hasNext()) {
			Map.Entry<String, Object> entry = it.next();
			String key = entry.getKey();
			String newKey = entry.getKey();
			if (pre.endsWith(".")) {
				newMap.put(pre + newKey, entry.getValue());
			} else if (StringUtils.isEmpty(pre)) {
				newMap.put(newKey, entry.getValue());
			} else {
				newMap.put(pre + "." + newKey, entry.getValue());
			}
		}
		params.put("sort", "clicktime");
        params.put("order", "desc");

		PageUtils page = friendService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, friend), params), params));
        return R.ok().put("data", page);
    }








}
