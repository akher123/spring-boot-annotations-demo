package com.softcode.annotations_demo.config;

import com.softcode.annotations_demo.controller.CloudController;
import com.softcode.annotations_demo.service.AmazonCloud;
import com.softcode.annotations_demo.service.Cloud;
import com.softcode.annotations_demo.service.GoogleCloud;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfiguration {

    @Bean(name="googleCloudProvider")
    public Cloud googleCloud(){
        return  new GoogleCloud();
    }

    @Bean(name="amazonCloudProvider")
    public Cloud amazonCloud(){
        return  new AmazonCloud();
    }

    @Bean
    public CloudController getCloudeController(AmazonCloud amazonCloud){

        return  new  CloudController(amazonCloud);
    }
}
