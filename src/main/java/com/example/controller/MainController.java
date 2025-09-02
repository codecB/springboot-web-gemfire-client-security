package com.example.controller;

import com.example.service.GeodeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    private Logger log = LoggerFactory.getLogger(MainController.class);

//    @Autowired
//    private StudentService studentService;

    @Autowired
    private GeodeService geodeService;

    @GetMapping("/hello")
    public String hello(){
        log.info("hello");
        return "Hello world!";
    }

    @GetMapping("/geode")
    public String geode(@RequestParam  String key, @RequestParam String value){
        log.info("geode: adding key {}, value {}", key, value);
        geodeService.put(key, value);
        String value1 = geodeService.get(key);
        log.info("Stored value: {}", value1);
        return value1;
    }

//    @GetMapping("/student/{id}")
//    public Student getStudent(@PathVariable Integer id){
//        Student student = studentService.getStudent(id);
//        if(student == null){
//
//        }
//        return student;
//    }


}
