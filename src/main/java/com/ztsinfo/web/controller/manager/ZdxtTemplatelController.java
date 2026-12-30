package com.ztsinfo.web.controller.manager;

import java.io.File;
import java.util.List;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtTemplate;
import com.ztsinfo.manager.entity.ZdxtTemplateType;
import com.ztsinfo.manager.service.ZdxtTemplateService;
import com.ztsinfo.manager.service.ZdxtTemplateTypeService;
import com.ztsinfo.web.controller.base.BaseController;
import com.ztsinfo.web.core.SystemProperties;

/**
 *  模板管理控制器
 *  @date: 2017-05-03
 *  @author: ltt  
 */
@Controller
@RequestMapping(value="/manager/template")
public class ZdxtTemplatelController extends BaseController{

	@Autowired
	private ZdxtTemplateService zdxtTemplateService;
	
	@Autowired 
	private ZdxtTemplateTypeService zdxtTemplateTypeService;
	
	@ResponseBody
	@RequestMapping("/listType")
	public List<ZdxtTemplateType> list(ZdxtTemplateType zdxtTemplateType){
		if(zdxtTemplateType.gettCode()==""){
			zdxtTemplateType.settCode(null);
		}
		List<ZdxtTemplateType> list=zdxtTemplateTypeService.list(zdxtTemplateType);
		return list;
	}
	
	@ResponseBody
	@RequestMapping("/list")
	public List<ZdxtTemplate> list(ZdxtTemplate zdxtTemplate){
		zdxtTemplate.settCode(zdxtTemplate.gettId());
		zdxtTemplate.settId(null);
		List<ZdxtTemplate> list=zdxtTemplateService.list(zdxtTemplate);
		return list;
	}
	
	@ResponseBody
	@RequestMapping("/get")
	public ZdxtTemplate get(String guid){
		return zdxtTemplateService.get(guid);
	}
	
	@ResponseBody
	@RequestMapping("/getType")
	public ZdxtTemplateType getType(String guid){
		return zdxtTemplateTypeService.get(guid);
	}
	@ResponseBody
	@RequestMapping("/saveType")
	public int save(ZdxtTemplateType zdxtTemplateType){
		int ii = 0;
		if(StringUtil.isEmpty(zdxtTemplateType.getGuid())){
			ZdxtTemplateType templateType = zdxtTemplateTypeService.getByCode(zdxtTemplateType.gettCode());
			if(templateType!=null){
				return 2;
			}
			zdxtTemplateType.setGuid(StringUtil.getUUID());
			ii = zdxtTemplateTypeService.save(zdxtTemplateType);
		}else{
			ii = zdxtTemplateTypeService.update(zdxtTemplateType);
		}
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/save")
	public int save(ZdxtTemplate zdxtTemplate){
		int ii = 0;
		if(StringUtil.isEmpty(zdxtTemplate.getGuid())){
			zdxtTemplate.setGuid(StringUtil.getUUID());
			zdxtTemplate.setCreateBy(getUserInfo().getUserName());	//需调用获取当前用户方法
			zdxtTemplate.settId("");
			zdxtTemplate.settFileName("");
			ii = zdxtTemplateService.save(zdxtTemplate);
		}else{
			ii = zdxtTemplateService.update(zdxtTemplate);
		}
		return ii;
	}
	
	@ResponseBody
	@RequestMapping("/updateUpload")
	public int upload(@RequestParam("files") MultipartFile files, String guid){
		ZdxtTemplate zdxtTemplate =new ZdxtTemplate();
		//根据模板的id 获取类型表的路径
		ZdxtTemplateType ttype=  zdxtTemplateTypeService.getByCode(zdxtTemplateService.get(guid).gettCode());
		int ii = 0;
		String fileName = files.getOriginalFilename();
		String type=fileName.substring(fileName.lastIndexOf("."),fileName.length());
		zdxtTemplate.setGuid(guid);
		zdxtTemplate.settFileName(fileName);
		zdxtTemplate.settId(StringUtil.getUUID()+type);
		ii = zdxtTemplateService.updateFormId(zdxtTemplate);
		String filePath = SystemProperties.getTemplateUrl()+ttype.gettDirectory();
		File file = new File(filePath);         
		if (!file.exists()){
			file.mkdirs();
		}
		if(files!=null && !files.isEmpty()){

			File tfile = null;
			
        	tfile = new File(filePath +"/"+ StringUtil.getUUID()+type);
        	try {
        		FileUtils.copyInputStreamToFile(files.getInputStream(), tfile);
        	} catch (Exception e) {
        		e.printStackTrace();
        	}
        	
		}
		return ii;
	}

	@ResponseBody
	@RequestMapping("/deleteType")
	public int deleteType(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){
			return ii;
		}
		String array[] = guidArray.split(",");
		for(int i=0;i<array.length;i++){
			String tCode=zdxtTemplateTypeService.gettCodeByGuid(array[i]);
			List<ZdxtTemplate> zdxtTemplate= zdxtTemplateService.getByCode(tCode);
			if(zdxtTemplate.size()!=0){
				return -1;
			}
		}
		ii = zdxtTemplateTypeService.delete(array);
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
		ii = zdxtTemplateService.delete(array);
		return ii;
	}
}
