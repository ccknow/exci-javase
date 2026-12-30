package com.ztsinfo.web.controller.manager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtMenu;
import com.ztsinfo.manager.entity.ZdxtRole;
import com.ztsinfo.manager.entity.ZdxtRoleMenu;
import com.ztsinfo.manager.entity.Ztree;
import com.ztsinfo.manager.service.ZdxtMenuService;
import com.ztsinfo.manager.service.ZdxtRoleMenuService;
import com.ztsinfo.manager.service.ZdxtRoleService;
import com.ztsinfo.web.controller.base.BaseController;

/**
 *  角色管理控制器
 *  @date: 2017-03-15
 *  @author: Lee
 */

@Controller
@RequestMapping(value="/manager/role")
public class ZdxtRoleController extends BaseController{

	@Autowired
	private ZdxtRoleService zdxtRoleService;
	
	@Autowired
	private ZdxtMenuService zdxtMenuService;
	
	@Autowired
	private ZdxtRoleMenuService zdxtRoleMenuService;
	
	@ResponseBody
	@RequestMapping("/list")
	public List<ZdxtRole> list(ZdxtRole zdxtRole){
		return zdxtRoleService.list(zdxtRole);
	}
	
	@ResponseBody
	@RequestMapping("/get")
	public ZdxtRole get(String guid){
		return zdxtRoleService.get(guid);
	}
	
	@ResponseBody
	@RequestMapping("/save")
	public int save(ZdxtRole zdxtRole){
		int ii = 0;
		String oldRoleCode=request().getParameter("oldRoleCode");
		if(StringUtil.isEmpty(zdxtRole.getGuid())){
			zdxtRole.setGuid(StringUtil.getUUID());
			zdxtRole.setCreateBy(getUserInfo().getCreateBy());
			zdxtRole.setOrganizationId(getUserInfo().getOrganizationId());
			int count=zdxtRoleService.getCount(zdxtRole.getRoleCode());
			if(count>0){
				return 2;
			}else {
				ii = zdxtRoleService.save(zdxtRole);
			}
		}else{
			//角色编号没有修，不需要验证唯一性知道修改
			if(oldRoleCode.equals(zdxtRole.getRoleCode())){
				ii = zdxtRoleService.update(zdxtRole);
			}else{
				int count=zdxtRoleService.getCount(zdxtRole.getRoleCode());
				if(count>0){
					return 2;
				}else {
					ii = zdxtRoleService.update(zdxtRole);
				}
			}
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
		ii = zdxtRoleService.delete(array);
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/saveEmpower")
	public int saveEmpower(String roleId, String inSystem, String menuStr){
		int ii = 0;
		if(StringUtil.isEmpty(roleId)){
			return ii;
		}
		String[] menuArray = null;
		if(menuStr.indexOf(",")>=0){
			menuArray = menuStr.split(",");
		}
		List<ZdxtRoleMenu> zrmList = new ArrayList<ZdxtRoleMenu>();
		if(menuArray!=null && menuArray.length>0){
			if(StringUtil.isEmpty(inSystem)){
				inSystem = "";
			}
			ZdxtRoleMenu zm = null;
			for(String mGuid : menuArray){
				zm = new ZdxtRoleMenu();
				zm.setGuid(StringUtil.getUUID());
				zm.setRoleId(roleId);
				zm.setMenuId(mGuid);
				zm.setInSystem(inSystem);
				zm.setCreateBy(getUserInfo().getUserCode());
				zm.setCreateDate(getUserInfo().getCreateDate());
				zrmList.add(zm);
			}
		}
		return zdxtRoleMenuService.batchSave(roleId, inSystem, zrmList);
	}
	
	@ResponseBody
	@RequestMapping("/ajaxMenu")
	public List<ZdxtMenu> ajaxMenu(ZdxtMenu zdxtMenu){
		return zdxtMenuService.list(zdxtMenu);
	}
	
	/*点击左边的角色初始化右边数据*/
	@ResponseBody
	@RequestMapping("/getLoadFunc")
	public Map<String, Object> loadFunc(String roleId, String menuId){
		Map<String, Object> objMap = new HashMap<String, Object>();
		ZdxtMenu zdtMenu=new ZdxtMenu();
		zdtMenu.setParent(menuId);
		List<ZdxtMenu> zfList = null;
		if(StringUtil.isEmpty(menuId)){
			ZdxtMenu zmenu = new ZdxtMenu();
			zmenu.setBelongSystem(0);
			zfList = zdxtMenuService.listAdminMenu(zmenu);
		}else{
			zfList = zdxtMenuService.listParentDesc(zdtMenu);
		}
		List<Ztree> ztreeList = new ArrayList<Ztree>();
		Ztree ztree = null;
		for(ZdxtMenu zf : zfList){
			ztree = new Ztree();
			ztree.setId(zf.getGuid());
			ztree.setpId(zf.getParent());
			ztree.setName(zf.getMfName());
			ztree.setOpen(true);
			ztreeList.add(ztree);
		}
		objMap.put("ztree", ztreeList);
		ZdxtRoleMenu zrf = new ZdxtRoleMenu();
		zrf.setRoleId(roleId);
		zrf.setInSystem(menuId);
		List<ZdxtRoleMenu> zrfList = zdxtRoleMenuService.list(zrf);
		objMap.put("func", zrfList);
		return objMap;
	}
	
	@ResponseBody
	@RequestMapping("/updateOb")
	public int updateOrderBy(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){ return ii; }
		String array[] = guidArray.split(",");
		List<ZdxtRole> roleList = new ArrayList<ZdxtRole>();
		ZdxtRole role = null;
		for(int i=0; i<array.length; i++){
			role = new ZdxtRole();
			role.setOrderBy(i+1);
			role.setGuid(array[i]);
			roleList.add(role);
		}
		return zdxtRoleService.batchUpdate(roleList);
	}
	
}
