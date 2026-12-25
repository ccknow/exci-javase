package com.ztsinfo.common.utils;

import org.apache.commons.lang3.StringEscapeUtils;


import java.util.Calendar;
import java.util.Random;
import java.util.UUID;



/**
 * string util
 * @date 2017-02-22
 * @author Lee
 */
public class StringUtil{
	
	/**
	 * validate string is empty
	 * @param str
	 * @return boolean
	 */
	public static boolean isEmpty(String str){
		if(str==null || str.trim().equals("")){
			return true;
		}
		return false;
	}
	

	public static String getCurrentDate(){
		String currentDate="";
		String y,m,d,h,min,s;   
		Calendar cal=Calendar.getInstance();   
		y=String.valueOf(cal.get(Calendar.YEAR));   
		m=String.valueOf(cal.get(Calendar.MONTH)+1);   
		d=String.valueOf(cal.get(Calendar.DATE));   
		h=String.valueOf(cal.get(Calendar.HOUR_OF_DAY));   
		min=String.valueOf(cal.get(Calendar.MINUTE));   
		s=String.valueOf(cal.get(Calendar.SECOND)); 
		currentDate=y+m+d+h+min+s;
		return currentDate;
	}
	

	/**
	 * random number
	 * @return String
	 */
	public static String getRandom(){
		int[] array = {0,1,2,3,4,5,6,7,8,9};
		Random rand = new Random();
		for (int i = array.length; i > 1; i--) {
		    int index = rand.nextInt(i);
		    int tmp = array[index];
		    array[index] = array[i - 1];
		    array[i - 1] = tmp;
		}
		String string="";
		for(int i = 0; i < 7; i++){
			string = string + (array[i]);
		}
		return string;
	}
	

	
	/**
	 * "0" Fill character length 
	 * @param str
	 * @param length
	 * @return String
	 */
	public static String fillStr(String str, Integer length){
		int strLength = str.length();
		if(strLength > length){ return str;}
		while(strLength < length){
			StringBuffer sb = new StringBuffer();
            sb.append("0").append(str);
            str = sb.toString();
            strLength = str.length();
		}
		return str;
	}
	
	/**
	 * html coded transferred meaning
	 * @param str
	 * @return String
	 */
	public static String escapeHtml(String str){
		if(isEmpty(str)){ return ""; }
		String htmlStr = str;
		htmlStr = htmlStr.replace( "'", "&apos;");
		htmlStr = htmlStr.replaceAll( "&", "&amp;");
		htmlStr = htmlStr.replace( "\"", "&quot;");
		htmlStr = htmlStr.replace( "\t", "&nbsp;&nbsp;");
		htmlStr = htmlStr.replace("//", "&nbsp;");
		htmlStr = htmlStr.replace("/*", "&nbsp;");
		htmlStr = htmlStr.replace(";", "；");
		htmlStr = htmlStr.replaceAll("<", "&lt;");
		htmlStr = htmlStr.replaceAll( ">", "&gt;");
		return htmlStr;
	}
	/**
	 * sql coded transferred meaning
	 * @param str
	 * @return String
	 */
	public static String escapeSql(String str){
		if(isEmpty(str)) {
			return "";
		}
		return StringEscapeUtils.escapeJava(str);
	}
	/**
	 * get uuid
	 * @return String
	 */
	public static String getUUID(){
		String uuid = UUID.randomUUID().toString().replace("-", "");
		return uuid.toUpperCase();
	}

	
	/**
	 * java coded transferred meaning
	 * @param str
	 * @return String
	 */
	public static String escapeJava(String str){
		if(isEmpty(str)) {
			return "";
		}
		return StringEscapeUtils.escapeJava(str);
	}
	
	public static boolean checkStringIsNumber(String str){
		if(StringUtil.isEmpty(str)){
			return false;
		}
		return str.matches("^[-+]?(([0-9]+)([.]([0-9]+))?|([.]([0-9]+))?)$");
	}
	
	public static void main(String[] args) {
		
	}
}
