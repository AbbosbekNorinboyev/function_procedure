package uz.brb.function_procedure.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserDto implements Serializable {
    private Long id;

    @NotBlank(message = "username cannot be null or empty")
    private String username;

    @NotBlank(message = "password cannot be null or empty")
    private String password;

    private String fullName;
    private LocalDateTime createdAt;
}