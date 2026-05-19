package br.edu.ifpb.sistema_perguntas.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    
    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        String name = (String) session.getAttribute("name");
        String username = (String) session.getAttribute("username");
        
        model.addAttribute("name", name);
        model.addAttribute("username", username);
        
        return "home";
    }
}
