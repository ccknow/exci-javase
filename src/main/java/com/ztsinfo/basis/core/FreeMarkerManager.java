package com.ztsinfo.basis.core;

import java.io.File;
import java.io.IOException;
import java.util.Locale;

import com.ztsinfo.common.core.DataXml;
import com.ztsinfo.basis.controller.base.BaseController;

import freemarker.template.Configuration;

public class FreeMarkerManager extends BaseController{

	private static FreeMarkerManager singObj = null;
	private Configuration cfg;
	
	private FreeMarkerManager() throws IOException{
		cfg = new Configuration();
		cfg.setDirectoryForTemplateLoading(new File(DataXml.getTableFileUpload(request())));
	    cfg.setEncoding(Locale.getDefault(), "UTF-8");
	    cfg.setNumberFormat("########");
	    cfg.setClassicCompatible(true);
    }
	
    public static FreeMarkerManager getInstance() throws IOException{
        if(singObj == null){
        	singObj = new FreeMarkerManager();
        }
        return singObj;
    }
    
    public Configuration getConfiguration(){
    	return this.cfg;
    }
}
