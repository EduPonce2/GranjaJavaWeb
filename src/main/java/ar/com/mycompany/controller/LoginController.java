package ar.com.mycompany.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "templates/login"; // porque tus vistas están en /resources/templates/login.html
    }
}
