package com.ztsinfo.web.controller.login;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import com.ztsinfo.manager.entity.ZdxtDepartment;
import com.ztsinfo.manager.entity.ZdxtMenu;
import com.ztsinfo.manager.entity.ZdxtUser;
import com.ztsinfo.manager.entity.ZdxtUserRole;
import com.ztsinfo.manager.service.ZdxtDepartmentService;
import com.ztsinfo.manager.service.ZdxtMenuService;
import com.ztsinfo.manager.service.ZdxtUserRoleService;
import com.ztsinfo.manager.service.ZdxtUserService;
import com.ztsinfo.web.controller.base.BaseController;
import com.ztsinfo.web.core.SystemProperties;

/**
 * 登录控制器
 * @date: 2017-02-22
 * @author Lee  
 */
@Controller
public class LoginController extends BaseController{
	
	@Autowired
	private ZdxtUserService zdxtUserService;
	
	@Autowired
	private ZdxtDepartmentService zdxtDepartmentService;
	
	@Autowired
	private ZdxtUserRoleService zdxtUserRoleService;
	
	@Autowired
	private ZdxtMenuService zdxtMenuService;
	
	@RequestMapping("/toLogin")
	public String tologin(){
		return "login";
	}
	
	/** 登录方法  */
	@RequestMapping("/login")
	public String login(){
		//long maxControl = Runtime.getRuntime().maxMemory();//获取虚拟机可以控制的最大内存数量  
		//long currentUse = Runtime.getRuntime().totalMemory();//获取虚拟机当前已使用的内存数量  

		String ssoName = request().getRemoteUser();
		try{
			ZdxtUser userInfo = zdxtUserService.getByCode(ssoName);
			ZdxtDepartment zdxtDep = zdxtDepartmentService.get(userInfo.getDepartmentId());
			if(zdxtDep != null){
				userInfo.setDepartmentName(zdxtDep.getDepName());
				userInfo.setOrganizationId(zdxtDep.getOrganizationId());
				userInfo.setOrganizationName(zdxtDep.getOrganizationName());
			}
			ZdxtUserRole zur = new ZdxtUserRole();
			zur.setUserId(userInfo.getGuid());
			userInfo.setZurList(zdxtUserRoleService.list(zur));
			if(ssoName.equals("admin")){
				userInfo.setDepartmentName("管理员部门");
				userInfo.setOrganizationId("adminorg888888");
				userInfo.setOrganizationName("管理员机构");
				ZdxtMenu zmenu = new ZdxtMenu();
				zmenu.setBelongSystem(0);
				userInfo.setAuthList(zdxtMenuService.listAdminMenu(zmenu));
			}else{
				userInfo.setAuthList(zdxtMenuService.listMenuByUserId(userInfo.getGuid()));
			}
			setSession("userInfo", userInfo);
			return "platform/plat";
		}catch(Exception ex){
			request().setAttribute("msg", "error");
			ex.printStackTrace();
		}
		return "login";
	}
	
	/** 去支撑平台   */
	@RequestMapping("/toplat")
	public String toplat(){
		ZdxtUser user = (ZdxtUser) getUserInfo();
		if(user==null){
			return "login";
		}
		return "platform/plat";
	}
	
	/** 去业务平台   */
	@RequestMapping("/tobusiness")
	public String tobusiness(){
		ZdxtUser user = (ZdxtUser) getUserInfo();
		if(user==null){
			return "login";
		}
		return "framework/main";
	}
	
	/** SSO单点退出   */
	@RequestMapping("/exit")
	public String exit(){
		removeSession("userInfo");
		String returnRit = SystemProperties.getCasLogoutPath();
		return "redirect:"+returnRit+"?service="+getProjectBasePath();
	}
	
}
