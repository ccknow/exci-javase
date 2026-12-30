package com.ztsinfo.web.controller.manager;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtOrg;
import com.ztsinfo.manager.entity.Ztree;
import com.ztsinfo.manager.service.ZdxtDepartmentService;
import com.ztsinfo.manager.service.ZdxtOrgService;
import com.ztsinfo.web.controller.base.BaseController;

@Controller
@RequestMapping(value="manager/org")
public class ZdxtOrgController extends BaseController{
	
	@Autowired
	private ZdxtOrgService zdxtOrgService;
	
	@Autowired
	private ZdxtDepartmentService departmentService;
	
	@ResponseBody
	@RequestMapping("/listLoad")
	public List<Ztree> load(ZdxtOrg zdxtOrg){
		List<ZdxtOrg> orglist = zdxtOrgService.list(zdxtOrg);
		List<Ztree> ztreeList = new ArrayList<Ztree>();
		Ztree ztree = null;
		for(ZdxtOrg zo : orglist){
			ztree = new Ztree();
			ztree.setId(zo.getGuid());
			ztree.setpId(zo.getParent());
			ztree.setName(zo.getOrgName());
			ztree.setOpen(true);
			ztree.setIconOpen("images/zTreeimg/org.png");
			ztree.setIconClose("images/zTreeimg/org.png"); 
			ztree.setIcon("images/zTreeimg/org.png");
			ztreeList.add(ztree);
		}
		return ztreeList;
	}
	
	@ResponseBody
	@RequestMapping("/listParent")
	public List<ZdxtOrg> listParent(String guid){
		return zdxtOrgService.listParent(guid);
	}
	
	@ResponseBody
	@RequestMapping("/list")
	public List<ZdxtOrg> list(ZdxtOrg zdxtOrg){
		return zdxtOrgService.list(zdxtOrg);
	}
	
	@ResponseBody
	@RequestMapping("/get")
	public ZdxtOrg get(String guid){
		return zdxtOrgService.get(guid);
	}
	
	@ResponseBody
	@RequestMapping("/save")
	public int save(ZdxtOrg zdxtOrg){
		ZdxtOrg zo = zdxtOrgService.getByCode(zdxtOrg.getOrgCode());
		if(zo==null){
			zdxtOrg.setGuid(StringUtil.getUUID());
			zdxtOrg.setCreateBy(getUserInfo().getUserCode());
			if(StringUtil.isEmpty(zdxtOrg.getParent())){
				zdxtOrg.setParent("0");
			}
			return zdxtOrgService.save(zdxtOrg);
		}
		return 2;
	}

	@ResponseBody
	@RequestMapping("/update")
	public int update(ZdxtOrg zdxtOrg){
		return zdxtOrgService.update(zdxtOrg);
	} 
	
	@ResponseBody
	@RequestMapping("/delete")
	public int delete(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){
			return ii;
		}
		String array[] = guidArray.split(",");
		for(int i=0; i<array.length; i++){
			int mark = zdxtOrgService.findParent(array[i]);
			int org = departmentService.findOrg(array[i]);
			if(mark>0){
				return -2;
			}
			if(org>0){
				return -3;
			}
		}
		ii = zdxtOrgService.delete(array);
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/updateOb")
	public int updateOrderBy(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){ return ii; }
		String array[] = guidArray.split(",");
		List<ZdxtOrg> orgList = new ArrayList<ZdxtOrg>();
		ZdxtOrg zdxtOrg = null;
		for(int i=0; i<array.length; i++){
			zdxtOrg = new ZdxtOrg();
			zdxtOrg.setOrderBy(i+1);
			zdxtOrg.setGuid(array[i]);
			orgList.add(zdxtOrg);
		}
		zdxtOrgService.batchUpdate(orgList);
		return 1;
	}
}
