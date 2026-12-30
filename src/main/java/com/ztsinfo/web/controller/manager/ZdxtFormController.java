package com.ztsinfo.web.controller.manager;

import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.io.FileUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtForm;
import com.ztsinfo.manager.entity.ZdxtMenu;
import com.ztsinfo.manager.entity.Ztree;
import com.ztsinfo.manager.service.ZdxtFormService;
import com.ztsinfo.manager.service.ZdxtMenuService;
import com.ztsinfo.web.controller.base.BaseController;
import com.ztsinfo.web.core.SystemProperties;

/**
 *  表单管理控制器
 *  @ClassName: ZdxtFormController
 *  @date: 2017-04-05
 *  @author: Lee  
 */
@Controller
@RequestMapping(value="/manager/form")
public class ZdxtFormController extends BaseController{
	
	private static final String FORMPATH = "manager/form/form_list";
	
	private static final String GUID = "001007";

	@Autowired
	private ZdxtFormService zdxtFormService;
	
	@Autowired
	private ZdxtMenuService zdxtMenuService;
	
	@ResponseBody
	@RequestMapping("/listParent")
	public List<ZdxtMenu> listParent(ZdxtMenu zdxtMenu) {
		List<ZdxtMenu> list = zdxtMenuService.list(zdxtMenu);
		for (ZdxtMenu zdxtMenu2 : list) {
			if (StringUtil.isEmpty(zdxtMenu2.getRemark())) {
				zdxtMenu2.setRemark("");
			}
		}
		return list;
	}
	
	@ResponseBody
	@RequestMapping("/list")
	public List<ZdxtForm> list(ZdxtForm zdxtForm){
		if(zdxtForm.getFormCode()!=null&&zdxtForm.getFormCode().length()>0){
			zdxtForm.setFormCode((zdxtForm.getFormCode().trim()));
		}
		if(zdxtForm.getFormName()!=null&&zdxtForm.getFormName().length()>0){
			zdxtForm.setFormName((zdxtForm.getFormName().trim()));
		}
		if(zdxtForm.getGuid()!=null&&zdxtForm.getGuid().length()>0){
			zdxtForm.setGuid((zdxtForm.getGuid().trim()));
		}
		List<ZdxtForm> zdxtFormList = zdxtFormService.list(zdxtForm);
		return zdxtFormList;
	}
	
	@ResponseBody
	@RequestMapping("/listTree")
	public List<ZdxtForm> listTree(String guid){
		List<ZdxtForm> zdxtFormListAll = new ArrayList<ZdxtForm>();
		
		List<ZdxtMenu> zdxtMenuList = zdxtMenuService.listTree(guid);
		for(ZdxtMenu zdxtMenu:zdxtMenuList){
			String formId = zdxtMenu.getGuid();		
			List<ZdxtForm> ZdxtFormList = zdxtFormService.listTree(formId);
			zdxtFormListAll.addAll(ZdxtFormList);
		}
		return zdxtFormListAll;
	}
	
	@ResponseBody
	@RequestMapping("/get")
	public ZdxtForm get(String guid){
		return zdxtFormService.get(guid);
	}
	
	@ResponseBody
	@RequestMapping("/save")
	public int save(ZdxtForm zdxtForm){
		ZdxtForm zf = zdxtFormService.getByCode(zdxtForm.getFormCode());
		if(zf == null){
			if(StringUtil.isEmpty(zdxtForm.getGuid())){
				zdxtForm.setGuid(StringUtil.getUUID());
				zdxtForm.setCreateBy(getUserInfo().getUserCode());
				zdxtForm.setOrganizationId(getUserInfo().getOrganizationId());
				zdxtForm.setOrderBy(0);
				zdxtForm.setFormId("");
				zdxtForm.setBelongSystem("");
				return zdxtFormService.save(zdxtForm);
			}else{
				return zdxtFormService.update(zdxtForm);
			}
		}
		return 2;
	}
	
	@ResponseBody
	@RequestMapping("/delete")
	public int delete(String guidArray){
		int ii = 0;
		if(StringUtil.isEmpty(guidArray)){
			return ii;
		}
		String array[] = guidArray.split(",");
		ii = zdxtFormService.delete(array);
		return ii;
	}
	
	//表单上传
	@ResponseBody
	@RequestMapping("/updateUpload")
	public int upload(@RequestParam("files") MultipartFile files, String guid){
		int ii = 0;
		//String requestPath = request.getSession().getServletContext().getRealPath("/");
		//String localPath = Constants.PICTURE_LOCATION +"/";
		String filePath =SystemProperties.getFileUrl();
		File file = new File(filePath);         
		if (!file.exists()){
			file.mkdirs();
		}
		if(files!=null && !files.isEmpty()){
//			ZdxtForm zdxtForm = zdxtFormService.get(guid);
//			if(zdxtForm!=null && !StringUtil.isEmpty(zdxtForm.getFormId())){
//				String guidPath = filePath + zdxtForm.getFormId();
//				File oldFile=new File(guidPath);
//				if (oldFile.exists() && oldFile.isDirectory()) {		
//					oldFile.delete();
//				}
//			}
			ZdxtForm zform = new ZdxtForm();
			zform.setGuid(guid);
			File tfile = null;
			String fileName = files.getOriginalFilename();/*.substring(files.getOriginalFilename().lastIndexOf("."))*/;
			//不修改名称
			/*String filesPath = guid +suffix;*/
			zform.setFormId(fileName);
        	tfile = new File(filePath + fileName);
        	try {
        		FileUtils.copyInputStreamToFile(files.getInputStream(), tfile);
        	} catch (Exception e) {
        		e.printStackTrace();
        	}
        	ii = zdxtFormService.updateFormId(zform);
		}
//		URL str = this.getClass().getResource("/");
//		URL str1 = this.getClass().getClassLoader().getResource("");
//		System.out.println(DataXml.getModelUpload(request));
//		System.out.println(str1);
		//System.out.println(this.getServletContext().getRealPath("/"));
//		if(files==null){ return ii; }
//		String[] path = UploadUtil.upLoad(request, files, "", "");
//		for(int i=0; i<path.length; i++){
//			System.out.println(path[i]);
//		}
		return ii;
	}
	
//	@ResponseBody
//	@RequestMapping("/updateDown")
//	public ZdxtResult down(String guid){
//		ZdxtResult zdxtResult = new ZdxtResult();
//		if(StringUtil.isEmpty(guid)){
//			return zdxtResult;
//		}
//		ZdxtForm zdxtForm = zdxtFormService.get(guid);
//		if(zdxtForm==null){return zdxtResult;}
//		if(StringUtil.isEmpty(zdxtForm.getFormId())){ return zdxtResult;}
//		String htmlType = SystemProperties.getHtmlUrlType();
//		String htmlUrl = SystemProperties.getHtmlUrl();
//		String html = "";
//		if(!StringUtil.isEmpty(htmlType) && htmlType.equals("1")){
//			html = HtmlUtil.localHtml(htmlUrl, zdxtForm.getFormId());
//		}else if(!StringUtil.isEmpty(htmlType) && htmlType.equals("2")){
//			html = HtmlUtil.localHtml(htmlUrl, zdxtForm.getFormId());
//		}
//		//String formHtml = Constants.PICTURE_LOCATION +"/"+zdxtForm.getFormId();
//		zdxtResult.setMsg(html);
//		return zdxtResult;
//	}
	
	//表单下载
	@RequestMapping("/download")
	public String download(String guid, HttpServletResponse response){
		String fileName="";
		if(!StringUtil.isEmpty(guid)){
			ZdxtForm zdxtForm = zdxtFormService.get(guid);
			fileName =zdxtForm.getFormId();
			String path =SystemProperties.getFileUrl();
			File file = new File(path + "\\" + fileName);
			if(!file.exists()){
				request().setAttribute("message", "找不到相关文件资源");
				request().setAttribute("path", FORMPATH);
				request().setAttribute("guid", GUID);
				return "wrong/no-source";
			}
			try {
				response.setHeader("content-disposition", "attachment;filename="+URLEncoder.encode(fileName, "UTF-8"));
				FileInputStream in = new FileInputStream(path + "\\" + fileName);
				OutputStream out = response.getOutputStream();
				byte buffer[] = new byte[1024];
				int len = 0;
				while((len=in.read(buffer))>0){
					out.write(buffer, 0, len);
				}
				in.close();
				out.close();
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return null;
	}
	
	@ResponseBody
	@RequestMapping("/loadMenu")
	public List<Ztree> loadMenu(){
		ZdxtMenu zdxtMenu = new ZdxtMenu();
		zdxtMenu.setStatus("0");
		List<ZdxtMenu> menuList = zdxtMenuService.list(zdxtMenu);
		List<Ztree> ztreeList = new ArrayList<Ztree>();
		Ztree ztree = null;
		for (ZdxtMenu menu : menuList) {
			ztree = new Ztree();
			ztree.setId(menu.getGuid());
			ztree.setpId(menu.getParent());
			ztree.setName(menu.getMfName());
			ztree.setOpen(true);
			ztreeList.add(ztree);
		}
		return ztreeList;
	}
}
