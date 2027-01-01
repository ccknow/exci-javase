package com.ztsinfo.basis.controller.allAjPackage;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ztsinfo.model.entity.ZdxtResult;
import com.ztsinfo.model.service.ZdxtModelService;
import com.ztsinfo.basis.controller.base.BaseController;


@Controller
@RequestMapping(value="/basis/aj_fxy")
public class aj_fxyController extends BaseController{

	@Autowired
	private ZdxtModelService zdxtModelService;
	
	@ResponseBody
	@RequestMapping("/getXh")
	public String getXh(){
		String obj="0";
		String sql="select max(a_xh) maxXh from aj_fxy";   
		
		ZdxtResult result = zdxtModelService.selectBySql(sql);
		Object data = result.getData();
		if(data!=null){
			List<Map<String,Object>> list =(List<Map<String,Object>>)data; 
			if(!list.isEmpty()&&list.size()!=0&&list.get(0)!=null){
				Map<String, Object> map = list.get(0);
				obj= map.get("MAXXH").toString();
			}
		}
		return obj;
	}
	
	/**
	 * 根据guid修改状态 风险源
	 * @param aguid
	 * @return
	 */
	@ResponseBody
	@RequestMapping("/allUpdateViewfxy")
	public String allUpdateViewfxy(String aguid){
		String sql="update AJ_FXY set A_READSTATUS='已读' where guid ='"+aguid+"'";
		zdxtModelService.updateAll(sql);
		return "0";
	}
	@ResponseBody
	@RequestMapping("/updateViewfxystatus")
	public String updateViewfxystatus(String aguid){
		String sql="update AJ_FXY set A_STATUS='暂存' where guid ='"+aguid+"'";
		zdxtModelService.updateAll(sql);
		return "0";
	}
	
}
