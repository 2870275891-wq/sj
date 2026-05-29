package com.entity.view;

import com.entity.DingdanjieshouEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 订单接收
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-25 21:28:25
 */
@TableName("dingdanjieshou")
public class DingdanjieshouView  extends DingdanjieshouEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DingdanjieshouView(){
	}
 
 	public DingdanjieshouView(DingdanjieshouEntity dingdanjieshouEntity){
 	try {
			BeanUtils.copyProperties(this, dingdanjieshouEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
