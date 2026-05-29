package com.dao;

import com.entity.DingdanyichangEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DingdanyichangVO;
import com.entity.view.DingdanyichangView;


/**
 * 订单异常
 * 
 * @author 
 * @email 
 * @date 2026-03-25 21:28:25
 */
public interface DingdanyichangDao extends BaseMapper<DingdanyichangEntity> {
	
	List<DingdanyichangVO> selectListVO(@Param("ew") Wrapper<DingdanyichangEntity> wrapper);
	
	DingdanyichangVO selectVO(@Param("ew") Wrapper<DingdanyichangEntity> wrapper);
	
	List<DingdanyichangView> selectListView(@Param("ew") Wrapper<DingdanyichangEntity> wrapper);

	List<DingdanyichangView> selectListView(Pagination page,@Param("ew") Wrapper<DingdanyichangEntity> wrapper);

	
	DingdanyichangView selectView(@Param("ew") Wrapper<DingdanyichangEntity> wrapper);
	

}
