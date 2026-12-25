package com.ztsinfo.common.core;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;

import javax.servlet.http.HttpServletRequest;

public class DataXml {
	
	private static final String EXCEL_FILE = "inputExcel";
	private static final String FORM_FILE_PATH = "upload";
	private static final String ZTREE_IMG = "images/ztree";
	private static final String TABLE_FILE_PATH = "uploadfile";
	private static final String IMAGE_FILE_PATH = "imgupload";
	private static final String CMS_FILE_PATH = "logPath";
	private static final String FATHER_MODEL = "fatherModel.html";
	private static final String FATHER_ADD_MODEL = "fatherAddModel.html";
	private static final String FATHER_UPDATE_MODEL = "fatherUpdateModel.html";
	private static final String PROFESSION_FILE_PATH = "pffile";
	public static final String UPLOAD_FILE_PATH="uploadFile";
	public static final String CLASS_PATH;
	public static final boolean isLinux;
	private static final String MP3_FILE_PATH = "mp3upload";
	private static final String MP4_FILE_PATH = "mp4upload";
	
	private static final String XKSX_BM_JBM = "73216772X";
	public static final String XKSX_BM_LB="1";
	public static final String XKSX_BM_SXDM="3";
	public static final String XKSX_BM_XZQHM="441500";
	static {
		URL resource = DataXml.class.getResource("DataXml.class");
		String classPath = resource.getPath();
		String className = DataXml.class.getName().replace('.', '/') + ".class";
		String classesPath = classPath.substring(0, classPath
				.indexOf(className));
		if (System.getProperty("os.name").toUpperCase().indexOf("WINDOWS") != -1
				&& classesPath.startsWith("/")) {
			classesPath = classesPath.substring(1);
			isLinux = false;
		} else {
			isLinux = true;
		}
		try {
			classesPath = URLDecoder.decode( classesPath,"utf-8");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}; // 返回类所在的路径
		CLASS_PATH =classesPath;
		System.out.println("============="+CLASS_PATH);
	}

	public static File getTempFolder() {
		File file = new File(getTempFolderPath());
		return file;
	}
	
	public static String getTempFolderPath() {
		int index = DataXml.CLASS_PATH.indexOf("WEB-INF");
		String path = DataXml.CLASS_PATH.substring(0, index)
				+ "Temp" + File.separator;
		return path;
	}
	
	// 获取ztree读取图片的路径(id)
			public static String getZtreeImg(HttpServletRequest request) {
			return ZTREE_IMG+"/";
			}
	// 获取模版文件上传路径
	public static String getModelUpload(HttpServletRequest request) {
		int index = DataXml.CLASS_PATH.indexOf("WEB-INF");
		String path = DataXml.CLASS_PATH.substring(0, index)
				+ FORM_FILE_PATH + File.separator;
		return path;
	}
	// 获取页面读取表单的路径(id)
	public static String getMp3FileUrl(HttpServletRequest request) {
		return MP3_FILE_PATH+"/";
	}
	
	// 获取页面读取表单的路径(id)
	public static String getMp4FileUrl(HttpServletRequest request) {
			return MP4_FILE_PATH+"/";
	}	
	//获取父html文件的路径
	public static String getFatherModel(HttpServletRequest request) {
		return getRootPath() + FATHER_MODEL;
	}
	//获取父addhtml文件的路径
	public static String getFatherAddModel(HttpServletRequest request) {
		return getRootPath() + FATHER_ADD_MODEL;
	}
	//获取父Updatehtml文件的路径
	public static String getFatherUpdateModel(HttpServletRequest request) {
		return getRootPath() + FATHER_UPDATE_MODEL;
	}
	
	// 获取表附件上传路径
	public static String getTableFileUpload(HttpServletRequest request) {
		int index = DataXml.CLASS_PATH.indexOf("WEB-INF");
		String path = DataXml.CLASS_PATH.substring(0, index)
				+ TABLE_FILE_PATH + File.separator;
		return path;
	}
	
	// 获取表Mp3格式上传路径
	public static String getMp3FileUpload(HttpServletRequest request) {
		int index = DataXml.CLASS_PATH.indexOf("WEB-INF");
		String path = DataXml.CLASS_PATH.substring(0, index)
				+ MP3_FILE_PATH + File.separator;
		return path;
	}
	
	// 获取表Mp4格式上传路径
	public static String getMp4FileUpload(HttpServletRequest request) {
		int index = DataXml.CLASS_PATH.indexOf("WEB-INF");
			String path = DataXml.CLASS_PATH.substring(0, index)
						+ MP4_FILE_PATH + File.separator;
			return path;
	}		
	
	// 获取cms的log图片上传路径
	public static String getCmsFileUpload(HttpServletRequest request) {
		int index = DataXml.CLASS_PATH.indexOf("WEB-INF");
		String path = DataXml.CLASS_PATH.substring(0, index)
				+ CMS_FILE_PATH + File.separator;
		return path;
	}
	// 获取表图片上传路径
	public static String getImgUpload(HttpServletRequest request) {
		int index = DataXml.CLASS_PATH.indexOf("WEB-INF");
		String path = DataXml.CLASS_PATH.substring(0, index)
				+ IMAGE_FILE_PATH + File.separator;
		return path;
	}
	// 获取全部上传路径
	public static String getUploadingAll(HttpServletRequest request) {
		int index = DataXml.CLASS_PATH.indexOf("WEB-INF");
		String path = DataXml.CLASS_PATH.substring(0, index)
				+ UPLOAD_FILE_PATH + File.separator;
		return path;
	}

	// 获取页面读取图片的路径(id)
	public static String getImgUrl(HttpServletRequest request) {
	return IMAGE_FILE_PATH+"/";
	}

	// 获取页面下载模版文件的路径
	public static String getModelUrl(HttpServletRequest request) {
	return FORM_FILE_PATH+"/";
	}

	// 获取页面读取表单的路径(id)
	public static String getFileUrl(HttpServletRequest request) {
		return TABLE_FILE_PATH+"/";
	}

	//模版文件下载的时的路径
	public static String getFileDownloadUrl(HttpServletRequest request) {
		String ss = request.getContextPath()+FORM_FILE_PATH+"/";
		return ss;
	}
	//模版文件下载到本地时的路径
	public static String getFileLocalityUrl(HttpServletRequest request) {

		return "D:\\localFilePath\\";
	}	
	
	
	public static String getRootPath() {
		int index = DataXml.CLASS_PATH.indexOf("WEB-INF");
		String path = DataXml.CLASS_PATH.substring(0, index);
		return path;
	}
	//许可事项实施编码 9位基本码
	public static String getXksxBmJbm(HttpServletRequest request) {
		return XKSX_BM_JBM;
	}
	//许可事项实施编码 1位实施机关类别代码 
	public static String getXksxBmlb(HttpServletRequest request) {
		return XKSX_BM_LB;
	}
	
	//许可事项实施编码  1位事权代码
	public static String getXksxBmSxdm(HttpServletRequest request) {
		return XKSX_BM_SXDM;
	}
	// 许可事项实施编码 6位行政区域码
	public static String getXkskBmXzqhm(HttpServletRequest request) {
		return XKSX_BM_XZQHM;
	}
	// 获取待办提醒的页面的储存路径
	public static String getPfFileUrl(HttpServletRequest request) {
		return PROFESSION_FILE_PATH+"/";
	}
	
	public static String getProjectWorkspacePath(){
		int index = DataXml.CLASS_PATH.indexOf("WEB-INF");
		String path = DataXml.CLASS_PATH.substring(0, index);
		return path;
	}
	
	
	public static void main(String[] args) {

	}

	// 获取导入Excel的路径
	public static String getInputExcelPath(HttpServletRequest request) {
		int index = DataXml.CLASS_PATH.indexOf("WEB-INF");
		String path = DataXml.CLASS_PATH.substring(0, index)
				+ EXCEL_FILE + File.separator;
		return path;
	}
}