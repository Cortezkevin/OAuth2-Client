package com.spring.security.oauth2_impl.client.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OAuth2Controller {

    @GetMapping("/custom")
    public String login(){
        return "login.html";
    }

}
