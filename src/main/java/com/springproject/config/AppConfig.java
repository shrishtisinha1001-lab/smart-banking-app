package com.springproject.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
//manages all the beans in the project and scans for components in the specified package
@ComponentScan("com.springproject")
public class AppConfig {
}
