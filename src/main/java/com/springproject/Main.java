package com.springproject;

import com.springproject.config.AppConfig;
import com.springproject.ui.BankingConsole;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        System.out.println("Project started successfully");

        //try (ClassPathXmlApplicationContext appContext =
                     //new ClassPathXmlApplicationContext("config/app.xml")) {

        var appContext = new AnnotationConfigApplicationContext(AppConfig.class);

            BankingConsole bankingConsole =
                    appContext.getBean("bankingConsole", BankingConsole.class);

            bankingConsole.start();
        }
    }

