package com.softcode.annotations_demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class AnnotationsDemoApplication {

	public static void main(String[] args) {

	  ApplicationContext applicationContext= SpringApplication.run(AnnotationsDemoApplication.class, args);
	 // Cloud cloud=applicationContext.getBean(Cloud.class);
		Cloud cloud=(Cloud) applicationContext.getBean("democloude");
	    cloud.getCloud();

	}

}

