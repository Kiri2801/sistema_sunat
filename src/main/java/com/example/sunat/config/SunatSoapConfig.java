package com.example.sunat.config;

import com.example.sunat.soap.interceptor.SunatSecurityInterceptor;
import com.example.sunat.soap.resolver.SunatFaultMessageResolver;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.client.support.interceptor.ClientInterceptor;

import java.time.Duration;

@Configuration
public class SunatSoapConfig {

    @Value("${sunat.endpoint.url}")
    private String endpointUrl;

    @Value("${sunat.default.username}")
    private String defaultUsername;

    @Value("${sunat.default.password}")
    private String defaultPassword;

    @Value("${sunat.connection.timeout:10000}")
    private int connectionTimeout;

    @Value("${sunat.read.timeout:30000}")
    private int readTimeout;

    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setContextPath("pe.gob.sunat.service");
        return marshaller;
    }

    @Bean
    public WebServiceTemplate webServiceTemplate(Jaxb2Marshaller marshaller) {
        WebServiceTemplate webServiceTemplate = new WebServiceTemplate();
        webServiceTemplate.setDefaultUri(endpointUrl);
        webServiceTemplate.setMarshaller(marshaller);
        webServiceTemplate.setUnmarshaller(marshaller);
        
        // Configure HTTP timeouts
        org.springframework.ws.transport.http.HttpUrlConnectionMessageSender messageSender = 
                new org.springframework.ws.transport.http.HttpUrlConnectionMessageSender();
        messageSender.setConnectionTimeout(Duration.ofMillis(connectionTimeout));
        messageSender.setReadTimeout(Duration.ofMillis(readTimeout));
        webServiceTemplate.setMessageSender(messageSender);
        
        // Add the dynamic security interceptor
        ClientInterceptor[] interceptors = new ClientInterceptor[] {
            new SunatSecurityInterceptor(defaultUsername, defaultPassword)
        };
        webServiceTemplate.setInterceptors(interceptors);
        
        // Add custom fault resolver to capture error XML
        webServiceTemplate.setFaultMessageResolver(new SunatFaultMessageResolver());
        
        return webServiceTemplate;
    }
}
