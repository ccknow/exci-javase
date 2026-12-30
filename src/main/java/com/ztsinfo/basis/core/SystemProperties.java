package com.ztsinfo.basis.core;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Properties;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import com.ztsinfo.common.core.DataXml;

/**
 * 属性文件解析器
 * @ClassName: SystemProperties
 * @date: 2017-04-21
 * @author: Lee
 */
public class SystemProperties {
	
	private static Properties properties = null;
	
	public SystemProperties() throws IOException{
		if(properties==null){
			properties = new Properties();
		}
		InputStream is = this.getClass().getClassLoader().getResourceAsStream("system.properties");
		properties.load(is);
	}
	
	public static String getValue(String key){
		return properties.getProperty(key);
	}
	
	public static String getHtmlUrlType(){
		return getValue("HTML_URL_TYPE");
	}
	
	public static String getMainHtml(){
		return getValue("MAIN_HTML");
	}
	
	public static String getHtmlUrl(){
//		return getValue("HTML_URL");
		String filePath = getValue("HTML_URL");
		// 如果文件夹不存在则创建
		File folder = new File(filePath);
		if (folder.exists() && folder.isDirectory()) {
			return filePath;
		}
		filePath = (new File(DataXml.getRootPath())).getParent()+"/ztsinfo-web/upload/";
		return filePath;
	}
	
	public static String getFileUrl(){
		return getValue("FILE-UPLOAD");
	}
	//获取模板的上传盘弧
	public static String getTemplateUrl(){
		return getValue("TEMPLATE-URL");
	}
	//后台路径
	public static String getPlat(){
		return getValue("PLAT_URL");
	}
	
	//统计反查
	public static String getCountHtml(){
		return getValue("COUNT_HTML");
	}
	
	private static String casPath = "";
	private static void setSSOLogoutPath(){        
	    try {
			SAXReader reader = new SAXReader();    
			Document  document = reader.read(new File(DataXml.getRootPath()+"WEB-INF/web.xml"));
			Element root = document.getRootElement();
			getNodes(root);
		} catch (DocumentException e) {
			e.printStackTrace();
		}
	}
	private static void getNodes(Element node){  
	    if(node.getTextTrim().equals("casServerUrlPrefix")){
	    	casPath = node.getParent().element("param-value").getText();
	    }
	    else
	    {
		    //递归遍历当前节点所有的子节点  
		    @SuppressWarnings("unchecked")
			List<Element> listElement=node.elements();//所有一级子节点的list  
		    for(Element e:listElement){//遍历所有一级子节点  
		    	if (!casPath.equals("")) break;
		    	getNodes(e);//递归 
		    } 
	    }
	}  
	public static String getCasLogoutPath(){
		setSSOLogoutPath();
		if(!casPath.equals("")) return casPath+"/logout";
		return getValue("CAS-SSO-LOGOUT");
	}
	
	public static String getFlowFileUrl(){
		String filePath = getValue("FLOW-UPLOAD");
		// 如果文件夹不存在则创建
		File folder = new File(filePath);
		if (folder.exists() && folder.isDirectory()) {
			return filePath;
		}
		return (new File(DataXml.getRootPath())).getParent()+"/ztsinfo-web/flow_upload/";
	}
}
