package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DingdanjieshouEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DingdanjieshouVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DingdanjieshouView;


/**
 * 订单接收
 *
 * @author 
 * @email 
 * @date 2026-03-25 21:28:25
 */
public interface DingdanjieshouService extends IService<DingdanjieshouEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DingdanjieshouVO> selectListVO(Wrapper<DingdanjieshouEntity> wrapper);
   	
   	DingdanjieshouVO selectVO(@Param("ew") Wrapper<DingdanjieshouEntity> wrapper);
   	
   	List<DingdanjieshouView> selectListView(Wrapper<DingdanjieshouEntity> wrapper);
   	
   	DingdanjieshouView selectView(@Param("ew") Wrapper<DingdanjieshouEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DingdanjieshouEntity> wrapper);

   	

}

