package com.example.attendance.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

//@GetMapping("/") says, “When the browser requests
//the site’s starting address (/), use this method.”
//Spring calls the home() method.
//The method returns "home".
//Spring’s Thymeleaf integration looks for home.html
//in src/main/resources/templates/, renders it,
//and sends the resulting HTML to the browser.
@Controller
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "home";
    }
}
