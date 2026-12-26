package com.ztsinfo.web.framework;

import java.util.Date;
import java.util.Enumeration;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtLog;
import com.ztsinfo.manager.entity.ZdxtUser;
import com.ztsinfo.web.controller.base.BaseController;

/**
 * 系统拦载器
 * @ClassName: SystemInterceptor
 * @date: 2017-02-22
 * @author: Lee
 */
public class SystemInterceptor extends BaseController implements HandlerInterceptor{
	
	public final String [] marray = {"lis", "get", "sav", "upd", "del", "loa", "aja", "upl"};
	
	/** 执行业务处理前控制方法  */
    public boolean preHandle(HttpServletRequest request,
            HttpServletResponse response, Object handler) throws Exception {
    	
    	/** 验证token  */
//    	String token = request.getParameter("token");
//    	String sessionId = Base64Util.encode(request.getSession().getId().getBytes());
//    	if(StringUtil.isEmpty(token) || !token.equals(sessionId)){
//    		return false;
//    	}
    	
    	String requestUrl = request.getServletPath();
    	int subegin = requestUrl.lastIndexOf("/");
    	String mname = requestUrl.substring((subegin+1), requestUrl.length());
    	/** 防止归档文件下载  */
    	if(mname.indexOf(".")>=0){
    		return false;
    	}
    	
    	/** 验证用户是否登录  */
    	ZdxtUser userInfo = (ZdxtUser)request.getSession().getAttribute("userInfo");
    	if(userInfo==null){
    		return false;
    	}
    	
    	String methodName = requestUrl.substring((subegin+1), (subegin+4));
    	if(methodName.equals(marray[0]) || methodName.equals(marray[1]) 
    			|| methodName.equals(marray[5]) || methodName.equals(marray[6])){
    		if(validateXssChar(request)){
    			return false;
    		}
    	}
    	
    	ZdxtLog zdxtLog = new ZdxtLog();
    	zdxtLog.setGuid(StringUtil.getUUID());
    	zdxtLog.setLogSystem("");
    	zdxtLog.setLogMenu("");
    	zdxtLog.setRequestUrl(request.getServletPath());
    	zdxtLog.setUserId(userInfo.getGuid());
    	zdxtLog.setUserCode(userInfo.getUserCode());
    	zdxtLog.setUserName(userInfo.getUserName());
    	zdxtLog.setDepCode("");
    	zdxtLog.setDepName(userInfo.getDepartmentName());
    	zdxtLog.setOrgId("");
    	zdxtLog.setLogDate(new Date());
    	zdxtLog.setContent("");
    	//LogCache.saveLog(zdxtLog);
    	return true;
    }
    
    /** 执行业务处理后控制方法  */
	public void postHandle(HttpServletRequest request, HttpServletResponse response,
			Object arg2, ModelAndView arg3) throws Exception {
		
	}
	
	/** 页面渲染完成后控制方法  */
	public void afterCompletion(HttpServletRequest request,
			HttpServletResponse response, Object arg2, Exception arg3)
			throws Exception {
		
	}
	
	public boolean validateXssChar(HttpServletRequest request){
		Enumeration<String> paramNames = request.getParameterNames();
		boolean flag = false;
		while (paramNames.hasMoreElements()) {
			//String paramName = (String)paramNames.nextElement();
			//String value = request.getParameter(paramName);
//			if(XSSInjection.isIncludeXssChar(value)){
//				flag = true;
//				break;
//			}
		} 
		return flag;
	}
}
