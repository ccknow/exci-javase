package com.ztsinfo.basis.cache;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

/**
 * sql语句缓存管理器
 * @date: 2017-03-01
 * @author Lee  
 */
public class SqlCache    {

	private static  Map<String,String> sqlMap = new HashMap<String, String>();


	public SqlCache(){
         try {
            
            File f = new File("..\\webapps\\ztsinfo-zplat\\WEB-INF\\classes\\zdxt-sql.xml");
            
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();//步骤1
            
            DocumentBuilder builder = factory.newDocumentBuilder();//步骤2
            
            Document doc = builder.parse(f);//步骤3
            
            NodeList nl = doc.getElementsByTagName("sql");
            
            for (int i = 0; i < nl.getLength(); i++) {
            	sqlMap.put(nl.item(i).getAttributes().item(0).getNodeValue(), doc.getElementsByTagName("sentence").item(i).getFirstChild().getNodeValue());     
            }
            
        } catch (Exception e) {
            
            e.printStackTrace();
        }
	}
	
	public String get(String id){
		String obj = sqlMap.get(id);
		return obj;
		
	}
	
	public static String get(String id,Object[] obj){	
		String objs = sqlMap.get(id);
		for(int i=0;i<obj.length;i++){
		    objs= objs.replaceFirst("\\?",(String)obj[i]);
		}
		return objs;
		
	}
	
	
	
	
}
