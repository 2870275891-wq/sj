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


import com.dao.DingdanjieshouDao;
import com.entity.DingdanjieshouEntity;
import com.service.DingdanjieshouService;
import com.entity.vo.DingdanjieshouVO;
import com.entity.view.DingdanjieshouView;

@Service("dingdanjieshouService")
public class DingdanjieshouServiceImpl extends ServiceImpl<DingdanjieshouDao, DingdanjieshouEntity> implements DingdanjieshouService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DingdanjieshouEntity> page = this.selectPage(
                new Query<DingdanjieshouEntity>(params).getPage(),
                new EntityWrapper<DingdanjieshouEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DingdanjieshouEntity> wrapper) {
		  Page<DingdanjieshouView> page =new Query<DingdanjieshouView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DingdanjieshouVO> selectListVO(Wrapper<DingdanjieshouEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DingdanjieshouVO selectVO(Wrapper<DingdanjieshouEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DingdanjieshouView> selectListView(Wrapper<DingdanjieshouEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DingdanjieshouView selectView(Wrapper<DingdanjieshouEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
