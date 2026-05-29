package com.dao;

import com.entity.CaigoushenqingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.CaigoushenqingVO;
import com.entity.view.CaigoushenqingView;


/**
 * 采购申请
 * 
 * @author 
 * @email 
 * @date 2026-03-25 21:28:24
 */
public interface CaigoushenqingDao extends BaseMapper<CaigoushenqingEntity> {
	
	List<CaigoushenqingVO> selectListVO(@Param("ew") Wrapper<CaigoushenqingEntity> wrapper);
	
	CaigoushenqingVO selectVO(@Param("ew") Wrapper<CaigoushenqingEntity> wrapper);
	
	List<CaigoushenqingView> selectListView(@Param("ew") Wrapper<CaigoushenqingEntity> wrapper);

	List<CaigoushenqingView> selectListView(Pagination page,@Param("ew") Wrapper<CaigoushenqingEntity> wrapper);

	
	CaigoushenqingView selectView(@Param("ew") Wrapper<CaigoushenqingEntity> wrapper);
	

}
