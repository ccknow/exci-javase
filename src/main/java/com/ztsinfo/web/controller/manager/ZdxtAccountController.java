package com.ztsinfo.web.controller.manager;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ztsinfo.common.utils.Md5Util;
import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtRole;
import com.ztsinfo.manager.entity.ZdxtUser;
import com.ztsinfo.manager.entity.ZdxtUserRole;
import com.ztsinfo.manager.service.ZdxtAccountService;
import com.ztsinfo.manager.service.ZdxtRoleService;
import com.ztsinfo.manager.service.ZdxtUserRoleService;
import com.ztsinfo.manager.service.ZdxtUserService;
import com.ztsinfo.web.controller.base.BaseController;

/**
 *  账户管理控制器
 *  @date: 2017-02-22
 *  @author: Lee  
 */
@Controller
@RequestMapping(value="/manager/account")
public class ZdxtAccountController extends BaseController{

	@Autowired
	private ZdxtUserService zdxtUserService;
	
	@Autowired
	private ZdxtUserRoleService zdxtUserRoleService;
	
	@Autowired
	private ZdxtRoleService zdxtRoleService;
	
	@Autowired
	private ZdxtAccountService zdxtAccountService;
	
	@ResponseBody
	@RequestMapping("/list")
	public List<ZdxtUser> list(ZdxtUser zdxtUser){
		List<ZdxtUser> zulist = zdxtUserService.list(zdxtUser);
		for(ZdxtUser user : zulist) {
			if(user.getStatus().equals("0")){
				user.setStatus("<span class='font-color1'>使用中</span></td>");
			}else if(user.getStatus().equals("1")){
				user.setStatus("<span class='font-color2'>已停用</span>");
			}
		}
		return zulist;
	}
	
	@ResponseBody
	@RequestMapping("/get")
	public ZdxtUser get(String guid){
		return zdxtUserService.get(guid);
	}
	
	@ResponseBody
	@RequestMapping("/update")
	public int update(ZdxtUser zdxtUser){
		String oldUserCode=request().getParameter("oldUserCode");
		
		if(zdxtUser==null){
			return 0;
		}
		if(StringUtil.isEmpty(zdxtUser.getUserCode()) || StringUtil.isEmpty(zdxtUser.getPassword())){
			return 0;
		}
		//没有修改账户名,不需要做唯一校验，直接修改
		if(oldUserCode.equals(zdxtUser.getUserCode())){
			String password = Md5Util.MD5Encode(zdxtUser.getPassword(), "");
			zdxtUser.setPassword(password);
			//zdxtUser.setLastUpdateDate(new Date());
			zdxtUser.setLastUpdateBy(getUserInfo().getUserCode());
			int ii = zdxtUserService.updateAccount(zdxtUser);
			return ii;
		}else{
			ZdxtUser zu = zdxtUserService.getByCode(zdxtUser.getUserCode());
			if(zu==null){
				String password = Md5Util.MD5Encode(zdxtUser.getPassword(), "");
				zdxtUser.setPassword(password);
				//zdxtUser.setLastUpdateDate(new Date());
				zdxtUser.setLastUpdateBy(getUserInfo().getUserCode());
				int ii = zdxtUserService.updateAccount(zdxtUser);
				return ii;
			}else{
				return 2;
			}
		}
	}
	
	/**
	 * @param 主页面点击修改密码
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/updateChangePassword")
	public int changgepassword(String  password,String newPassword){
		//验证当前用户的密码是否正确
		password= Md5Util.MD5Encode(password, "");
		newPassword= Md5Util.MD5Encode(newPassword, "");
		ZdxtUser user=getUserInfo();
		String code=user.getUserCode();
		int i=zdxtAccountService.updatePwd(code, password, newPassword);
		if(i==0){
			return 0;
		}
		return 1;
	}
	
	@ResponseBody
	@RequestMapping("/getEmpower")
	public ZdxtUser getEmpower(String userId){
		ZdxtUser zuser = zdxtUserService.get(userId);
		ZdxtUserRole zur = new ZdxtUserRole();
		zur.setUserId(userId);
		zuser.setZurList(zdxtUserRoleService.list(zur));
		zuser.setRoleList(zdxtRoleService.list(new ZdxtRole()));
		return zuser;
	}
	
	@ResponseBody
	@RequestMapping("/saveEmpower")
	public int empower(String guid, String[] roleId, String userCode){
		int ii = 0;
		List<ZdxtUserRole> zurList = new ArrayList<ZdxtUserRole>();
		if(roleId !=null && roleId.length>0){
			String createBy = getUserInfo().getUserCode();
			ZdxtUserRole zur = null;
			for(String rid : roleId){
				zur = new ZdxtUserRole();
				zur.setGuid(StringUtil.getUUID());
				zur.setUserId(guid);
				zur.setRoleId(rid);
				zur.setCreateBy(createBy);
				zurList.add(zur);
			}
		}
		
		if(userCode != null && !userCode.equals("")){
			ii = zdxtUserRoleService.batchSave(guid, zurList);
		}
		
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/delete")
	public int delete(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){
			return ii;
		}
		String array[] = guidArray.split(",");
		ii = zdxtUserService.delete(array);
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/updatePassword")
	public int updatePassword(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){
			return ii;
		}
		String array[] = guidArray.split(",");
		String guids="";
		for(int i=0;i<array.length;i++){
			if(i==array.length-1){
				guids+="'"+array[i]+"'";
			}else{
				guids+="'"+array[i]+"',";
			}
		}
		ii = zdxtUserService.updatePassword(guids);
		return ii;
	}
}
