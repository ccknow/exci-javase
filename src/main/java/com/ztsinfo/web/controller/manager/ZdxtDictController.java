package com.ztsinfo.web.controller.manager;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtDict;
import com.ztsinfo.manager.service.ZdxtDictService;
import com.ztsinfo.web.cache.DictCache;
import com.ztsinfo.web.controller.base.BaseController;

/**
 *  字典管理控制器
 *  @ClassName: ZdxtDictController
 *  @date: 2017-02-25
 *  @author: Lee  
 */
@Controller
@RequestMapping(value="/manager/dict")
public class ZdxtDictController extends BaseController{

	@Autowired
	private ZdxtDictService zdxtDictService;
	
	@ResponseBody
	@RequestMapping("/list")
	public List<ZdxtDict> list(ZdxtDict zdxtDict){
		return zdxtDictService.list(zdxtDict);
	}
	
	@ResponseBody
	@RequestMapping("/get")
	public ZdxtDict get(String guid){
		return zdxtDictService.get(guid);
	}
	
	@ResponseBody
	@RequestMapping("/getCountByParent")
	public String countByParent(String parent){
		Integer count = zdxtDictService.getCountByParent(parent);
		String code = parent + StringUtil.fillStr(String.valueOf(++count), 3);
		return StringUtil.escapeHtml(code.trim());
	}
	
	@ResponseBody
	@RequestMapping("/save")
	public int save(ZdxtDict zdxtDict){
		int ii = 0;
		if(StringUtil.isEmpty(zdxtDict.getGuid())){
			ZdxtDict dict = zdxtDictService.getByCode(zdxtDict.getDictCode());
			if(dict!=null){
				return 2;
			}
			zdxtDict.setGuid(StringUtil.getUUID());
			zdxtDict.setCreateBy(getUserInfo().getUserCode());
			ii = zdxtDictService.save(zdxtDict);
		}else{
			ii = zdxtDictService.update(zdxtDict);
		}
		DictCache.putCache(zdxtDict.getParent());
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
		ii = zdxtDictService.delete(array);
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/updateOb")
	public int updateOrderBy(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){ return ii; }
		String array[] = guidArray.split(",");
		List<ZdxtDict> dictList = new ArrayList<ZdxtDict>();
		ZdxtDict dict = null;
		for(int i=0; i<array.length; i++){
			dict = new ZdxtDict();
			dict.setOrderBy(i+1);
			dict.setGuid(array[i]);
			dictList.add(dict);
		}
		zdxtDictService.batchUpdate(dictList);
		return 1;
	}
}
