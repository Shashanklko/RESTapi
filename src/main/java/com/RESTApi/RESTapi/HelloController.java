package com.RESTApi.RESTapi;

import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api") // long version of GetMapping , it can be used either in class or method
public class HelloController {
    @GetMapping("/hello")
    public String SayHello(){
        return "Hello World";
    }
    @RequestMapping(value = "/User", method = RequestMethod.GET)    // it will act as @GetMapping
    public User getUser(){
        return new User(1, "John", "john@abc.in");
    }

}
