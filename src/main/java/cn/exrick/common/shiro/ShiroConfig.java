package cn.exrick.common.shiro;

import java.util.ArrayList;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.DelegatingFilterProxy;

@Configuration
public class ShiroConfig {

    @Bean
    public FilterRegistrationBean<DelegatingFilterProxy> initFilterBean() {
        FilterRegistrationBean<DelegatingFilterProxy> bean = new FilterRegistrationBean<>(new DelegatingFilterProxy());

        // 相当于web.xml中每个servlet自己的参数<init-param>，
        // 必须是注册的此servlet可以通过getServletConfig().getInitParameter(“name”);获取
        // 默认值false,表示生命周期由SpringApplicationContext管理,设置为true则表示由ServletContainer管理
        bean.addInitParameter("targetFilterLifecycle", "true");
        bean.setName("shiroFilter");
        ArrayList<String> urlList = new ArrayList<>();
        urlList.add("/*");
        bean.setUrlPatterns(urlList);
        return bean;
    }
}
