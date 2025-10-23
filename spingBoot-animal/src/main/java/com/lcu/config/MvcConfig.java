package com.lcu.config;

import com.lcu.filter.CrossDomainFilter;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
@Configuration
public class MvcConfig implements WebMvcConfigurer {
    /* 配置SpringBoot静态资源访问 */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/pics/animals/**").addResourceLocations("file:D:/upload/animal/animals/");
        registry.addResourceHandler("/pics/user/**").addResourceLocations("file:D:/upload/animal/user/");
        registry.addResourceHandler("/pics/feedback/**").addResourceLocations("file:D:/upload/animal/feedback/");
    }
    @Bean
    public FilterRegistrationBean<CrossDomainFilter>  filterFilterRegistrationBean (){
        FilterRegistrationBean<CrossDomainFilter> filter = new FilterRegistrationBean<>();
        filter.setFilter(new CrossDomainFilter());
        filter.setOrder(1);
        filter.addUrlPatterns("/*");
        return filter;
    }
}
