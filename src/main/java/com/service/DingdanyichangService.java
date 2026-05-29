package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DingdanyichangEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DingdanyichangVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DingdanyichangView;


/**
 * 订单异常
 *
 * @author 
 * @email 
 * @date 2026-03-25 21:28:25
 */
public interface DingdanyichangService extends IService<DingdanyichangEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DingdanyichangVO> selectListVO(Wrapper<DingdanyichangEntity> wrapper);
   	
   	DingdanyichangVO selectVO(@Param("ew") Wrapper<DingdanyichangEntity> wrapper);
   	
   	List<DingdanyichangView> selectListView(Wrapper<DingdanyichangEntity> wrapper);
   	
   	DingdanyichangView selectView(@Param("ew") Wrapper<DingdanyichangEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DingdanyichangEntity> wrapper);

   	

}

