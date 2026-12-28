package com.ztsinfo.web.controller.flow;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.Date;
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
import com.ztsinfo.flow.entity.FlowForm;
import com.ztsinfo.flow.service.FlowFormService;
import com.ztsinfo.web.controller.base.BaseController;
import com.ztsinfo.web.core.SystemProperties;

/**
 *  表单管理控制器
 *  @ClassName: ZdxtFormController
 *  @date: 2017-04-05
 *  @author: Lee  
 */
@Controller
@RequestMapping(value="/flow/form")
public class FlowFormController extends BaseController{
	
	private static final String FORMPATH = "flow/form/flow_list";
	
	private static final String GUID = "001017";

	@Autowired
	private FlowFormService flowFormService;
	
	
	@ResponseBody
	@RequestMapping("/list")
	public List<FlowForm> list(FlowForm flowForm){		
		List<FlowForm> flowFormList = flowFormService.list(flowForm);
		return flowFormList;
	}
	
	@ResponseBody
	@RequestMapping("/get")
	public FlowForm get(String guid){
		return flowFormService.get(guid);
	}
	
	@ResponseBody
	@RequestMapping("/save")
	public int save(FlowForm flowForm){
		int ii = 0;
		if(StringUtil.isEmpty(flowForm.getGuid())){
			int result = flowFormService.checkCode(flowForm.getFormCode());
			if(result > 0){
				return 2;
			}
			flowForm.setGuid(StringUtil.getUUID());
			flowForm.setCreateBy(getUserInfo().getUserCode());
			flowForm.setOrganizationId(getUserInfo().getOrganizationId());
			flowForm.setOrderBy(0);
			flowForm.setFormUrl("");
			ii = flowFormService.save(flowForm);
		}else{
			ii = flowFormService.update(flowForm);
		}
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
		ii = flowFormService.delete(array);
		return ii;
	}
	//表单上传
	@ResponseBody
	@RequestMapping("/updateUpload")
	public int upload(@RequestParam("files") MultipartFile files, String guid){
		int ii = 0;
		String filePath =SystemProperties.getFlowFileUrl();
		File file = new File(filePath);         
		if (!file.exists()){
			file.mkdirs();
		}
		if(files!=null && !files.isEmpty()){
			FlowForm zform = new FlowForm();
			zform.setGuid(guid);
			File tfile = null;
			String fileName = files.getOriginalFilename();/*.substring(files.getOriginalFilename().lastIndexOf("."))*/;
			//不修改名称
			/*String filesPath = guid +suffix;*/
			zform.setFormUrl(fileName);
        	tfile = new File(filePath + fileName);
        	try {
        		FileUtils.copyInputStreamToFile(files.getInputStream(), tfile);
        	} catch (Exception e) {
        		e.printStackTrace();
        	}
        	ii = flowFormService.updateFormUrl(zform);
		}

		return ii;
	}
	
//	@ResponseBody
//	@RequestMapping("/updateDown")
//	public ZdxtResult down(String guid){
//		ZdxtResult zdxtResult = new ZdxtResult();
//		if(StringUtil.isEmpty(guid)){
//			return zdxtResult;
//		}
//		FlowForm flowForm = flowFormService.get(guid);
//		if(flowForm==null){return zdxtResult;}
//		if(StringUtil.isEmpty(flowForm.getFormUrl())){ return zdxtResult;}
//		String htmlType = SystemProperties.getHtmlUrlType();
//		String htmlUrl = SystemProperties.getHtmlUrl();
//		String html = "";
//		if(!StringUtil.isEmpty(htmlType) && htmlType.equals("1")){
//			html = HtmlUtil.localHtml(htmlUrl, flowForm.getFormUrl());
//		}else if(!StringUtil.isEmpty(htmlType) && htmlType.equals("2")){
//			html = HtmlUtil.localHtml(htmlUrl, flowForm.getFormUrl());
//		}
//		//String formHtml = Constants.PICTURE_LOCATION +"/"+zdxtForm.getFormId();
//		zdxtResult.setMsg(html);
//		return zdxtResult;
//	}
	
	//表单下载
	@RequestMapping("/download")
	public String download(String guid, HttpServletResponse response) throws IOException{
		String fileName="";
		if( !StringUtil.isEmpty(guid)){
			FlowForm flowForm = flowFormService.get(guid);
			fileName = flowForm.getFormUrl();
			String path = SystemProperties.getFlowFileUrl();
			 //得到要下载的文件
			 File file = new File(path + "\\" + fileName);
			 //如果文件不存在-+`							+
			 if(!file.exists()){
				 request().setAttribute("message", "您要下载的资源已被删除！！");
				 request().setAttribute("path", FORMPATH);
				 request().setAttribute("guid", GUID);
				 return "wrong/no-source";
			 }else{	
				 //设置响应头，控制浏览器下载该文件			
				 response.setHeader("content-disposition", "attachment;filename=" +URLEncoder.encode(fileName, "UTF-8"));
				 //读取要下载的文件，保存到文件输入流
				 FileInputStream in = new FileInputStream(path + "\\" + fileName);
				 //创建输出流
				 OutputStream out = response.getOutputStream();
				 //创建缓冲区
				 byte buffer[] = new byte[1024];
				 int len = 0;
				 //循环将输入流中的内容读取到缓冲区当中
				 while((len=in.read(buffer))>0){
				 //输出缓冲区的内容到浏览器，实现文件下载
				 out.write(buffer, 0, len);
				 }
				 //关闭文件输入流
				 in.close();
				 //关闭输出流
				 out.close();
			 }
		}
		return null;
	}
	/**支持CK模板编辑器的表单内容存入*/
	@ResponseBody
	@RequestMapping("/saveHtmlStr")
	public int saveHtmlStr(String htmlStr,String fileName){
		if(StringUtil.isEmpty(htmlStr)){
			return 2;
		}
		if(StringUtil.isEmpty(fileName)){
			Date date=new Date();
			SimpleDateFormat sp=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			fileName=sp.format(date);
		}
		PrintWriter pw = null;		
		try {
			String path = SystemProperties.getFlowFileUrl();
			// 将字符串写入文件，先判断文件是否存在
			File folder = new File(path);
			if (!folder.exists() && !folder.isDirectory()) {
				folder.mkdir();
			}
			//FTPUtil.upload("/upload", "dd", new FileInputStream("D:/ttt.txt"));
			// 将生成好的html写出 
			FileOutputStream fos = new FileOutputStream(path+"/"+fileName+"_"+StringUtil.getUUID()+".html");
			OutputStreamWriter osw = new OutputStreamWriter(fos, "utf-8");
			// 中间添加一层osw就可以指定字符集了，不然不可以
			pw = new PrintWriter(osw);
			pw.println(htmlStr);
			//form表单的数据操作
		} catch (IOException e) {
			e.printStackTrace();
			return 1;
		} finally {
			if (pw != null) {
				pw.close();
			}
		}
		return 0;
	}
	
	@ResponseBody
	@RequestMapping("/checkCode")
	public int checkCode(String Code){
		return flowFormService.checkCode(Code);
		
	}
}
