package com.ztsinfo.web.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang.StringUtils;
import com.ztsinfo.common.utils.StringUtil;
import com.ztsinfo.manager.entity.ZdxtColumnQuery;
import com.ztsinfo.manager.entity.ZdxtColumnShow;
import com.ztsinfo.manager.entity.ZdxtColumnTmptype;
import com.ztsinfo.manager.entity.ZdxtDict;
import com.ztsinfo.manager.entity.ZdxtMenu;

public class HtmlTemplate {
	
	private static Map<String, String> systemMap = null;

	static {
		if(systemMap == null){
			systemMap = new HashMap<String, String>();
			initMap();
		}
	}
	
	protected static void initMap(){
		systemMap.put("GUID", "GUID");
		systemMap.put("ORGID", "ORGID");
		systemMap.put("ORGCODE", "ORGCODE");
		systemMap.put("ORGNAME", "ORGNAME");
		systemMap.put("ORGFULLNAME", "ORGFULLNAME");
		systemMap.put("DEPTID", "DEPTID");
		systemMap.put("DEPTCODE", "DEPTCODE");
		systemMap.put("DEPTNAME", "DEPTNAME");
		systemMap.put("DEPTFULLNAME", "DEPTFULLNAME");
		systemMap.put("NOW", "NOW");
		systemMap.put("USERID", "USERID");
		systemMap.put("USERNAME", "USERNAME");
	}
	
	public static String listModel(List<ZdxtColumnShow> dis, List<ZdxtMenu> menuList, List<ZdxtColumnQuery> que, 
			ZdxtMenu zdxtMenu, List<ZdxtDict> dictList, String menName, String dataSource, String mainTab) {
		
		String dateTemplate = "<span class=\"query-span\">%s：</span><input class=\"fs\" dataType=\"date\" groupName=\"bb%d\" data-json=\"dtype:'%s', group:%s, order:%s\" " +
				" class=\"%s\" type=\"text\" name=\"%sTime%d\" " +
				"class=\"Wdate\" readonly=\"readonly\" id=\"%s%d\" " +
				"onClick=\"WdatePicker({el:'%s%d', dateFmt:'yyyy-MM-dd', maxDate:'#F{$dp.$D(\\'%s%d\\')}'})\" " +
				"data-source=\"%s\" data-filed=\"%s\" />";
		
		StringBuffer stringBuffer = new StringBuffer("\n");
		stringBuffer.append("<div class=\"center\" id=\"center\">\r");
		stringBuffer.append("<div class=\"center-location\">\r");
		stringBuffer.append("\t<span class=\"locations\" id=\"locationName\">").append(menName).append("</span>\r");
		stringBuffer.append("</div>\r\r");
				
		stringBuffer.append("<div class=\"center-query\">\r");
		stringBuffer.append("\t<div class=\"query-tj\">\r\t\t<span class=\"ib icon-searchs tj-span1\"></span>\r" +
				"\t\t<span class=\"tj-span2\">查询条件</span>\r\t</div>\r");
		stringBuffer.append("\t<div class=\"query-ul\" id=\"listQuery\">\r");
		stringBuffer.append("\t\t<ul>\r");
		
		int count=1;
		for(int i=0;i<que.size();i++){
			if(que.get(i).getColumnType().equals("3") || que.get(i).getColumnType().equals("DATE")){
				stringBuffer.append("\t\t\t<li>").append(String.format(dateTemplate, que.get(i).getColumnName() + "始于", count, "date", "true", "false", "start",
						"start", count, "start", count, "start", count,
						"end", count, dataSource, que.get(i).getColumnCode())).append("</li>\r");
				stringBuffer.append("\t\t\t<li>").append(String.format(dateTemplate,
						que.get(i).getColumnName() + "止于", count, "date", "false", "false", "end", "end",
						count, "end", count, "end", count, "start",
						count, dataSource, que.get(i).getColumnCode())
						.replace("maxDate", "minDate")).append("</li>\r");
			}else if(StringUtils.isNotEmpty(que.get(i).getDictCode())){
				stringBuffer.append("\t\t\t<li><span class=\"query-span\">"+que.get(i).getColumnName()+"：</span>\r");
				stringBuffer.append("\t\t\t\t<select data-dict=\""+que.get(i).getDictCode()+"\" data-source=\""+dataSource+"\" data-filed=\""+que.get(i).getColumnCode()+"\" class=\"fs\" data-json=\"like:false\" >\r");
				stringBuffer.append("\t\t\t\t\t<option value=\"\">--请选择--</option>\r");	
				stringBuffer.append("\t\t\t\t</select>\r");
				stringBuffer.append("\t\t\t</li>\r");
			}else{
				stringBuffer.append("\t\t\t<li><span class=\"query-span\">"+que.get(i).getColumnName()+"：</span>"+"<input type=\"text\" class=\"fs\" data-json=\"dtype:null, like:true, order:false\" data-source=\""+dataSource+"\" data-filed=\""+que.get(i).getColumnCode()+"\" /></li>\r");
			}				
			count++;
		}
		if(que.size()>0){
			stringBuffer.append("\t\t\t<li>\r\t\t\t\t<span class=\"query-span1\">\r\t\t\t\t\t<a href=\"javascript:;\" class=\"link-a btn-green\" id=\"listLike\"><span class=\"ib icon-searchs\"></span>查询</a>&nbsp;\r");
			stringBuffer.append("\t\t\t\t\t<a href=\"javascript:;\" class=\"link-a btn-green\" id=\"clearAll\"><span class=\"ib icon-trash\"></span>清除</a>\r\t\t\t\t</span>\r").append("\t\t\t</li>\r");
		}
		stringBuffer.append("\t\t</ul>\r");
		stringBuffer.append("\t</div>\r");
		stringBuffer.append("</div>\r\r");
		stringBuffer.append("<div class=\"center-optbtn\">\r");
		//查询按钮
		for (int i = 0; i < menuList.size(); i++) {
			if(menuList.get(i).getMfType() == 1){
				String form = menuList.get(i).getParent() + "_add.html";
				stringBuffer.append("\t<a class=\"link-a btn-green\" href=\"javascript:;\" data-id=\""+menuList.get(i).getGuid()+"\" onclick=\"$.allmain.add(this, '"+form+"')\" ><span class=\"ib icon-plus\"></span>").append(menuList.get(i).getMfName()).append("</a>\r");
			}else if(menuList.get(i).getMfType() == 2){
				String form = menuList.get(i).getParent()+"_update.html";
				stringBuffer.append("\t<a class=\"link-a btn-green\" href=\"javascript:;\" data-id=\""+menuList.get(i).getGuid()+"\" onclick=\"$.allmain.update(this, '"+form+"')\" ><span class=\"ib icon-pencil\"></span>").append(menuList.get(i).getMfName()).append("</a>\r");
			}else if(menuList.get(i).getMfType() == 3){
				stringBuffer.append("\t<a class=\"link-a btn-green\" href=\"javascript:;\" data-id=\""+menuList.get(i).getGuid()+"\" onclick=\"$.allmain.del(this)\" ><span class=\"ib icon-minus\"></span>").append(menuList.get(i).getMfName()).append("</a>\r");
			}else if(menuList.get(i).getMfType() == 4){
				stringBuffer.append("\t<a class=\"link-a btn-green\" href=\"javascript:;\" data-id=\""+menuList.get(i).getGuid()+"\" data-query=\""+menuList.get(i).getQueryWhere()+"\"  onclick=\"$.allmain.updateBatch(this)\" ><span class=\"ib icon-pencil\"></span>").append(menuList.get(i).getMfName()).append("</a>\r");
			}else if(menuList.get(i).getMfType() == 8){
				stringBuffer.append("\t<a class=\"link-a btn-green\" href=\"javascript:;\" data-id=\""+menuList.get(i).getGuid()+"\" onclick=\"$.flowPart.startFlow('"+zdxtMenu.getGuid()+"','"+menuList.get(i).getFlowCode()+"','"+mainTab+"')\" ><span class=\"ib icon-pencil\"></span>").append(menuList.get(i).getMfName()).append("</a>\r");
			}else if(menuList.get(i).getMfType() == 9){
				stringBuffer.append("\t<a class=\"link-a btn-green\" href=\"javascript:;\" data-id=\""+menuList.get(i).getGuid()+"\" onclick=\"$.flowPart.openAudit('"+zdxtMenu.getGuid()+"','"+menuList.get(i).getFlowCode()+"')\" ><span class=\"ib icon-pencil\"></span>").append(menuList.get(i).getMfName()).append("</a>\r");
			}
		}
		
		stringBuffer.append("</div>\r\r");
		stringBuffer.append("<div class=\"center-list\">\r");
		stringBuffer.append("\t<table id=\"listTable\" data-source=\""+dataSource+"\" class=\"list-table\">\r");
		stringBuffer.append("\t\t<thead>\r");
		stringBuffer.append("\t\t\t<tr>\r");
		stringBuffer.append("\t\t\t\t<th class=\"tr-center\"><input class=\"selectall\" type=\"checkbox\" onclick=\"$.model.selectAll(this, 'list-chk')\" /></th>\r");
		// 生成数据区域和字段区域
		for (ZdxtColumnShow d : dis) {
			stringBuffer.append("\t\t\t\t<th>"+d.getColumnName()+"</th>\r");
		}
		stringBuffer.append("\t\t\t</tr>\r");
		stringBuffer.append("\t\t</thead>\r");
		stringBuffer.append("\t\t<tbody>\r");
		stringBuffer.append("\t\t\t<tr class=\"top-tr\">\r");
		stringBuffer.append("\t\t\t\t<td class=\"tr-center\">\r");
		stringBuffer.append("\t\t\t\t\t<input type=\"checkbox\" onclick=\"$.model.noallCheck(this, 'selectall')\" class=\"list-chk\" value=\"#guid#\" data-source=\""+mainTab+"\" data-filed=\"guid\" />\r");
		stringBuffer.append("\t\t\t\t</td>\r");
		for (int i = 0; i < dis.size(); i++) {
			if (i == 0) {
				stringBuffer.append("\t\t\t\t<td><a href=\"javascript:;\" onclick=\"$.allmain.detail(this, '"+dis.get(i).getMenuId()+"_update.html', '"+dataSource+"', '#guid#',0,0,'')\"> "+"#"+dis.get(i).getColumnCode()+"#"+"</a></td>\r");
			} else {
				stringBuffer.append("\t\t\t\t<td>"+"#"+dis.get(i).getColumnCode()+"#"+"</td>\r");
			}
		}
		stringBuffer.append("\t\t\t</tr>\r");
		stringBuffer.append("\t\t</tbody>\r");
		stringBuffer.append("\t</table>\r");
		stringBuffer.append("</div>\r\r");
		stringBuffer.append("<div class=\"center-page\" id=\"pageDiv\"></div>\r");
		stringBuffer.append("</div>");
		
		return stringBuffer.toString();
	}
	
	public static String addModel(String menuId, List<ZdxtColumnTmptype> columnList, String mainTab){
		return htmlStr(menuId, columnList, mainTab, "add");
	}
	
	public static String updateModel(String menuId, List<ZdxtColumnTmptype> columnList, String mainTab){
		return htmlStr(menuId, columnList, mainTab, "update");
	}
	
	public static String htmlStr(String menuId, List<ZdxtColumnTmptype> columnList, String mainTab, String type){
		
		StringBuilder systemText = new StringBuilder();
		StringBuilder textareaText = new StringBuilder();
		StringBuilder checkboxText = new StringBuilder();
		StringBuilder htmlText = new StringBuilder();
		htmlText.append("<input id=\"symbol\" type=\"hidden\" value=\""+mainTab+"\">");
		htmlText.append("\r\n\t\t<table cellpadding=\"0\" cellspacing=\"0\">\r\n");
		int iColumn = 1;
		String showNotNull = "<span class=\"style1\">*</span>", className = "", defaultValue = "", DataLength = "";
		for (ZdxtColumnTmptype col : columnList) {
			if (StringUtil.isEmpty(col.getDefaultValue())) {
				defaultValue = "";
			}
			if (StringUtil.isEmpty(DataLength)) {
				DataLength = "";
			}
			className = "";
			showNotNull = "<span class=\"style1\">*</span>";
			if(systemMap.containsKey(col.getColumnCode().toUpperCase())){
				if ("GUID".equals(col.getColumnCode().toUpperCase())) continue;
				systemText.append(String.format(systemText(), col.getColumnCode().toUpperCase(), mainTab, col.getColumnCode().toUpperCase()));
			}else{
				if(col.getIsNull() != null && col.getIsNull() != 0){
					showNotNull = "";
				}
				if(col.getTemplateType() == 3 && !"6".equals(col.getColumnType())){
					checkboxText.append(String.format("\t\t\t<tr>\r\n\t\t\t\t<th>%s %s", col.getColumnName(), "</th>"));
					checkboxText.append(String.format(checkboxText(), mainTab, col.getColumnCode(), 
							 col.getDictCode()));							
					continue;
				}
				if ("6".equals(col.getColumnType())) {
					textareaText.append(String.format("\r\t\t\t<tr>\r\n\t\t\t\t<th>%s %s %s", col.getColumnName(), showNotNull, "</th>"));
					textareaText.append(String.format(textareaText(), mainTab, col.getColumnCode(), 
							col.getIsNull() == 1 ? "true" : "false", defaultValue));
					continue;
				}
				if(iColumn%2==1) htmlText.append("\t\t\t<tr>\r\n");
				if ("3".equals(col.getColumnType())) {
					className = String.format(" class='Wdate' readonly='readonly' id='date%s' onClick=\"WdatePicker({el:'date%s', dateFmt: 'yyyy-MM-dd',Date:'#F{$dp.$D(\\'date%s\\')}'})\" ", iColumn, iColumn, iColumn);
				}
				if ("2".equals(col.getColumnType())) {
					DataLength = String.valueOf(col.getColumnLength()/2);
				}
				if("1".equals(col.getColumnType())){
					DataLength = "999999"; //String.valueOf(col.getColumnLength());
				}
				String DecimalLength = "";
				if ("5".equals(col.getColumnType())) {
					DataLength = "";
					int l = col.getColumnLength() - col.getColumnRadix();
					for(int i = 0; i < l; i ++){
						DataLength += "9";
					}
					DecimalLength = String.valueOf(col.getColumnRadix());
				}
				htmlText.append(String.format("\t\t\t\t<th>%s</th>\r", col.getColumnName()));
				
				if(col.getTemplateType() == 1 && !"6".equals(col.getColumnType())){
					htmlText.append(String.format(commonText(), defaultValue,
						mainTab, col.getColumnCode(), col.getIsNull() == 1 ? "true" : "false", getType(col.getColumnType()),
						DataLength, StringUtil.isEmpty(DecimalLength) ? "0" : DecimalLength, 
								className, showNotNull));
					//return "<input type=\"text\" value=\"%s\" "+s()+" data-validate=\"isNull:%s, type:'%s', length:[0, %s, %s]\" %s />%s</td>";
				}else if(col.getTemplateType() == 2&&!"6".equals(col.getColumnType())){
					htmlText.append(String.format(radioText(), mainTab, col.getColumnCode(),  
							col.getColumnCode(), col.getDictCode()));
				
				}else if(col.getTemplateType() == 4&&!"6".equals(col.getColumnType())){
					htmlText.append(String.format(selectText(), mainTab, col.getColumnCode(), 
							col.getIsNull(), getType(col.getColumnType()), col.getDictCode(), showNotNull));
				
				}else if(col.getTemplateType() == 5&&!"6".equals(col.getColumnType())){
					htmlText.append(String.format(checkDateText(), mainTab, col.getColumnCode(), 
							col.getIsNull(), col.getDataSource(), col.getColumnName(),
					showNotNull));
				}
				htmlText.append("\r\n");
				if(iColumn%2==0) htmlText.append("\t\t\t</tr>\r\n");//结束一行
				iColumn++;
			}
		}
		if (iColumn % 2 == 0) {
			htmlText.append("\t\t\t</tr>");
		}
		htmlText.append(checkboxText.toString());
		htmlText.append(textareaText.toString());
		htmlText.append("\r\n\t\t</table>\r\n");
		if(!StringUtil.isEmpty(type) && type.equals("update")){
			htmlText.append("\t\t<input type=\"hidden\" data-source=\""+mainTab+"\" data-filed=\"guid\" id=\"guid\">\r");
		}
		htmlText.append(systemText.toString());
		return htmlText.toString();
	}
	
	public static String getType(String str){
		String array[] = {"", "int", "string", "date", "", "money", "text"};
		if(StringUtil.isEmpty(str)) return array[0];
		if(StringUtil.checkStringIsNumber(str)){
			return array[Integer.parseInt(str)];
		}
		return array[0];
	}

	protected static String s(){
		return "data-source=\"%s\" data-filed=\"%s\"";
	}
	
	protected static String systemText(){
		return "\t\t<input class=\"sys-variable\" type=\"hidden\" value=\"%s\" "+s()+" />\r";
	}
	
	protected static String textareaText(){
		return "\r\n\t\t\t\t<td colspan=\"3\" class=\"textarea-td\"><textarea "+s()+" name=\"content\" " +
				"data-validate=\"isNull:%s\">%s</textarea></td>\r\n\t\t\t</tr>";
	}
	
	protected static String commonText(){
		return "\n\t\t\t\t<td><input type=\"text\" value=\"%s\" "+s()+" data-validate=\"isNull:%s, type:'%s', length:[0, %s, %s]\" %s />%s</td>";
	}
	
	protected static String checkDateText(){
		return "\n\t\t\t\t<td><input type=\"text\" value=\"\" "+s()+" IsNull=\"%d\" openSource='%s' Caption=\"%s\"" +
				" readonly='readonly' style=\"margin-right:20px\" id='backData' onclick=\"$.model.openQuery(this)\" />"
			+"<span style=\"position:relative;left:-40px\" class='tj-span2 slide icon-edits ib'></span>%s</td>";
	}
	
	protected static String radioText(){
		return "\n\t\t\t\t<td><input type=\"radio\" "+s()+" name=\"%s\" data-dict=\"%s\"></td>";
	}
	
	protected static String checkboxText(){
		return "\n\t\t\t\t<td colspan=\"3\"><input type=\"checkbox\" "+s()+" data-dict=\"%s\"></td>\r\n\t\t\t</tr>";
	}
	
	protected static String selectText(){
		return "\n\t\t\t\t<td><select "+s()+" data-validate=\"isNull:%d, type:'%s'\" data-dict=\"%s\">" +
				"<option value=\"\">--请选择--</option></select>%s</td>";
	}
}
