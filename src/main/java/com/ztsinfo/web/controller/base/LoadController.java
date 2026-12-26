package com.ztsinfo.web.controller.base;

import java.io.File;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ztsinfo.manager.entity.ZdxtUser;

/**
 *  登录权限加载控制器
 *  @ClassName: LoadController
 *  @date: 2017-03-27
 *  @author Lee  
 */
@Controller
@RequestMapping("manager/load")
public class LoadController extends BaseController{
	
	@ResponseBody
	@RequestMapping("/loadUser")
	public ZdxtUser loadUser(){
		ZdxtUser user = getUserInfo();
		if(user==null){
			return null;
		}
		return user;
	}
	
	@ResponseBody
	@RequestMapping(value="/loadName", produces="text/html;charset=UTF-8")
	public String loadName(){
		ZdxtUser user = getUserInfo();
		if(user==null){
			return "";
		}
		return user.getUserName();
	}
	
	/** 加载支持平台后台管理界面HTML */
	@RequestMapping("/loadHtml")
	public String list(String url, String guid){
		if(getUserInfo()==null || checkUserRequestHtml(guid)){
			return "platform/authority";
		}
		String htmlUrl = "html/" + url +".html";
		String fileUrl = getProjectBasePath() + htmlUrl;
		File file = new File(fileUrl);
		if(file.exists()){
			return "platform/authority";
		}
		request().setAttribute("htmlUrl", htmlUrl);
		request().setAttribute("guid", guid);
		return "base";
	}
}
