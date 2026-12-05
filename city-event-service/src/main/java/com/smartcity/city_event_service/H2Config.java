package com.smartcity.city_event_service;

// 👇 CHANGE THIS IMPORT
import org.h2.server.web.JakartaWebServlet; 
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class H2Config {

    @Bean
    // 👇 CHANGE TYPE TO JakartaWebServlet
    public ServletRegistrationBean<JakartaWebServlet> h2servletRegistration() {
        // 👇 CHANGE CONSTRUCTOR TO new JakartaWebServlet()
        ServletRegistrationBean<JakartaWebServlet> registrationBean = new ServletRegistrationBean<>(new JakartaWebServlet());
        
        registrationBean.addUrlMappings("/h2-console/*");
        return registrationBean;
    }
}