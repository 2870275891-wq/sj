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


import com.dao.CaigoushenqingDao;
import com.entity.CaigoushenqingEntity;
import com.service.CaigoushenqingService;
import com.entity.vo.CaigoushenqingVO;
import com.entity.view.CaigoushenqingView;

@Service("caigoushenqingService")
public class CaigoushenqingServiceImpl extends ServiceImpl<CaigoushenqingDao, CaigoushenqingEntity> implements CaigoushenqingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CaigoushenqingEntity> page = this.selectPage(
                new Query<CaigoushenqingEntity>(params).getPage(),
                new EntityWrapper<CaigoushenqingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<CaigoushenqingEntity> wrapper) {
		  Page<CaigoushenqingView> page =new Query<CaigoushenqingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<CaigoushenqingVO> selectListVO(Wrapper<CaigoushenqingEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public CaigoushenqingVO selectVO(Wrapper<CaigoushenqingEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<CaigoushenqingView> selectListView(Wrapper<CaigoushenqingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public CaigoushenqingView selectView(Wrapper<CaigoushenqingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
