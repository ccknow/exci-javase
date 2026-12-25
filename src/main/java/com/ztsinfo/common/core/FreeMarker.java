package com.ztsinfo.common.core;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.Locale;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import freemarker.template.Configuration;
import freemarker.template.Template;
import freemarker.template.TemplateException;

public class FreeMarker{
	
	//private FreeMarkerViewResolver fview = new FreeMarkerViewResolver();
	
	public final static String FTL_FILE_PATH = "/WEB-INF/framework/";
	
	@SuppressWarnings("deprecation")
	private static Configuration config = new Configuration();
	
	/**
	 * 
	 * @param htmlPath 生成的HTML所在的路径
	 * @param htmlName 生成的HTML所在的名字
	 * @param ftlName 模板名
	 * @param modelMap 数据源
	 * @param request
	 */
	public static void initAndCreateHtml(String htmlPath, String htmlName,String ftlName,
			Map<String, Object> modelMap, HttpServletRequest request){
		
		config.setLocale(Locale.CHINA);
    	config.setDefaultEncoding("utf-8");
        config.setEncoding(Locale.CHINA, "utf-8");
        //config.setObjectWrapper(new DefaultObjectWrapper());
        config.setServletContextForTemplateLoading(request.getSession().
				getServletContext(), FTL_FILE_PATH);    
        if (!new File(htmlPath).exists()) {
			new File(htmlPath).mkdirs();
		} 
        File htmlFile = new File(htmlPath+"\\"+htmlName);
		createHTML(ftlName, modelMap, htmlFile);
	}

	protected static void createHTML(String ftlName, Map<String, Object> modelMap, File htmlFile){
		try {
			Writer out = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(htmlFile), "UTF-8"));
			Template template=config.getTemplate(ftlName, "utf-8");
			try {
				template.process(modelMap, out);
			} catch (TemplateException e) {
				e.printStackTrace();
			}
			out.flush();
			out.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
