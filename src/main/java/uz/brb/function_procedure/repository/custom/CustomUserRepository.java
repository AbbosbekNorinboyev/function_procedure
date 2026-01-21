package uz.brb.function_procedure.repository.custom;

import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import uz.brb.function_procedure.dto.UserDto;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserRepository {
    private final JdbcTemplate jdbcTemplate;

    public List<UserDto> getUsersByYearAndMonthByFunction(Integer year, Integer month) {
        String sql = """
                    SELECT * FROM function_procedure.get_users_by_year_and_month_function(?, ?)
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
        String sql = """
                    CALL function_procedure.get_users_by_year_and_month_procedure(?, ?, ?)
                """;
        return jdbcTemplate.execute((Connection connection) -> {
            List<UserDto> users = new ArrayList<>();
            boolean autoCommit = connection.getAutoCommit();
            connection.setAutoCommit(false); // PostgreSQL cursor uchun majburiy

            CallableStatement callableStatement = connection.prepareCall(sql);
            callableStatement.setInt(1, year);
            callableStatement.setInt(2, month);
            callableStatement.registerOutParameter(3, Types.OTHER); // REF CURSOR
            callableStatement.execute();

            ResultSet resultSet = (ResultSet) callableStatement.getObject(3);
            while (resultSet.next()) {
                UserDto userDto = new UserDto();
                userDto.setId(resultSet.getLong("id"));
                userDto.setUsername(resultSet.getString("username"));
                userDto.setPassword(resultSet.getString("password"));
                userDto.setFullName(resultSet.getString("full_name"));
                userDto.setCreatedAt(resultSet.getTimestamp("created_at").toLocalDateTime());
                users.add(userDto);
            }
            return users;
        });
    }
}
