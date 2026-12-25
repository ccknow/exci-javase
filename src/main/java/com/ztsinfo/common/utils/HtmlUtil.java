package com.ztsinfo.common.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;

/**
 * HTML工具类
 * @ClassName: HtmlUtil
 * @date: 2017-02-22
 * @author: Lee
 */
public class HtmlUtil {
	
	public static String getHtml(String path, String htmlName){
		String html = "";
		//if(getType.equals("1")){
			html = localHtml(path, htmlName);
//		}else if(getType.equals("2")){
//			html = remoteHtml(path, htmlName);
//		}
		return html;
	}
	
	public static String localHtml(String path, String htmlName){
		BufferedReader reader = null;
		StringBuffer sb = new StringBuffer();
		File file = new File(path + htmlName);
        String temp;
        try {
        	reader = new BufferedReader(new InputStreamReader(new FileInputStream(file),"UTF-8"));
            while ((temp = reader.readLine()) != null) {
            	sb.append(temp);
            }
            reader.close();
        } catch (IOException e){
            e.printStackTrace();
        } finally { 
            if (reader != null){
                try {
                    reader.close();
                } catch (IOException e1) {
                	e1.printStackTrace();
                }
            }
        }
        return sb.toString();
	}
	
	public static String remoteHtml(String path, String htmlName){
		BufferedReader reader = null;
		StringBuffer sb = new StringBuffer();
		try{
			String temp;
			URL url = new URL(path + htmlName);
			reader = new BufferedReader(new InputStreamReader(url.openStream(), "utf-8"));
			while ((temp = reader.readLine()) != null){
				sb.append(temp);
			}
			reader.close();
		}catch (IOException e){
			e.printStackTrace();
		} finally { 
	        if (reader != null){
	            try {
	                reader.close();
	            } catch (IOException e1) {
	            	e1.printStackTrace();
	            }
	        }
	    }
        return sb.toString();
	}
}
