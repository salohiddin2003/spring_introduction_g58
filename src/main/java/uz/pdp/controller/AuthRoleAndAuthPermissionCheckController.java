 package uz.pdp.controller;

import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody // faqat data qaytarish uchun
public class AuthRoleAndAuthPermissionCheckController {
    // 1 ta role kiroladi
    @GetMapping("/has_admin_role")
    @PreAuthorize("hasRole('ADMIN')")
    public String has_admin_role() {
        return "Admin has_admin_role";
    }

    // 1 ta role kiroladi
    @GetMapping("/has_user_role")
    @PreAuthorize("hasRole('USER')")
    public String has_user_role() {
        return "Admin has_user_role";
    }

    // 1 ta role kiroladi
    @GetMapping("/has_manager_role")
    @PreAuthorize("hasRole('MANAGER')")
    public String has_manager_role() {
        return "Admin has_manager_role";
    }


    // 2 ta role kiroladi
    @GetMapping("/has_user_admin_role")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public String has_user_admin_role() {
        return "Admin has_user_admin_role";
    }

    @GetMapping("/has_delete_manager_create_user_permission")
    @PreAuthorize("hasAnyAuthority('DELETE_MANAGER', 'CREATE_USER')")
    public String has_delete_manager_create_user_permission() {
        return "has_delete_manager_create_user_permission";
    }
}
