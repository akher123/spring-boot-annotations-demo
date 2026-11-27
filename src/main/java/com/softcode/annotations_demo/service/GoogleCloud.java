package com.softcode.annotations_demo.service;

import org.springframework.stereotype.Service;


public class GoogleCloud implements Cloud {

    @Override
    public  void getCloud(){
        System.out.println("Goolge Cloud Provider got invoked!");
    }
}
