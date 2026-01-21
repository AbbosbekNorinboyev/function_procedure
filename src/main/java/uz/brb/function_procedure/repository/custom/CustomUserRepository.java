package uz.brb.function_procedure.repository.custom;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import uz.brb.function_procedure.dto.UserDto;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserRepository {
    private final JdbcTemplate jdbcTemplate;

    public List<UserDto> getUsersByYearAndMonth(Integer year, Integer month) {
        String sql = """
                    SELECT * FROM function_procedure.get_users_by_year_and_month(?, ?)
                """;
        return jdbcTemplate.query(
                sql,
                new Object[]{year, month},
                (rs, rowNum) -> {
                    UserDto userDto = new UserDto();
                    userDto.setId(rs.getLong("id"));
                    userDto.setUsername(rs.getString("username"));
                    userDto.setPassword(rs.getString("password"));
                    userDto.setFullName(rs.getString("full_name"));
                    userDto.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
                    return userDto;
                }
        );
    }

    public List<UserDto> getUsersByYearAndMonthByProcedure(Integer year, Integer month) {
        return null;
    }
}
