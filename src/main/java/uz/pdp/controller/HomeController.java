package uz.pdp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.dto.UserCreator;

import java.util.UUID;

@Controller
public class  HomeController {

    @GetMapping("/home")
    public String home() {
        return "home";
    }
    @GetMapping("/homeModel/{userId}")
    public ModelAndView homeModel(
            @PathVariable(name = "userId") UUID id,
            @RequestParam(name = "username", required = false) String username,
            @RequestParam(name = "email", required = false) String email

    ) {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("home");
        modelAndView.addObject("uuid", id );
        modelAndView.addObject("username", username == null ? "anonim user" : username );
        return modelAndView;
    }

    @PutMapping("/userCreator")
    public ModelAndView homePost(
            @RequestBody UserCreator creator
            ) {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("user");
        modelAndView.addObject("firstName", creator.firstName());
        modelAndView.addObject("lastName", creator.lastName());
        modelAndView.addObject("age", creator.age());
        return modelAndView;
    }
}
