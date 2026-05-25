package com.example.springweb.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {


        @RequestMapping("/")
        public String greet(){
            System.out.println("workinggggggg");
            return " Welcome to myy first web dev";
        }

    @RequestMapping("/about")
    public String about(){
        return " all about about PAGE heheheheheh";
    }
    }


