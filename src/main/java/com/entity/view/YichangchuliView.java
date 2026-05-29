package com.entity.view;

import com.entity.YichangchuliEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.utils.EncryptUtil;
 

/**
 * 异常处理
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2026-03-25 21:28:25
 */
@TableName("yichangchuli")
public class YichangchuliView  extends YichangchuliEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public YichangchuliView(){
	}
 
 	public YichangchuliView(YichangchuliEntity yichangchuliEntity){
 	try {
			BeanUtils.copyProperties(this, yichangchuliEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
