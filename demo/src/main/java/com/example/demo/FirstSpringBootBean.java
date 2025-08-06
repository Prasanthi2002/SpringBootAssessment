package com.example.demo;


import org.springframework.stereotype.Component;


/*
 * 
 *Springboot:
 *--NO XML FILES!!!
 *--annotation-based spring application
 *--everything is auto configured
 *--Not even a web. xml file is required!
 *--Embed Tomcat server,Jetty Server
 *--support MAVEN or GRADLE build systems only.
 */
//Spring Initializer wizard

//https://start.spring.io/


@Component
public class FirstSpringBootBean 
{
	public void display()
	{
	      System.out.println("Hiii! Welcome Too Spring Boot!Good day to all!");
	}
}

