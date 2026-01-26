package uz.pdp.entity;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class AuthPermission {
    private Integer id;
    private String name;
    private String code;
}
