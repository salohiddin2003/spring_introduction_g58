package uz.pdp.dao;

import lombok.NonNull;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import uz.pdp.entity.AuthUser;

import java.util.HashMap;
import java.util.Objects;
import java.util.Optional;
import java.util.Stack;

@Component
public class AuthUserDao {
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public AuthUserDao(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }
 // register
    public Integer save(@NonNull AuthUser authUser) {
        String sql = "insert into auth_user(username, password, role) values (:username, :password, :role);";

         var parameterSource = new MapSqlParameterSource()
                .addValue("username", authUser.getUsername())
                .addValue("password", authUser.getPassword())
                .addValue("role", "USER");

        var keyHolder = new GeneratedKeyHolder();
        namedParameterJdbcTemplate.update(sql, parameterSource, keyHolder , new String[]{"id"});
        return (Integer) keyHolder.getKeys().get("id");
    }

    // login
    public Optional<AuthUser> findbyUsername(@NonNull String username) {
        String sql = "select id, username, password, role from auth_user where username = :username";

        var parameterSource = new MapSqlParameterSource()
                .addValue("username", username);

        try {
            return Optional.of(namedParameterJdbcTemplate.queryForObject(sql, parameterSource,
                    (rs, rowNum) -> AuthUser.builder()
                            .id(rs.getInt("id"))
                            .username(rs.getString("username"))
                            .password(rs.getString("password"))
//                            .role(rs.getString("role"))
                            .build()));
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
