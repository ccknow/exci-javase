package com.ztsinfo.web.controller.manager;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtDepartment;
import com.ztsinfo.manager.entity.ZdxtOrg;
import com.ztsinfo.manager.entity.Ztree;
import com.ztsinfo.manager.service.ZdxtDepartmentService;
import com.ztsinfo.manager.service.ZdxtOrgService;
import com.ztsinfo.manager.service.ZdxtUserService;
import com.ztsinfo.web.controller.base.BaseController;


@Controller
@RequestMapping(value = "manager/department")
public class ZdxtDepartmentController extends BaseController {


	@Autowired
	private ZdxtDepartmentService zdxtDepartmentService;

	@Autowired
	private ZdxtOrgService zdxtOrgService;

	@Autowired
	private ZdxtUserService userService;

	@ResponseBody
	@RequestMapping("/listLoad")
	public List<Ztree> load(ZdxtDepartment zdxDepartment) {
		List<ZdxtDepartment> departmentlist = zdxtDepartmentService.list(zdxDepartment);
		List<Ztree> ztreeList = new ArrayList<Ztree>();
		ZdxtOrg org = new ZdxtOrg();
		org.setStatus("1");
		List<ZdxtOrg> orgList = zdxtOrgService.list(org);
		Ztree ztree = null;
		for (ZdxtOrg zo : orgList) {
			ztree = new Ztree();
			ztree.setId(zo.getGuid());
			ztree.setpId(zo.getParent());
			ztree.setName(zo.getOrgName());
			ztree.setFlag("org");
			ztree.setOpen(true);
			ztree.setIconOpen("images/zTreeimg/org.png");
			ztree.setIconClose("images/zTreeimg/org.png");
			ztree.setIcon("images/zTreeimg/org.png");
			ztreeList.add(ztree);
		}
		for (ZdxtDepartment zd : departmentlist) {
			ztree = new Ztree();
			if (zd.getParent().equals("0")) {
				ztree.setpId(zd.getOrganizationId());
			} else {
				ztree.setpId(zd.getParent());
			}
			ztree.setId(zd.getGuid());
			ztree.setName(zd.getDepName());
			ztree.setOpen(true);
			ztree.setIconOpen("images/zTreeimg/dep.png"); 
			ztree.setIconClose("images/zTreeimg/dep.png"); 
			ztree.setFlag("dep");
			ztree.setMessage(zd.getOrganizationId());
			ztreeList.add(ztree);
		}
		return ztreeList;
	}

	@ResponseBody
	@RequestMapping("/get")
	public ZdxtDepartment get(String guid) {
		return zdxtDepartmentService.get(guid);
	}

	@ResponseBody
	@RequestMapping("/getOrg")
	public ZdxtOrg getOrg(String guid) {
		return zdxtOrgService.get(guid);
	}

	@ResponseBody
	@RequestMapping("listParent")
	public List<ZdxtDepartment> listParent(String guid) {
		return zdxtDepartmentService.listParent(guid);
	}

	@ResponseBody
	@RequestMapping("/list")
	public List<ZdxtDepartment> list(ZdxtDepartment zdxDepartment) {
		List<ZdxtDepartment> list = zdxtDepartmentService.list(zdxDepartment);
		for (ZdxtDepartment zdxtDepartment : list) {
			if (StringUtil.isEmpty(zdxtDepartment.getDepPost())) {
				zdxtDepartment.setDepPost("");
			}
			if (StringUtil.isEmpty(zdxtDepartment.getDepManager())) {
				zdxtDepartment.setDepManager("");
			}
			if (StringUtil.isEmpty(zdxtDepartment.getOfficeTelephone())) {
				zdxtDepartment.setOfficeTelephone("");
			}
			if (StringUtil.isEmpty(zdxtDepartment.getMobile())) {
				zdxtDepartment.setMobile("");
			}
		}
		return list;
	}

	@ResponseBody
	@RequestMapping("/save")
	public int save(ZdxtDepartment zdxDepartment) {
		ZdxtDepartment zd = zdxtDepartmentService.getByCode(zdxDepartment.getDepCode());
		if(zd==null){
			zdxDepartment.setGuid(StringUtil.getUUID());
			zdxDepartment.setCreateBy(getUserInfo().getUserCode());
			if (StringUtil.isEmpty(zdxDepartment.getParent())) {
				zdxDepartment.setParent("0");
			}
			return zdxtDepartmentService.save(zdxDepartment);
		}
		return 2;
	}
	
	@ResponseBody
	@RequestMapping("/update")
	public int update(ZdxtDepartment zdxDepartment){
		return zdxtDepartmentService.update(zdxDepartment);
	} 

	@ResponseBody
	@RequestMapping("/delete")
	public int delete(String guidArray) {
		int ii = 0;
		if (StringUtil.isEmpty(guidArray)) {
			return ii;
		}
		String array[] = guidArray.split(",");
		for (int i = 0; i < array.length; i++) {
			int mark = zdxtDepartmentService.findParent(array[i]);
			int us = userService.findUser(array[i]);
			if (mark > 0) {
				return -2;
			}
			if (us > 0) {
				return -3;
			}
		}
		ii = zdxtDepartmentService.delete(array);
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/updateOb")
	public int updateOrderBy(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){ return ii; }
		String array[] = guidArray.split(",");
		List<ZdxtDepartment> depList = new ArrayList<ZdxtDepartment>();
		ZdxtDepartment dep = null;
		for(int i=0; i<array.length; i++){
			dep = new ZdxtDepartment();
			dep.setOrderBy(i+1);
			dep.setGuid(array[i]);
			depList.add(dep);
		}
		zdxtDepartmentService.batchUpdate(depList);
		return 1;
	}
}
