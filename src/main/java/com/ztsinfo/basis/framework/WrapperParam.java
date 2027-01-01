package com.ztsinfo.basis.framework;

import java.util.Enumeration;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import com.ztsinfo.common.utils.StringUtil;

public class WrapperParam extends HttpServletRequestWrapper{
	
	String[] paramArray = {"xml", "flowJson"};

	public WrapperParam(HttpServletRequest request) {  
        super(request);  
        initFilter(request);
    }  
	
	public void initFilter(HttpServletRequest request){
		Enumeration<?> params = request.getParameterNames();
		while (params.hasMoreElements()) {
    		String parName = params.nextElement().toString();
    		getParameterValues(parName);
		}
	}
  
    public String[] getParameterValues(String parameter) {
    	for(String param : paramArray){
    		if(parameter.equals(param)){
    			return super.getParameterValues(parameter);
    		}
    	}
        String[] values = super.getParameterValues(parameter);
        if (values == null) {
            return null;
        }
        int count = values.length;
        String[] encodedValues = new String[count];
        for (int i = 0; i < count; i++) {
            encodedValues[i] = StringUtil.escapeHtml(values[i]);
        }
        return encodedValues;
    }
  
    public String getParameter(String parameter) {
        String value = super.getParameter(parameter);
        return value;
    }
    
    public String getHeader(String name) {
        String value = super.getHeader(name);
        return value;
    }
    
    public String getQueryString() {
        String value = super.getQueryString();
        if (value != null) {
            value = StringUtil.escapeHtml(value);
        }
        return value;
    }
}
