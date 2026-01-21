package com.example.SmartContactManager.controller;

import com.example.SmartContactManager.dao.UserRepository;
import com.example.SmartContactManager.entity.User;
import com.example.SmartContactManager.helper.Message;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MyController {

    @Autowired
    private UserRepository userRepository;

// home page handler
    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("title","Home - smart contact manager ");
        return "home";
    }

// about page handler
    @GetMapping("/about")
    public String about(Model model){
        model.addAttribute("title","About - Smart contact management ");
        return "about";
    }

    // signup page handler
    @RequestMapping(value = "/signup",method = RequestMethod.GET)
    public String signUP(Model model){
        model.addAttribute("title","SignUP - Smart contact Manager");
        model.addAttribute("user",new User());
        return "signUp";
    }

    // login page handler
    @GetMapping("/login")
    public String logIn(Model model ){
        model.addAttribute("title","LogIn - Smart contact manager");
        return "login";
    }

    // handler for signup page

    @RequestMapping(value = "/do-register",method = RequestMethod.POST)
    public String registration(@ModelAttribute("user") User user, @RequestParam(value = "agreement", defaultValue = "false") Boolean agreement, Model model, HttpSession session) {
        try {

            if (!agreement) {
                throw new Exception("Please select terms and conditioned");
            }

            user.setRole("ROLE_USER");
            user.setEnabled(true);

            System.out.println("Agreement : " + agreement);
            System.out.println("User " + user);
            User result = this.userRepository.save(user);

            model.addAttribute("user", new User());
            session.setAttribute("message",new Message("Successfully Registered !! " ,"alert-success"));
            return "signUp";
        }catch (Exception e){
            e.printStackTrace();
            model.addAttribute("user",user);
            session.setAttribute("message",new Message("Something went wrong !! " +e.getMessage(),"alert-danger"));

            return "signUp";


        }

    }





}
