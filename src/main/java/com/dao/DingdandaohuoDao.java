package com.dao;

import com.entity.DingdandaohuoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.vo.DingdandaohuoVO;
import com.entity.view.DingdandaohuoView;


/**
 * 订单到货
 * 
 * @author 
 * @email 
 * @date 2026-03-25 21:28:25
 */
public interface DingdandaohuoDao extends BaseMapper<DingdandaohuoEntity> {
	
	List<DingdandaohuoVO> selectListVO(@Param("ew") Wrapper<DingdandaohuoEntity> wrapper);
	
	DingdandaohuoVO selectVO(@Param("ew") Wrapper<DingdandaohuoEntity> wrapper);
	
	List<DingdandaohuoView> selectListView(@Param("ew") Wrapper<DingdandaohuoEntity> wrapper);

	List<DingdandaohuoView> selectListView(Pagination page,@Param("ew") Wrapper<DingdandaohuoEntity> wrapper);

	
	DingdandaohuoView selectView(@Param("ew") Wrapper<DingdandaohuoEntity> wrapper);
	

}
