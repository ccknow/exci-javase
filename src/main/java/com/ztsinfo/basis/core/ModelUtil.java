package com.ztsinfo.basis.core;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;
import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtUser;

/**
 * ZdxtModelController 辅助工具类
 * @date: 2017-11-29
 * @author Lee  
 */
public class ModelUtil {
	
	public static String[] updateBatchUtil(String updateSql, ZdxtUser zdxtUser){
		String str[] = updateSql.split(":");
		if(str.length <= 2 || !str[2].contains("#")){
			return str;
		}
		String[] strs1 = str[2].split(",");
		for (int j = 0; j < strs1.length; j++) {
			String[] strs2 = strs1[j].split("=");
			if (strs2[1].contains("#")) {
				Pattern p = Pattern.compile("#\\w*#");
				Matcher m = p.matcher(strs2[1]);
				while (m.find()) {
					String variables = ModelUtil.getWhere(m.group(), zdxtUser);
					str[2] = str[2].replace(m.group(), variables);
				}
			}
		}
		return str;
	}
	
	public static String inParameterQuery(String str, String sign){
		if(StringUtil.isEmpty(str) || StringUtil.isEmpty(sign)){
			return "";
		}
		String strArray[] = str.trim().split(sign);
		if(strArray.length == 0){
			return "";
		}
		StringBuffer sbuffer  = new StringBuffer();
		for(int i = 0; i < strArray.length; i ++){
			sbuffer.append((i + 1) == strArray.length ? "'" + StringUtil.escapeSql(strArray[i].trim()) + "'" : 
				"'" + StringUtil.escapeSql(strArray[i].trim()) + "', ");
		}
		return sbuffer.toString();
	}
	
	public static List<String> parserFileXml(Element element, String guid, String filePath){
		if(element == null || StringUtil.isEmpty(element.getStringValue())){
			return null;
		}
		String colValue = StringUtil.escapeHtml(element.getStringValue());
		String fileName[] = colValue.trim().split(","); 
		List<String> sqlList = new ArrayList<String>();
		String fileSql = "", fileType = "";
		for (int i = 0; i < fileName.length; i++) {
			int index = fileName[i].lastIndexOf(".");
			fileType = fileName[i].substring(index, fileName[i].length());
			fileSql= "insert into zdxt_file (guid, file_name, file_suffix, file_path, msg_id, create_date, flag)values('"
					+ StringUtil.getUUID() + "', '" + fileName[i] + "', '" + fileType + "', '" + filePath
					+ "', '" + guid + "', sysdate, "+ 1 + ")";
			sqlList.add(fileSql);;
		}
		return sqlList;
	}
	
	public static String getWhere(String where, ZdxtUser zdxtUser){
		where = where.toUpperCase();
		if(where.equals("#USERID#")){
			return zdxtUser.getGuid();
		}else if(where.equals("#USERNAME#")){
			return zdxtUser.getUserName();
		}else if(where.equals("#NOW#")){
			Date date = new Date();
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String dat = sdf.format(date);
			return "to_date('"+dat+"','YYYY-MM-DD')";
		}else if(where.equals("#ORGID#")){
			return zdxtUser.getOrganizationId();
		}else if(where.equals("#ORGNAME#")){
			return zdxtUser.getOrganizationName();
		}else if(where.equals("#DEPTID#")){
			return zdxtUser.getDepartmentId();
		}else if(where.equals("#DEPTNAME#")){
			return zdxtUser.getDepartmentName();
		}else if(where.equals("#ORGCODE#")){
			return zdxtUser.getOrganizationCode();
		}else if(where.equals("#DEPTCODE#")){
			return zdxtUser.getDepartmentCode();
		}else if(where.equals("#ORGFULLNAME#")){
			return zdxtUser.getOrgfullName();
		}else if(where.equals("#DEPTFULLNAME#")){
			return zdxtUser.getDeptfullName();
		}
		return "";
	}
	
	public static String getValue(String type, String value) {
		if (type.equals("1") || type.equals("5")) {
			return value;
		} else if (type.equals("2") || type.equals("6")) {
			return "'" + value + "'";
		} else if (type.equals("3")) {
			return "to_date('" + value + "','YYYY-MM-DD')";
		} else if (type.equals("7")) {
			return "to_date('" + value + "','YYYY-MM-DD HH24:mi:ss')";
		}
		return "";
	}
	
	@SuppressWarnings("unchecked")
	public static List<Element> getRootElementList(String xml){
		Document document;
		try {
			document = DocumentHelper.parseText(xml);
			Element rootElement = document.getRootElement();
			return rootElement.elements();
		} catch (DocumentException e) {
			e.printStackTrace();
		}
		return null;
	}
}
