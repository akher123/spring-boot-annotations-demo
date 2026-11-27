package com.softcode.annotations_demo.controller;
import com.softcode.annotations_demo.service.Cloud;

public class CloudController {

    private Cloud cloud;

    public CloudController(Cloud cloud) {
        this.cloud = cloud;
    }

    public  void getCloud(){
        this.cloud.getCloud();
    }
}
