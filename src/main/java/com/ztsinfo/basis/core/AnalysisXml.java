package com.ztsinfo.basis.core;

import java.util.ArrayList;
import java.util.List;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;

import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtTableColumn;
import com.ztsinfo.manager.service.impl.ZdxtTableColumnServiceImpl;

/**
 * xml文件解析
 * @ClassName: AnalysisXml
 * @date: 2017-11-14
 * @author: zhang
 */
public class AnalysisXml {

	public List<String>  AnalysisXmls(String xml,String type,List<ZdxtTableColumn> tab,String tableName) throws DocumentException{
		List<String> lists=new ArrayList<String>();
		String sql="";
		String addSql="";
		String guid="";
		String sqls="";
		Document document = DocumentHelper.parseText(xml);// org.dom4j.DocumentHelper
		Element rootElement = document.getRootElement(); // 得到根结点，即Response结点
		List<Element> list = rootElement.elements();// 得到二级节点
		if(type.equals("add")){//判断类型是新增还是修改
			sqls="insert into " +tableName + "(";
		}else if(type.equals("update")){
			sqls="update " +tableName+ " set ";
		}else if(type.equals("delete")){
			sqls="delete  from  " + tableName+ " where ";
		}
		for (Element ele : list) {
			sql=sqls;
			List<Element> eles = ele.elements();// 获取该二级节点下的三级节点  			
			for (Element eless : eles) {// 循环改二级节点下的三级节点
				String colName = eless.getName();
				String colValue =eless.getStringValue();
				
				if(colName.toUpperCase().equals("GUID")){  //判断guid是否有值，没有就赋一个
					if(colValue.equals("")){
						colValue=StringUtil.getUUID();
					}
					guid=colValue;
				}
				for(ZdxtTableColumn tableCol:tab){  //得到字段类型，对value进行相应的包装
					if(tableCol.getColumnCode().toUpperCase().equals(colName.toUpperCase())){
						colValue=getValue(tableCol.getColumnType(), colValue);
						break;
					}
				}
				if(type.equals("add")){
					sql+=colName+",";
					addSql+=colValue+",";
				}else if(type.equals("update")){
					sql+=colName+ " = "+colValue+ ",";
				}
			 }
			 if(type.equals("add")){
				sql=sql.substring(0, sql.length()-1)+") VALUES ("+addSql.substring(0, addSql.length()-1)+")";
				addSql="";
			 }else if(type.equals("update")){
				sql=sql.substring(0, sql.length()-1)+" where guid='"+guid+"'";
			 }else if(type.equals("delete")){
				sql=sql+" guid='"+guid+"'";
			 }
			 lists.add(sql);
		}
		return lists;		
	}
	
	
	public String getValue(String type,String value) {
		if(type.equals("1")||type.equals("5")){// 整型
			return value;
		}else if(type.equals("2")||type.equals("6")){// 字符串类型
			return "'" + value + "'";
		}else if(type.equals("3")){// 日期类型
			return "to_date('" + value + "','YYYY-MM-DD')";
		}else if(type.equals("7")){// 日期类型
			return "to_date('" + value + "','YYYY-MM-DD HH24:mi:ss')";
		}
		return "";
    }
}
