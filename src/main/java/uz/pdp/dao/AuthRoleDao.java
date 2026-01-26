package uz.pdp.dao;

import lombok.NonNull;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Component;
import uz.pdp.entity.AuthRole;
import uz.pdp.entity.AuthUser;

import java.util.List;
import java.util.Optional;

@Component
public class AuthRoleDao {
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public AuthRoleDao(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    public List<AuthRole> findAuthRolesByUserId(@NonNull Integer userId) {
        String sql = "select ar.* from authroles ar inner join authuser_authroles auar on ar.id = auar.role_id where auar.user_id = :userId;";

        var parameterSource = new MapSqlParameterSource()
                .addValue("userId", userId);

         return namedParameterJdbcTemplate.query(sql, parameterSource,
                (rs, rowNum) -> AuthRole.builder()
                        .id(rs.getInt("id"))
                        .name(rs.getString("name"))
                        .code(rs.getString("code"))
                        .build());
    }
}
