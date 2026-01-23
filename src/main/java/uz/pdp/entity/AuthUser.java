package uz.pdp.entity;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class AuthUser {
    private Integer id;
    private String username;
    private String password;
    private String role;

}
