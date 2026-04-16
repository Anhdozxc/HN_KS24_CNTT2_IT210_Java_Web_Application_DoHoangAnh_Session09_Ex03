package com.exercise.exercise.config;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;
public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {
    @Override
    protected Class<?>[] getRootConfigClasses() {
        // Bài này chỉ dùng cấu hình cho web layer, chưa tách root context riêng.
        return null;
    }
    @Override
    protected Class<?>[] getServletConfigClasses() {
        // Đăng ký lớp cấu hình MVC cho DispatcherServlet.
        return new Class[]{WebConfig.class};
    }
    @Override
    protected String[] getServletMappings() {
        // Bắt mọi request đi qua Spring MVC.
        return new String[]{"/"};
    }
}
