package cn.exrick.common.interceptor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;
import org.springframework.web.servlet.config.annotation.InterceptorRegistration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import cn.exrick.common.HandleResourceViewExists;

/**
 * @author Exrickx
 */
@Configuration
public class InterceptorConfiguration extends WebMvcConfigurationSupport {
    @Autowired
    private LimitRaterInterceptor limitRaterInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册拦截器
        
        InterceptorRegistration ir = registry.addInterceptor(limitRaterInterceptor);
        
        // 配置拦截的路径
        ir.addPathPatterns("/**");
    }
    
    // jsp路径映射
    @Bean
    public InternalResourceViewResolver jspResolver(){
        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
        viewResolver.setViewClass(HandleResourceViewExists.class);
        viewResolver.setPrefix("/jsp/");
        viewResolver.setSuffix(".jsp");
        viewResolver.setContentType("text.xml;charset=UTF-8");
        return  viewResolver;
    }
    
    @Bean
    public InternalResourceViewResolver htmlResolver(){
        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
        viewResolver.setViewClass(HandleResourceViewExists.class);
        viewResolver.setPrefix("/");
        viewResolver.setSuffix(".html");
        viewResolver.setContentType("text.xml;charset=UTF-8");
        return  viewResolver;
    }
    
    // 上传限制
    @Bean
    public CommonsMultipartResolver multipartResolver(){
        CommonsMultipartResolver multipartResolver = new CommonsMultipartResolver();
        
        // 设定默认编码
        multipartResolver.setDefaultEncoding("UTF-8");
        
        // 设定文件上传的最大值5MB，5*1024*1024
        multipartResolver.setMaxUploadSize(5242880L);
        return  multipartResolver;
    }

    // 静态资源配置
    // addResourceHandler指向映射路径，addResourceLocations指向资源文件路径；资源文件路径地址必须以/结尾，指向文件目录上一层；
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/lib/**").addResourceLocations("/lib/");
        registry.addResourceHandler("/static/**").addResourceLocations("/static/");
        registry.addResourceHandler("/temp/**").addResourceLocations("/temp/");
        registry.addResourceHandler("/icon/**").addResourceLocations("/icon/");
        registry.addResourceHandler("/upload/**").addResourceLocations("/upload/");
        super.addResourceHandlers(registry);
    }
}
