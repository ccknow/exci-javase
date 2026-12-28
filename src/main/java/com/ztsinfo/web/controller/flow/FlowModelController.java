package com.ztsinfo.web.controller.flow;

import java.util.Date;
import java.util.List;

import com.ztsinfo.common.utils.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ztsinfo.flow.engine.common.FlowXml;
import com.ztsinfo.flow.engine.core.Resolver;
import com.ztsinfo.flow.entity.FlowModel;
import com.ztsinfo.flow.entity.ModelNode;
import com.ztsinfo.flow.service.FlowModelService;
import com.ztsinfo.manager.entity.ZdxtUser;
import com.ztsinfo.web.controller.base.BaseController;

/**
 *  flow model controller
 *  @date: 2017-06-27
 *  @author: Lee  
 */
@Controller
@RequestMapping(value="/flow/model")
public class FlowModelController extends BaseController{
	
	@Autowired
	private FlowModelService flowModelService;

	@ResponseBody
	@RequestMapping("/list")
	public List<FlowModel> list(FlowModel flowModel){
		return flowModelService.list(flowModel);
	}

	@ResponseBody
	@RequestMapping("/get")
	public FlowModel get(String guid){
		FlowModel flowModel = flowModelService.get(guid);
		return flowModel;
	}
	
	@ResponseBody
	@RequestMapping("/save")
	public int save(FlowModel flowModel){
		FlowModel fmodel = flowModelService.getByCode(flowModel.getModelCode());
		if(fmodel != null){
			return 2;
		}
		flowModel.setGuid(StringUtil.getUUID());
		ZdxtUser zdxtUser = getUserInfo();
		flowModel.setCreateBy(zdxtUser.getUserCode());
		flowModel.setCreateName(zdxtUser.getUserName());
		flowModel.setOrganizationId(zdxtUser.getOrganizationId());
		return flowModelService.save(flowModel);
	}
	
	@ResponseBody
	@RequestMapping("/update")
	public int update(FlowModel flowModel){
		if(flowModel ==null || StringUtil.isEmpty(flowModel.getGuid())){
			return 0;
		}
		ZdxtUser zdxtUser = getUserInfo();
		flowModel.setLastUpdateBy(zdxtUser.getUserCode());
		flowModel.setLastUpdateName(zdxtUser.getUserName());
		flowModel.setLastUpdateDate(new Date());
		flowModel.setOrganizationId(zdxtUser.getOrganizationId());
		return flowModelService.update(flowModel);
	}
	
	@ResponseBody
	@RequestMapping("/updateFlow")
	public int updateFlow(FlowModel flowModel){
		String xml = new FlowXml(flowModel.getFlowJson()).jsonToXml();
		List<ModelNode> nodeList = new Resolver(xml).xmlToModelNodeList(flowModel.getGuid());
		flowModel.setNodeList(nodeList);
		return flowModelService.updateFlow(flowModel);
	}
	
	@ResponseBody
	@RequestMapping("/updateStatus")
	public int updateStatus(FlowModel flowModel){
		if(flowModel ==null || StringUtil.isEmpty(flowModel.getGuid())){
			return 0;
		}
		return flowModelService.update(flowModel);
	}
}
