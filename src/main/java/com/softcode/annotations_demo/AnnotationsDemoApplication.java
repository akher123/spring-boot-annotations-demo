package com.softcode.annotations_demo;

import com.softcode.annotations_demo.controller.CloudController;
import com.softcode.annotations_demo.service.AmazonCloud;
import com.softcode.annotations_demo.service.Cloud;
import com.softcode.annotations_demo.service.GoogleCloud;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class AnnotationsDemoApplication {

	public static void main(String[] args) {

		ApplicationContext applicationContext= SpringApplication.run(AnnotationsDemoApplication.class, args);

	   //  Cloud cloud= applicationContext.getBean(GoogleCloud.class);

		Cloud cloud= (Cloud) applicationContext.getBean("googleCloudProvider");
		cloud.getCloud();

		Cloud amazonCloud= (Cloud) applicationContext.getBean(AmazonCloud.class);
		amazonCloud.getCloud();

		CloudController cloudController= (CloudController) applicationContext.getBean(CloudController.class);
		cloudController.getCloud();
	}

}

