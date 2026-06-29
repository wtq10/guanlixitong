package com.fitness.config;

import org.springframework.web.context.ContextLoaderListener;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration;
import java.util.Set;

public class WebInitConfig implements javax.servlet.ServletContainerInitializer {
    @Override
    public void onStartup(Set<Class<?>> c, ServletContext ctx) throws ServletException {
        // 1. Spring根容器
        AnnotationConfigWebApplicationContext springContext = new AnnotationConfigWebApplicationContext();
        springContext.register(SpringConfig.class);
        ctx.addListener(new ContextLoaderListener(springContext));

        // 2. SpringMVC容器 + 中央控制器
        AnnotationConfigWebApplicationContext mvcContext = new AnnotationConfigWebApplicationContext();
        mvcContext.register(SpringMvcConfig.class);
        DispatcherServlet dispatcher = new DispatcherServlet(mvcContext);
        ServletRegistration.Dynamic servlet = ctx.addServlet("dispatcher", dispatcher);
        servlet.addMapping("/");
        servlet.setLoadOnStartup(1);
    }
}