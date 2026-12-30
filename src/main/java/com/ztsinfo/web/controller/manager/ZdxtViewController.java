package com.ztsinfo.web.controller.manager;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtTableColumn;
import com.ztsinfo.manager.entity.ZdxtView;
import com.ztsinfo.manager.service.ZdxtTableColumnService;
import com.ztsinfo.manager.service.ZdxtViewService;
import com.ztsinfo.web.controller.base.BaseController;

/**
 *  视图管理控制器
 *  @ClassName: ZdxtViewController
 *  @date: 2017-03-25
 *  @author: Lee
 */
@Controller
@RequestMapping(value="/manager/view")
public class ZdxtViewController extends BaseController{

	@Autowired
	private ZdxtViewService zdxtViewService;
	@Autowired
	private ZdxtTableColumnService zdxtTableColumnService;
	
	@ResponseBody
	@RequestMapping("/get")
	public ZdxtView get(String guid){
		return zdxtViewService.get(guid);
	}
	
	@ResponseBody
	@RequestMapping("/save")
	public int save(ZdxtView zdxtView){
		
		int ii = 0;
		if(StringUtil.isEmpty(zdxtView.getGuid())){
			ZdxtView view = zdxtViewService.getByCode(zdxtView.getViewCode());
			if(view != null){
				return 3;
			}
			zdxtView.setGuid(StringUtil.getUUID());
			zdxtView.setCreateBy(getUserInfo().getUserCode());
			zdxtView.setOrganizationId(getUserInfo().getOrganizationId());
			zdxtView.setStatus("0");
			ii = zdxtViewService.saveAndCreateTable(zdxtView);
		}else{
			ii = zdxtViewService.update(zdxtView);
		}
		
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/list")
	public List<ZdxtView> list(ZdxtView zdxtView){
		return zdxtViewService.list(zdxtView);
	}
	
	@ResponseBody
	@RequestMapping("/delete")
	public int delete(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){
			return ii;
		}
		String array[] = guidArray.split(",");
		ii = zdxtViewService.deleteDataAndView(array);
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/printLine")
	public int printLine(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){
			return ii;
		}
		String array[] = guidArray.split(",");
		ii = zdxtViewService.deleteDataAndView(array);
		return ii;
	}
	@ResponseBody
	@RequestMapping("/listTableColumn")
	public List<ZdxtTableColumn> viewListColumn(String tableId){
		ZdxtTableColumn  zdxtTableColumn =new ZdxtTableColumn();
		zdxtTableColumn.setTableId(tableId);
		return zdxtTableColumnService.list(zdxtTableColumn);
	}
}
