package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.DingdandaohuoEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.DingdandaohuoVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.DingdandaohuoView;


/**
 * 订单到货
 *
 * @author 
 * @email 
 * @date 2026-03-25 21:28:25
 */
public interface DingdandaohuoService extends IService<DingdandaohuoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DingdandaohuoVO> selectListVO(Wrapper<DingdandaohuoEntity> wrapper);
   	
   	DingdandaohuoVO selectVO(@Param("ew") Wrapper<DingdandaohuoEntity> wrapper);
   	
   	List<DingdandaohuoView> selectListView(Wrapper<DingdandaohuoEntity> wrapper);
   	
   	DingdandaohuoView selectView(@Param("ew") Wrapper<DingdandaohuoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DingdandaohuoEntity> wrapper);

   	

}

