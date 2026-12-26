package com.ztsinfo.web.controller.base;

import java.util.List;
import javax.servlet.http.HttpServletRequest;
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
	
	public boolean checkUserRequestHtml(String menuId){
		ZdxtUser user = getUserInfo();
		boolean flag = true;
		if(user==null){ return flag;}
		List<ZdxtMenu> zmList = user.getAuthList();
		if(zmList==null || zmList.size()<=0){ return flag; }
		for(ZdxtMenu zm : zmList){
			if(zm.getGuid().equals(menuId)){
				flag = false;
				break;
			}
		}
		return flag;
	}
}
