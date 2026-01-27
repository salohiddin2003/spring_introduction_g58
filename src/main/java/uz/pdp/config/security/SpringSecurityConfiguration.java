package uz.pdp.config.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.HttpSecurityBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@EnableWebSecurity
//@EnableGlobalMethodSecurity
// user roli bormi yo yoqmi check
@EnableMethodSecurity(
        prePostEnabled = true,  // @PreAuthorize ni ishlatib beradi (true) da
        securedEnabled = true,  // @Secured ni ishlatib beradi, not multi role
        jsr250Enabled = true    // @RolesAllowed ni ishlatib beradi, multi role
)
public class SpringSecurityConfiguration {
    private final CustomUserDetailsService customUserDetailsService;
    private final CustomAuthenticatedFailerHandler customAuthenticatedFailerHandler;

    private final String[] PUBLIC_URLS = {
            "/auth/register",
            "/auth/login",
            "/auth/logout",
            "/auth/homeModel",
            "/home",
            "/userinfo",
            "/test",
            "/css/**",
            "/js/**"
    };

    public SpringSecurityConfiguration(CustomUserDetailsService customUserDetailsService, CustomAuthenticatedFailerHandler customAuthenticatedFailerHandler) {
        this.customUserDetailsService = customUserDetailsService;
        this.customAuthenticatedFailerHandler = customAuthenticatedFailerHandler;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Tashqi turgan manbadan post va get sorovlar kelmaydi
                // .csrf(csrf -> csrf.disable()) // CSRF ni o'chirish (faqat test uchun)
                .userDetailsService(customUserDetailsService)
                .authorizeHttpRequests(authorize -> authorize
                                .requestMatchers(PUBLIC_URLS).permitAll()
                                // Role boyicha dashboard chiqarish
//                                . // faqat user lar uchun ruxsat
                                .anyRequest().authenticated()
                        // fullyAuthenticated - rememberMe (session) ishlamay qoladi
                        // barcha api larni autentifikatsiyadan otqazish kerak
                );

        http.formLogin()
                .loginPage("/auth/login")
                .usernameParameter("uname")
                .passwordParameter("pswd")
                .defaultSuccessUrl("/homeModel", false)
                .failureHandler(customAuthenticatedFailerHandler); //Notogri login or password kiritsak

        // true bulsa har doim shu
        // agar siz logout bolib chiqib ketsaiz siz yana login qikib kirganimda shunga otadi (true)
        // (false) da siz qaysi pagedan logout bolib chiqib ketgan bolsaiz

        http.logout()
                .logoutUrl("/auth/logout")
                .deleteCookies("JSESSIONID")
                .clearAuthentication(true)
                .logoutRequestMatcher(new AntPathRequestMatcher("/auth/logout", "POST"));

        http.rememberMe()
                .rememberMeParameter("rememberMe")
                .rememberMeCookieName("remember-me-cookie")
                .tokenValiditySeconds(24 * 60 * 60)
                .key("secret_key")
                .userDetailsService(customUserDetailsService);
        return http.build();
    }
    @Bean
    public PasswordEncoder passwordEncoder() {
//        return NoOpPasswordEncoder.getInstance(); // faqat test uchun
        return new BCryptPasswordEncoder();
    }

//    @Bean
//    public UserDetailsService userDetailsService() {
//        UserDetails userDetail = User.withDefaultPasswordEncoder() // faqat test uchun ishlatilsin
//                .username("user")
//                .password("123")
//                .roles("user")
//                .build();
//
//        UserDetails adminDetail = User.withDefaultPasswordEncoder()
//                .username("admin")
//                .password("123")
//                .roles("admin")
//                .build();
//        return new InMemoryUserDetailsManager(userDetail, adminDetail);
//    }
}
