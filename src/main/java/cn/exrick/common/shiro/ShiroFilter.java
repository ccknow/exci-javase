package cn.exrick.common.shiro;

import javax.servlet.annotation.WebFilter;

@WebFilter(urlPatterns = "/*", filterName = "shiroFilter")
public class ShiroFilter {

}
