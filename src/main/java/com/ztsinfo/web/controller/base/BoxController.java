package com.ztsinfo.web.controller.base;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.flow.entity.FlowForm;
import com.ztsinfo.flow.entity.FlowModel;
import com.ztsinfo.flow.service.FlowFormService;
import com.ztsinfo.flow.service.FlowModelService;
import com.ztsinfo.manager.entity.ZdxtDict;
import com.ztsinfo.manager.entity.ZdxtForm;
import com.ztsinfo.manager.entity.ZdxtOrg;
import com.ztsinfo.manager.entity.ZdxtRole;
import com.ztsinfo.manager.entity.ZdxtTable;
import com.ztsinfo.manager.entity.ZdxtUser;
import com.ztsinfo.manager.entity.ZdxtView;
import com.ztsinfo.manager.entity.Ztree;
import com.ztsinfo.manager.service.ZdxtDictService;
import com.ztsinfo.manager.service.ZdxtFormService;
import com.ztsinfo.manager.service.ZdxtOrgService;
import com.ztsinfo.manager.service.ZdxtRoleService;
import com.ztsinfo.manager.service.ZdxtTableService;
import com.ztsinfo.manager.service.ZdxtUserService;
import com.ztsinfo.manager.service.ZdxtViewService;
import com.ztsinfo.web.core.SystemProperties;

/**
 * 系统选择弹出框控制器入口
 * @date: 2017-03-16
 * @author Lee  
 */
@Controller
@RequestMapping(value="/box")
public class BoxController {
	
	@Autowired
	private ZdxtFormService zdxtFormService;
	
	@Autowired
	private ZdxtUserService zdxtUserService;
	
	@Autowired
	private ZdxtRoleService zdxtRoleService;
	
	@Autowired
	private ZdxtOrgService zdxtOrgService;
	
	@Autowired
	private ZdxtDictService zdxtDictService;
	
	@Autowired
	private ZdxtTableService zdxtTableService;
	
	@Autowired
	private ZdxtViewService zdxtViewService;
	
	@Autowired
	private FlowFormService flowFormService;
	
	@Autowired
	private FlowModelService flowModelService;
	
	@ResponseBody
	@RequestMapping("user/list")
	public List<ZdxtUser> user(ZdxtUser zdxtUser){
		zdxtUser.setStatus("0");
		String sexary[] = new String[]{"女", "男"};
		List<ZdxtUser> zuList = zdxtUserService.list(zdxtUser);
		for (ZdxtUser zu : zuList) {
			zu.setSex(sexary[Integer.parseInt(zu.getSex())]);
		}
		return zuList;
	}
	
	@ResponseBody
	@RequestMapping("role/list")
	public List<ZdxtRole> role(ZdxtRole zdxtRole){
		return zdxtRoleService.list(zdxtRole);
	}
	
	@ResponseBody
	@RequestMapping("org/list")
	public List<Ztree> org(ZdxtOrg zdxtOrg){
		List<ZdxtOrg> orglist = zdxtOrgService.list(zdxtOrg);
		List<Ztree> ztreeList = new ArrayList<Ztree>();
		Ztree ztree = null;
		for(ZdxtOrg zo : orglist){
			ztree = new Ztree();
			ztree.setId(zo.getGuid());
			ztree.setpId(zo.getParent());
			ztree.setName(zo.getOrgName());
			ztree.setOpen(true);
			ztreeList.add(ztree);
		}
		return ztreeList;
	}
	
	@ResponseBody
	@RequestMapping("dict/list")
	public List<ZdxtDict> dict(ZdxtDict zdxtDict){
		zdxtDict.setParent("");
		return zdxtDictService.list(zdxtDict);
	}
	
	@ResponseBody
	@RequestMapping("table/list")
	public List<ZdxtTable> table(ZdxtTable zdxtTable){
		zdxtTable.setStatus("0");
		return zdxtTableService.list(zdxtTable);
	}
	
	@ResponseBody
	@RequestMapping("form/list")
	List<ZdxtForm> form(ZdxtForm zdxtForm){
		return zdxtFormService.list(zdxtForm);
	}
	
	@ResponseBody
	@RequestMapping("flow/list")
	List<FlowForm> form(FlowForm flowForm){
		List<FlowForm> flow = flowFormService.list(flowForm);
		for(FlowForm flo : flow){
			if(!StringUtil.isEmpty(flo.getFormUrl())){
				flo.setFormUrl(SystemProperties.getFlowFileUrl()+flo.getFormUrl());				
			}
		}
		return flow;
	}
	@ResponseBody
	@RequestMapping("view/list")
	public List<ZdxtView> view(ZdxtView zdxtView){
		zdxtView.setStatus("0");
		return zdxtViewService.list(zdxtView);
	}
	
	@ResponseBody
	@RequestMapping("flowModel/list")
	List<FlowModel> form(FlowModel flowModel){
		flowModel.setStatus(1);
		return flowModelService.list(flowModel);
	}
}
