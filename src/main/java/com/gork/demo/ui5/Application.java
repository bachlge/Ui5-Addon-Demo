package com.gork.demo.ui5;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.component.page.Meta;
import com.vaadin.flow.server.PWA;

/**
 * The entry point of the Spring Boot application.
 */
@SuppressWarnings("serial")
@SpringBootApplication
@PWA(name = "UI5-Demo", shortName = "UI5-Addon-Demo")
@Meta(name = "author", content = "Gork")
public class Application extends SpringBootServletInitializer implements AppShellConfigurator {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

}
