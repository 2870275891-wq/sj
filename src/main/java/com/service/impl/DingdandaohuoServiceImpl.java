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


import com.dao.DingdandaohuoDao;
import com.entity.DingdandaohuoEntity;
import com.service.DingdandaohuoService;
import com.entity.vo.DingdandaohuoVO;
import com.entity.view.DingdandaohuoView;

@Service("dingdandaohuoService")
public class DingdandaohuoServiceImpl extends ServiceImpl<DingdandaohuoDao, DingdandaohuoEntity> implements DingdandaohuoService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DingdandaohuoEntity> page = this.selectPage(
                new Query<DingdandaohuoEntity>(params).getPage(),
                new EntityWrapper<DingdandaohuoEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DingdandaohuoEntity> wrapper) {
		  Page<DingdandaohuoView> page =new Query<DingdandaohuoView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

    
    @Override
	public List<DingdandaohuoVO> selectListVO(Wrapper<DingdandaohuoEntity> wrapper) {
 		return baseMapper.selectListVO(wrapper);
	}
	
	@Override
	public DingdandaohuoVO selectVO(Wrapper<DingdandaohuoEntity> wrapper) {
 		return baseMapper.selectVO(wrapper);
	}
	
	@Override
	public List<DingdandaohuoView> selectListView(Wrapper<DingdandaohuoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DingdandaohuoView selectView(Wrapper<DingdandaohuoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
