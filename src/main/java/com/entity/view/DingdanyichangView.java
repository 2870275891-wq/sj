package com.entity.view;

import com.entity.DingdanyichangEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 订单异常
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-25 21:28:25
 */
@TableName("dingdanyichang")
public class DingdanyichangView  extends DingdanyichangEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public DingdanyichangView(){
	}
 
 	public DingdanyichangView(DingdanyichangEntity dingdanyichangEntity){
 	try {
			BeanUtils.copyProperties(this, dingdanyichangEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
