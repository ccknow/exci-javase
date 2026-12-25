package com.ztsinfo.common.core;

import java.io.File;
import java.io.IOException;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.io.FileUtils;
import org.springframework.web.multipart.MultipartFile;

import com.ztsinfo.common.utils.StringUtil;

/**
 * 文件图片上传工具类
 * @ClassName: UploadUtil
 * @date: 2017-02-22
 * @author: Lee
 */
public class Upload{
	
	public final static String PICTURE_LOCATION = "upload";
	
	/**
	 * 上传文件或图片，仅支持本服务器上传
	 * @param: request
	 * @param: files[] 上传的文件组
	 * @param: fileName 存储上传文件的文件夹名称
	 * @param: fileType 存储上传文件的文件夹命名
	 * @RequestParam MultipartFile[] files
	 */
	public static String[] upLoad(HttpServletRequest request, MultipartFile[] files, 
			String fileName, String fileType) {
		
		String[] pathStr = new String[files.length];
		String requestPath = request.getSession().getServletContext().getRealPath("/");
		String localPath = "";
		if(StringUtil.isEmpty(fileName)){
			localPath = PICTURE_LOCATION +"/";
		}else{
			localPath = PICTURE_LOCATION +"/" +fileName +"/";
		}
		String filePath = requestPath + localPath;
		File file = new File(filePath);         
		if (!file.exists()){
			file.mkdirs();
		}
		
		if(files!=null && files.length>0){
			File tfile = null;
			String filesPath = "";
			int i=0;
			String suffix = "";
			for(MultipartFile mfile : files){
	        	if (!mfile.isEmpty()) {
	        		suffix = mfile.getOriginalFilename().
	        				substring(mfile.getOriginalFilename().lastIndexOf("."));
	        		filesPath = StringUtil.getUUID() +suffix;
	        		tfile = new File(filePath + filesPath);
	                try {
	                    FileUtils.copyInputStreamToFile(mfile.getInputStream(), tfile);
	                } catch (Exception e) {
	                    e.printStackTrace();
	                }
	                pathStr[i] = localPath + filesPath;
	                i++;
	            }
	        	transTo(mfile, filesPath);
	        }
			
			return pathStr;
		}else{
			return new String[]{""};
		}
	}
	
	public static void transTo(MultipartFile mfile, String filesPath){
		String toPath = DataXml.getProjectWorkspacePath();
		File file = new File(toPath + PICTURE_LOCATION);      
		if (!file.exists()){
			file.mkdirs();
		}
		try {
			mfile.transferTo(file);
		} catch (IllegalStateException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
