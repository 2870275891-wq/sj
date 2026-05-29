package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.utils.PageUtils;
import com.entity.CaigoushenqingEntity;
import java.util.List;
import java.util.Map;
import com.entity.vo.CaigoushenqingVO;
import org.apache.ibatis.annotations.Param;
import com.entity.view.CaigoushenqingView;


/**
 * 采购申请
 *
 * @author 
 * @email 
 * @date 2026-03-25 21:28:24
 */
public interface CaigoushenqingService extends IService<CaigoushenqingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CaigoushenqingVO> selectListVO(Wrapper<CaigoushenqingEntity> wrapper);
   	
   	CaigoushenqingVO selectVO(@Param("ew") Wrapper<CaigoushenqingEntity> wrapper);
   	
   	List<CaigoushenqingView> selectListView(Wrapper<CaigoushenqingEntity> wrapper);
   	
   	CaigoushenqingView selectView(@Param("ew") Wrapper<CaigoushenqingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<CaigoushenqingEntity> wrapper);

   	

}

