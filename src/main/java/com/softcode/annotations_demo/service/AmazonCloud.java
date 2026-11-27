package com.softcode.annotations_demo.service;

public class AmazonCloud implements  Cloud {

    @Override
    public void getCloud() {
        System.out.println("Amazon Cloud Provider got invoked!");
    }
}
