package com.dao;

import com.entity.DingdanjieshouEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DingdanjieshouVO;
import com.entity.view.DingdanjieshouView;


/**
 * 订单接收
 * 
 * @author 
 * @email 
 * @date 2026-03-25 21:28:25
 */
public interface DingdanjieshouDao extends BaseMapper<DingdanjieshouEntity> {
	
	List<DingdanjieshouVO> selectListVO(@Param("ew") Wrapper<DingdanjieshouEntity> wrapper);
	
	DingdanjieshouVO selectVO(@Param("ew") Wrapper<DingdanjieshouEntity> wrapper);
	
	List<DingdanjieshouView> selectListView(@Param("ew") Wrapper<DingdanjieshouEntity> wrapper);

	List<DingdanjieshouView> selectListView(Pagination page,@Param("ew") Wrapper<DingdanjieshouEntity> wrapper);

	
	DingdanjieshouView selectView(@Param("ew") Wrapper<DingdanjieshouEntity> wrapper);
	

}
