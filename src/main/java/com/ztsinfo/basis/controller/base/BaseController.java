package com.ztsinfo.basis.controller.base;

import java.util.HashMap;

import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.ztsinfo.manager.entity.ZdxtMenu;
import com.ztsinfo.manager.entity.ZdxtUser;

/**
 * controller layer basis class
 * @date 2017-02-14
 * @author Lee  
 */
public class BaseController {
	
	public HttpServletRequest request(){
		return ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest();
	}
	
	/** 获取 Session */
	public Object getSession(String name) {
		return request().getSession().getAttribute(name);
	}

	/** 设置 Session */
	public void setSession(String name, Object value) {
		request().getSession().setAttribute(name, value);
	}
	
	/** 删除 Session */
	public void removeSession(String name) {
		request().getSession().removeAttribute(name);
	}
	
	/** 获得IP */
	public String getIpAddr() {
		String ip = request().getHeader("x-forwarded-for"); 
		if(ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) { 
			ip = request().getHeader("Proxy-Client-IP"); 
		} 
		if(ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) { 
			ip = request().getHeader("WL-Proxy-Client-IP"); 
		} 
		if(ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) { 
			ip = request().getRemoteAddr(); 
		} 
		return ip; 
	}
	
	public String getProjectBasePath(){
		String path = request().getContextPath();
		return request().getScheme()+"://"+request().getServerName()+":"+request().getServerPort()+path+"/";
	}
	
	/** 获取当前登录用户信息 */
	public ZdxtUser getUserInfo() {
		return (ZdxtUser) getSession("userInfo");
	}
	
	public Map<String, String> authData(List<ZdxtMenu> authList) {
		if(authList == null){
			return null;
		}
		Map<String, String> authMap = new HashMap<String, String>();
		for(ZdxtMenu menu : authList){
			if(menu.getIsMenuBtn() == 0){
				authMap.put(menu.getGuid(), "");
			}
		}
		for(ZdxtMenu menu : authList){
			if(menu.getIsMenuBtn() == 0){
				continue;
			}
			if(authMap.containsKey(menu.getParent())){
				String authStr = authMap.get(menu.getParent());
				if(StringUtils.isEmpty(authStr)){
					authStr += menu.getGuid();
				}else{
					authStr += "|" + menu.getGuid();
				}
				authMap.put(menu.getParent(), authStr);
			}
		}
		return authMap;
	}
}
