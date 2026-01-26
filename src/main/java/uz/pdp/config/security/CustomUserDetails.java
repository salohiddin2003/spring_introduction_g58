package uz.pdp.config.security;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import uz.pdp.entity.AuthPermission;
import uz.pdp.entity.AuthRole;
import uz.pdp.entity.AuthUser;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {

    private final AuthUser authUser;

    public CustomUserDetails(AuthUser authUser) {
        this.authUser = authUser;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        List<GrantedAuthority> authorities = new ArrayList<>();



        for (AuthRole role : authUser.getRoles()) {
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getCode()));
            for (AuthPermission permission : role.getPermissions()) {
                authorities.add(new SimpleGrantedAuthority(permission.getCode()));
            }
        }

        return authorities;
    }

    @Override
    public String getPassword() {
        return authUser.getPassword();
    }

    @Override
    public String getUsername() {
        return authUser.getUsername();
    }

    // shulardan birontasi  tadan false qaytarsa kirolmaysi
    // user aboniment sotib oladi va uni vaqti tugasa false qaytadi
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    // user acountini active va block qilish
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    // Parol 1 yilda yangilanishi kerak
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    // Userni block qilish (false)
    @Override
    public boolean isEnabled() {
        return true;
    }

    public AuthUser getAuthUser() {
        return authUser;
    }
}
