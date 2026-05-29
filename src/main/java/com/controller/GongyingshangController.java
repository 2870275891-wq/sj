package com.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import java.lang.*;
import java.math.*;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import com.entity.TokenEntity;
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

import com.entity.GongyingshangEntity;
import com.entity.view.GongyingshangView;

import com.service.GongyingshangService;
import com.service.TokenService;
import com.utils.PageUtils;
import com.utils.R;
import com.utils.MPUtil;
import com.utils.MapUtils;
import com.utils.CommonUtil;
import java.io.IOException;

/**
 * 供应商
 * 后端接口
 * @author 
 * @email 
 * @date 2026-03-25 21:28:24
 */
@RestController
@RequestMapping("/gongyingshang")
public class GongyingshangController {
    @Autowired
    private GongyingshangService gongyingshangService;






    
	@Autowired
	private TokenService tokenService;
	
	/**
	 * 登录
	 */
	@IgnoreAuth
	@RequestMapping(value = "/login")
	public R login(String username, String password, String captcha, HttpServletRequest request) {
		// 根据登录查询用户信息
        GongyingshangEntity u = gongyingshangService.selectOne(new EntityWrapper<GongyingshangEntity>().eq("gongyingshangzhanghao", username));
        // 当用户不存在或验证密码不通过时
		if(u==null || !u.getMima().equals(password)) {
            //账号或密码不正确提示
			return R.error("账号或密码不正确");
		}
		
        // 获取登录token
		String token = tokenService.generateToken(u.getId(), username,"gongyingshang",  "供应商" );
        //返回token
		return R.ok().put("token", token);
	}


	
	/**
     * 注册
     */
	@IgnoreAuth
    @RequestMapping("/register")
    public R register(@RequestBody GongyingshangEntity gongyingshang){
    	//ValidatorUtils.validateEntity(gongyingshang);
        //根据登录账号获取用户信息判断是否存在该用户，否则返回错误信息
    	GongyingshangEntity u = gongyingshangService.selectOne(new EntityWrapper<GongyingshangEntity>().eq("gongyingshangzhanghao", gongyingshang.getGongyingshangzhanghao()));
		if(u!=null) {
			return R.error("注册用户已存在");
		}
        //判断是否存在相同供应商账号，否则返回错误信息
        if(gongyingshangService.selectCount(new EntityWrapper<GongyingshangEntity>().eq("gongyingshangzhanghao", gongyingshang.getGongyingshangzhanghao()))>0) {
            return R.error("供应商账号已存在");
        }
		Long uId = new Date().getTime();
		gongyingshang.setId(uId);
        //保存用户
        gongyingshangService.insert(gongyingshang);
        return R.ok();
    }

	
	/**
	 * 退出
	 */
	@RequestMapping("/logout")
	public R logout(HttpServletRequest request) {
		request.getSession().invalidate();
		return R.ok("退出成功");
	}
	
	/**
     * 获取用户的session用户信息
     */
    @RequestMapping("/session")
    public R getCurrUser(HttpServletRequest request){
    	Long id = (Long)request.getSession().getAttribute("userId");
        GongyingshangEntity u = gongyingshangService.selectById(id);
        return R.ok().put("data", u);
    }
    
    /**
     * 密码重置
     */
    @IgnoreAuth
	@RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request){
    	//根据登录账号判断是否存在用户信息，否则返回错误信息
        GongyingshangEntity u = gongyingshangService.selectOne(new EntityWrapper<GongyingshangEntity>().eq("gongyingshangzhanghao", username));
    	if(u==null) {
    		return R.error("账号不存在");
    	}
        //重置密码为123456
        u.setMima("123456");
        gongyingshangService.updateById(u);
        return R.ok("密码已重置为：123456");
    }



    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,GongyingshangEntity gongyingshang,
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<GongyingshangEntity> ew = new EntityWrapper<GongyingshangEntity>();


        //查询结果
		PageUtils page = gongyingshangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gongyingshang), params), params));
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
    public R list(@RequestParam Map<String, Object> params,GongyingshangEntity gongyingshang, 
		HttpServletRequest request){
        //设置查询条件
        EntityWrapper<GongyingshangEntity> ew = new EntityWrapper<GongyingshangEntity>();

        //查询结果
		PageUtils page = gongyingshangService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gongyingshang), params), params));
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(page,deSens);
        return R.ok().put("data", page);
    }



	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( GongyingshangEntity gongyingshang){
       	EntityWrapper<GongyingshangEntity> ew = new EntityWrapper<GongyingshangEntity>();
      	ew.allEq(MPUtil.allEQMapPre( gongyingshang, "gongyingshang")); 
        return R.ok().put("data", gongyingshangService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(GongyingshangEntity gongyingshang){
        EntityWrapper< GongyingshangEntity> ew = new EntityWrapper< GongyingshangEntity>();
 		ew.allEq(MPUtil.allEQMapPre( gongyingshang, "gongyingshang")); 
		GongyingshangView gongyingshangView =  gongyingshangService.selectView(ew);
		return R.ok("查询供应商成功").put("data", gongyingshangView);
    }
	
    /**
     * 后台详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        GongyingshangEntity gongyingshang = gongyingshangService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(gongyingshang,deSens);
        return R.ok().put("data", gongyingshang);
    }

    /**
     * 前台详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        GongyingshangEntity gongyingshang = gongyingshangService.selectById(id);
        Map<String, String> deSens = new HashMap<>();
        //给需要脱敏的字段脱敏
        DeSensUtil.desensitize(gongyingshang,deSens);
        return R.ok().put("data", gongyingshang);
    }
    



    /**
     * 后台保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody GongyingshangEntity gongyingshang, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(gongyingshangService.selectCount(new EntityWrapper<GongyingshangEntity>().eq("gongyingshangzhanghao", gongyingshang.getGongyingshangzhanghao()))>0) {
            return R.error("供应商账号已存在");
        }
        //ValidatorUtils.validateEntity(gongyingshang);
        //验证账号唯一性，否则返回错误信息
        GongyingshangEntity u = gongyingshangService.selectOne(new EntityWrapper<GongyingshangEntity>().eq("gongyingshangzhanghao", gongyingshang.getGongyingshangzhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	gongyingshang.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		gongyingshang.setId(new Date().getTime());
        gongyingshangService.insert(gongyingshang);
        return R.ok().put("data",gongyingshang.getId());
    }
    
    /**
     * 前台保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody GongyingshangEntity gongyingshang, HttpServletRequest request){
        //验证字段唯一性，否则返回错误信息
        if(gongyingshangService.selectCount(new EntityWrapper<GongyingshangEntity>().eq("gongyingshangzhanghao", gongyingshang.getGongyingshangzhanghao()))>0) {
            return R.error("供应商账号已存在");
        }
        //ValidatorUtils.validateEntity(gongyingshang);
        //验证账号唯一性，否则返回错误信息
        GongyingshangEntity u = gongyingshangService.selectOne(new EntityWrapper<GongyingshangEntity>().eq("gongyingshangzhanghao", gongyingshang.getGongyingshangzhanghao()));
        if(u!=null) {
            return R.error("用户已存在");
        }
    	gongyingshang.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
		gongyingshang.setId(new Date().getTime());
        gongyingshangService.insert(gongyingshang);
        return R.ok().put("data",gongyingshang.getId());
    }





    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody GongyingshangEntity gongyingshang, HttpServletRequest request){
        //ValidatorUtils.validateEntity(gongyingshang);
        //验证字段唯一性，否则返回错误信息
        if(gongyingshangService.selectCount(new EntityWrapper<GongyingshangEntity>().ne("id", gongyingshang.getId()).eq("gongyingshangzhanghao", gongyingshang.getGongyingshangzhanghao()))>0) {
            return R.error("供应商账号已存在");
        }
        //全部更新
        gongyingshangService.updateById(gongyingshang);
        if(null!=gongyingshang.getGongyingshangzhanghao())
        {
            // 修改token
            TokenEntity tokenEntity = new TokenEntity();
            tokenEntity.setUsername(gongyingshang.getGongyingshangzhanghao());
            tokenService.update(tokenEntity, new EntityWrapper<TokenEntity>().eq("userid", gongyingshang.getId()));
        }
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        gongyingshangService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
    /**
     * 总数量
     */
    @RequestMapping("/count")
    public R count(@RequestParam Map<String, Object> params,GongyingshangEntity gongyingshang, HttpServletRequest request){
        EntityWrapper<GongyingshangEntity> ew = new EntityWrapper<GongyingshangEntity>();
        int count = gongyingshangService.selectCount(MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, gongyingshang), params), params));
        return R.ok().put("data", count);
    }
    








}
