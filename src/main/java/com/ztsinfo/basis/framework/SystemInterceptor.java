package com.ztsinfo.basis.framework;

import java.util.Enumeration;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtUser;
import com.ztsinfo.basis.controller.base.BaseController;

/**
 * 系统拦载器
 * @date: 2017-02-22
 * @author: Lee
 */
public class SystemInterceptor extends BaseController implements HandlerInterceptor{
	
	/** 执行业务处理前控制方法  */
    public boolean preHandle(HttpServletRequest request,
            HttpServletResponse response, Object handler) throws Exception {
    	
    	/** 验证token  */
//    	String token = request.getParameter("token");
//    	String sessionId = Base64Util.encode(request.getSession().getId().getBytes());
//    	if(StringUtil.isEmpty(token) || !token.equals(sessionId)){
//    		return false;
//    	}
    	
//    	String requestUrl = request.getServletPath();
//    	int subegin = requestUrl.lastIndexOf("/");
//    	String mname = requestUrl.substring((subegin+1), requestUrl.length());
//    	/** 防止归档文件下载  */
//    	if(mname.indexOf(".")>=0){
//    		return false;
//    	}
    	
    	/** 验证用户是否登录  */
    	ZdxtUser userInfo = (ZdxtUser)request.getSession().getAttribute("userInfo");
    	if(userInfo == null){
    		System.out.println("================用户为空");
    		return false;
    	}
    	String requestUrl = request.getServletPath();
    	String modelName = requestUrl.substring(requestUrl.lastIndexOf("/")+1, requestUrl.length());
    	String copyModel = modelName.substring(0, 6);
    	
    	/** 权限验证  */
    	String mGuid = request.getParameter("mGuid");
    	@SuppressWarnings("unchecked")
		Map<String, String> menuMap = (Map<String, String>) getSession("authValidate");
    	if(mGuid == null || !menuMap.containsKey(mGuid)){
    		System.out.println("================无栏目权限");
    		return false;
    	}
    	
    	if(copyModel.indexOf("save") >= 0 || copyModel.indexOf("update") >= 0 
    			|| copyModel.indexOf("delete") >= 0){
    		String fGuid = request.getParameter("fGuid");
    		if(fGuid == null){
    			System.out.println("================功能编号为空");
        		return false;
        	}
    		String authStr = menuMap.get(mGuid);
        	if(StringUtil.isEmpty(authStr) || authStr.indexOf(fGuid) < 0){
        		System.out.println("================无功能权限");
        		return false;
        	}
    	}
    	
//    	ZdxtLog zdxtLog = new ZdxtLog();
//    	zdxtLog.setGuid(StringUtil.getUUID());
//    	zdxtLog.setLogSystem("");
//    	zdxtLog.setLogMenu("");
//    	zdxtLog.setRequestUrl(request.getServletPath());
//    	zdxtLog.setUserId(userInfo.getGuid());
//    	zdxtLog.setUserCode(userInfo.getUserCode());
//    	zdxtLog.setUserName(userInfo.getUserName());
//    	zdxtLog.setDepCode("");
//    	zdxtLog.setDepName(userInfo.getDepartmentName());
//    	zdxtLog.setOrgId("");
//    	zdxtLog.setLogDate(new Date());
//    	zdxtLog.setContent("");
    	//LogCache.saveLog(zdxtLog);
    	System.out.println("================成功通过");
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
