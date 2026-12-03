package hu.unideb.inf.bootstrap_cs08.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {
    @GetMapping("/")
    String showHomepage(){
        return "index";
    }

    @GetMapping("/persons")
    String ijoijdqoinvdana(){
        return "persons";
    }
}
