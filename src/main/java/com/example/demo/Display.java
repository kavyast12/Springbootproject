package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class Display {
    MessageProvider mp;
    @GetMapping("/hello")
    String getDisplay(){
        mp=new HelloMessageProvider();
        return mp.getMessage();
    }

}
