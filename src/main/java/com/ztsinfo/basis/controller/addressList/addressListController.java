package com.ztsinfo.basis.controller.addressList;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtDepartment;
import com.ztsinfo.manager.entity.ZdxtDict;
import com.ztsinfo.manager.entity.ZdxtOrg;
import com.ztsinfo.manager.entity.Ztree;
import com.ztsinfo.manager.service.ZdxtDepartmentService;
import com.ztsinfo.manager.service.ZdxtOrgService;
import com.ztsinfo.model.entity.ZdxtResult;
import com.ztsinfo.model.service.AddressOrgService;
import com.ztsinfo.model.service.ZdxtModelService;
import com.ztsinfo.basis.controller.base.BaseController;


@Controller
@RequestMapping("addressList")
public class addressListController extends BaseController{
	@Autowired
	private ZdxtDepartmentService zdxtDepartmentService;

	@Autowired
	private ZdxtOrgService zdxtOrgService;
	@Resource
	private ZdxtModelService zdxtModelService;
	@Resource
	private AddressOrgService addressOrgService;
	
	@ResponseBody
	@RequestMapping("/loadOrgTree")
	public List<Ztree> checkOrgTree(){
		ZdxtResult result=zdxtModelService.selectBySql("select * from zd_org order by org_order");
		List<Ztree> ztreeList = new ArrayList<Ztree>();
		Ztree ztree = null;
		if(result.getData()!=null){
			List<Map> list=(List<Map>)result.getData();
			for (Map map : list) {
				ztree=new Ztree();
				String  guid=map.get("GUID")==null?"":(String)map.get("GUID");
				String pid=map.get("PARENT_ID")==null?"":(String)map.get("PARENT_ID");
				String orgName=map.get("ORG_NAME")==null?"":(String)map.get("ORG_NAME");
				ztree.setId(guid);
				ztree.setpId(pid);
				ztree.setName(orgName);
				ztree.setOpen(true);
				ztree.setIconOpen("images/ztree/org.png");
				ztree.setIconClose("images/ztree/org.png"); 
				ztree.setIcon("images/ztree/org.png");
				ztreeList.add(ztree);
			}
		}
		return ztreeList;
	}
	
	@ResponseBody
	@RequestMapping("/loadDeptTree")
	public List<Ztree> checkDeptTree(){
		ZdxtResult result=zdxtModelService.selectBySql("select * from zd_org order by org_order");
		ZdxtResult resultDept=zdxtModelService.selectBySql("select * from zd_bm");
		List<Ztree> ztreeList = new ArrayList<Ztree>();
		Ztree ztree = null;
		if(result.getData()!=null){
			List<Map> list=(List<Map>)result.getData();
			List<Map> listDept=(List<Map>)resultDept.getData();
			for (Map map : list) {
				ztree=new Ztree();
				String  guid=map.get("GUID")==null?"":(String)map.get("GUID");
				String pid=map.get("PARENT_ID")==null?"":(String)map.get("PARENT_ID");
				String orgName=map.get("ORG_NAME")==null?"":(String)map.get("ORG_NAME");
				ztree.setId(guid);
				ztree.setpId(pid);
				ztree.setName(orgName);
				ztree.setOpen(true);
				ztree.setIconOpen("images/ztree/org.png");
				ztree.setIconClose("images/ztree/org.png"); 
				ztree.setIcon("images/ztree/org.png");
				ztree.setFlag("org");
				ztreeList.add(ztree);
			}
			for (Map map : listDept) {
				ztree=new Ztree();
				String  guid=map.get("GUID")==null?"":(String)map.get("GUID");
				String pid=map.get("PARENT_ID")==null?"":(String)map.get("PARENT_ID");
				String deptName=map.get("DEPT_NAME")==null?"":(String)map.get("DEPT_NAME");
				String orgid=map.get("ORG_ID")==null?"":(String)map.get("ORG_ID");
				if ("".equals(pid)) {
					ztree.setpId(orgid);
				} else {
					ztree.setpId(pid);
				}
				ztree.setId(guid);
				ztree.setName(deptName);
				ztree.setOpen(true);
				ztree.setIconOpen("images/ztree/dep.png");
				ztree.setIconClose("images/ztree/dep.png"); 
				ztree.setIcon("images/ztree/dep.png");
				ztree.setFlag("dept");
				ztree.setMessage(orgid);
				ztreeList.add(ztree);
			}
		}
		return ztreeList;
	}
	
	
	@ResponseBody
	@RequestMapping("/delete")
	public ZdxtResult delete(String guidArray,String flag){		
		ZdxtResult result=new ZdxtResult();
		/*是删除机构，就判断他下面是否有机构和部门*/
		if("org".equals(flag)){			
			String  countOrg="select  (select  count(guid) from zd_org where parent_id  in ('"+guidArray+"'))as orgSon " +
			",(select  count(guid) from zd_bm where org_id  in ('"+guidArray+"')) as deptSon  from dual";
			result=zdxtModelService.selectBySql(countOrg);
		/*是删除部门，就判断他下面是否有人员和部门*/
		}else{
			String  countOrg="select  (select  count(guid) from zd_bm where PARENT_ID  in ('"+guidArray+"'))as deptSon " +
					",(select  count(guid) from addressbook where U_DEPT_ID  in ('"+guidArray+"')) as userSon  from dual";
			result=zdxtModelService.selectBySql(countOrg);
		}
		return result;
	}
	
	
	@ResponseBody
	@RequestMapping("/load")
	public List<Ztree> load(ZdxtDepartment zdxDepartment) {
		List<ZdxtDepartment> departmentlist = zdxtDepartmentService.list(zdxDepartment);
		List<Ztree> ztreeList = new ArrayList<Ztree>();
		List<ZdxtOrg> orgList = zdxtOrgService.list(null);
		Ztree ztree = null;
		for (ZdxtOrg zo : orgList) {
			ztree = new Ztree();
			ztree.setId(zo.getGuid());
			ztree.setpId(zo.getParent());
			ztree.setName(zo.getOrgName());
			ztree.setFlag("org");
			ztree.setOpen(true);
			ztree.setIconOpen("images/ztree/org.png"); 
			ztree.setIconClose("images/ztree/org.png"); 
			ztree.setIcon("images/ztree/org.png");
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
			ztree.setIconOpen("images/ztree/dep.png");
			ztree.setIconClose("images/ztree/dep.png"); 
			ztree.setIcon("images/ztree/dep.png");
			ztree.setFlag("dep");
			ztree.setMessage(zd.getOrganizationId());
			ztreeList.add(ztree);
		}
		return ztreeList;
	}
	
	@ResponseBody
	@RequestMapping("/checkUser")
	public ZdxtResult checkUser(String guid){
		ZdxtResult result=zdxtModelService.selectBySql("select * from zdxt_user where DEPARTMENT_ID='"+guid+"'");
		return result;
	}
	
	
	@ResponseBody
	@RequestMapping("/orderList")
	public ZdxtResult list(String orgId){
	String sql="select * from zd_org ? order by org_order";
		if(StringUtil.isEmpty(orgId)){
			sql=sql.replace("?", "where parent_id is null ");			
		}else{
			sql=sql.replace("?", "where parent_id  ='"+orgId+"'");	  
		}		
		ZdxtResult result=zdxtModelService.selectBySql(sql);
		return  result;
	}
	
	@ResponseBody
	@RequestMapping("/saveOrder")
	public int saveOrder(String guids){
		return addressOrgService.saveOrgOrder(guids);

	}

}
