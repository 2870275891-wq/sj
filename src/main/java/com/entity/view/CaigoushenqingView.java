package com.entity.view;

import com.entity.CaigoushenqingEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 采购申请
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-25 21:28:24
 */
@TableName("caigoushenqing")
public class CaigoushenqingView  extends CaigoushenqingEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public CaigoushenqingView(){
	}
 
 	public CaigoushenqingView(CaigoushenqingEntity caigoushenqingEntity){
 	try {
			BeanUtils.copyProperties(this, caigoushenqingEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
