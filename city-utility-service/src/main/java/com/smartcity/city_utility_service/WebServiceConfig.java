package com.smartcity.city_utility_service;

// Necessary imports
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

// Web Service Configuration Class

@EnableWs
@Configuration
public class WebServiceConfig {
    // 1. This handles all SOAP requests
    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(
            ApplicationContext applicationContext) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(applicationContext);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/ws/*");
    }

    // 2. This exposes the WSDL at http://localhost:8082/ws/utilities.wsdl
    @Bean(name = "utilities")
    public DefaultWsdl11Definition defaultWsdl11Definition(XsdSchema utilitySchema) {
        DefaultWsdl11Definition wsdlDefinition = new DefaultWsdl11Definition();
        wsdlDefinition.setPortTypeName("UtilityPort");
        wsdlDefinition.setLocationUri("/ws");

        // CLEANER: Use the constant here too
        wsdlDefinition.setTargetNamespace(UtilityConstants.NAMESPACE_URI);

        wsdlDefinition.setSchema(utilitySchema);
        return wsdlDefinition;
    }

    // 3. This reads our XSD file
    @Bean
    public XsdSchema utilitySchema() {
        return new SimpleXsdSchema(new ClassPathResource("utility.xsd"));
    }

}
