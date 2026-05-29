package com.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.utils.PageUtils;
import com.utils.Query;


import com.dao.DingdanyichangDao;
import com.entity.DingdanyichangEntity;
import com.service.DingdanyichangService;
import com.entity.vo.DingdanyichangVO;
import com.entity.view.DingdanyichangView;

@Service("dingdanyichangService")
public class DingdanyichangServiceImpl extends ServiceImpl<DingdanyichangDao, DingdanyichangEntity> implements DingdanyichangService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DingdanyichangEntity> page = this.selectPage(
                new Query<DingdanyichangEntity>(params).getPage(),
                new EntityWrapper<DingdanyichangEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DingdanyichangEntity> wrapper) {
		  Page<DingdanyichangView> page =new Query<DingdanyichangView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DingdanyichangVO> selectListVO(Wrapper<DingdanyichangEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DingdanyichangVO selectVO(Wrapper<DingdanyichangEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DingdanyichangView> selectListView(Wrapper<DingdanyichangEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DingdanyichangView selectView(Wrapper<DingdanyichangEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
