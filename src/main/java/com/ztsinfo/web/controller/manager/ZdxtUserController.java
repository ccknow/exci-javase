package com.ztsinfo.web.controller.manager;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtUser;
import com.ztsinfo.manager.service.ZdxtUserService;
import com.ztsinfo.web.controller.base.BaseController;

/**
 *  用户管理控制器
 *  @date: 2017-02-22
 *  @author: Lee
 */
@Controller
@RequestMapping(value="/manager/user")
public class ZdxtUserController extends BaseController{

	@Autowired
	private ZdxtUserService zdxtUserService;
	
	@ResponseBody
	@RequestMapping("/get")
	public ZdxtUser get(String guid){
		return zdxtUserService.get(guid);
	}
	
	@ResponseBody
	@RequestMapping("/save")
	public int save(ZdxtUser zdxtUser){
		int ii = 0;
		if(StringUtil.isEmpty(zdxtUser.getGuid())){
			zdxtUser.setGuid(StringUtil.getUUID());
			zdxtUser.setCreateBy(getUserInfo().getUserCode());
			zdxtUser.setLastUpdateBy(getUserInfo().getUserCode());
			ii = zdxtUserService.save(zdxtUser);
		}else{
			ii = zdxtUserService.update(zdxtUser);
		}
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/list")
	public List<ZdxtUser> list(ZdxtUser zdxtUser){
		List<ZdxtUser> list=zdxtUserService.list(zdxtUser);
		for (ZdxtUser user : list) {
			if(user.getSex().equals("1")){
				user.setSex("男");
			}else if(user.getSex().equals("0")){
				user.setSex("女");
			}
		}
		return list;
	}
	
	@ResponseBody
	@RequestMapping("/delete")
	public int delete(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){
			return ii;
		}
		String array[] = guidArray.split(",");
		for (int i = 0; i < array.length; i++) {
			int mark = zdxtUserService.findAccount(array[i]);
			if (mark > 0) {
				return 2;
			}
		}
		ii = zdxtUserService.delete(array);
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/updateOb")
	public int updateOrderBy(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){ return ii; }
		String array[] = guidArray.split(",");
		List<ZdxtUser> userList = new ArrayList<ZdxtUser>();
		ZdxtUser user = null;
		for(int i=0; i<array.length; i++){
			user = new ZdxtUser();
			user.setOrderBy(i+1);
			user.setGuid(array[i]);
			userList.add(user);
		}
		zdxtUserService.batchUpdate(userList);
		return 1;
	}
}
