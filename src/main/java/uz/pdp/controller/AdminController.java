package uz.pdp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.dto.UserCreator;
import uz.pdp.entity.User;

import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @GetMapping("/users")
    public ModelAndView usersPage() {
        ModelAndView modelAndView = new ModelAndView("admin/users");
        modelAndView.addObject("users", List.of(
                new User(UUID.randomUUID(), "user1", "pass1", "USER"),
                new User(UUID.randomUUID(), "user2", "pass2", "ADMIN"),
                new User(UUID.randomUUID(), "user3", "pass3", "USER")
        ));
        return modelAndView;
    }
}
