package com.softcode.annotations_demo;

import org.springframework.stereotype.Component;

@Component
public class GoogleCloud {
    public  void getCloud(){
        System.out.println("Goolge Cloud Provider got invoked!");
    }
}
