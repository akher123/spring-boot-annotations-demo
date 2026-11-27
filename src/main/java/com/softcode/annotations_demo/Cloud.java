package com.softcode.annotations_demo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("democloude")
public class Cloud {

  //  @Autowired
    private GoogleCloud googleCloud;

    @Autowired
    public Cloud(GoogleCloud googleCloud) {
        this.googleCloud = googleCloud;
    }

//    @Autowired
//    public  void  setGoogleCloud(GoogleCloud googleCloud){
//        this.googleCloud=googleCloud;
//
//    }

    public  void getCloud(){
        this.googleCloud.getCloud();
    }
}
