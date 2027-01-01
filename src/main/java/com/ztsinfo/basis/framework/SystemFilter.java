package com.ztsinfo.basis.framework;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;

public class SystemFilter implements Filter{

	public void destroy() {
		
	}

	public void doFilter(ServletRequest request, ServletResponse response,
			FilterChain chain) throws IOException, ServletException {
		HttpServletRequest servletRequest = (HttpServletRequest) request;
		String requestUrl = servletRequest.getServletPath();
		if(requestUrl.indexOf(".") >= 0){
			chain.doFilter(request, response);
		}else{
			int subegin = requestUrl.lastIndexOf("/");
	    	String methodName = requestUrl.substring((subegin+1), requestUrl.length());

	    	if(methodName.indexOf("save") >= 0 || methodName.indexOf("update") >= 0){
	    		chain.doFilter(new WrapperParam((HttpServletRequest) request), response);
	    	}else{
	    		chain.doFilter(request, response);
	    	}
		}
	}

	public void init(FilterConfig arg0) throws ServletException {
		
	}

}
