package uz.pdp.controller;

import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @GetMapping("/dashboard")
    @ResponseBody // bunda page qaytarmaydi faqat String qaytaradi bu holatda
    @PreAuthorize("hasRole('ADMIN')") // boshida role tekshiradi
//    @PostAuthorize("hasRole('ADMIN')") // methodni bajaradi na natija qaytayondsa role ni tekshiradi

    public String dashboard() {
        return "Admin Dashboard";
    }

}
