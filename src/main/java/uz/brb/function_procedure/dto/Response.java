package uz.brb.function_procedure.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Response implements Serializable {
    private String message;
    private Integer code;
    private HttpStatus status;
    private Object data;

    public static Response success() {
        return Response.builder()
                .code(HttpStatus.OK.value())
                .status(HttpStatus.OK)
                .message("OK")
                .build();
    }

    public static Response success(Object data) {
        return Response.builder()
                .code(HttpStatus.OK.value())
                .status(HttpStatus.OK)
                .message("OK")
                .data(data)
                .build();
    }

    public static Response success(List<?> data) {
        return Response.builder()
                .code(HttpStatus.OK.value())
                .status(HttpStatus.OK)
                .message("OK")
                .data(data)
                .build();
    }

    public static Response success(HttpStatus status) {
        return Response.builder()
                .code(status.value())
                .status(status)
                .message("OK")
                .build();
    }

    public static Response error(HttpStatus status) {
        return Response.builder()
                .code(status.value())
                .status(status)
                .message(status.getReasonPhrase())
                .build();
    }

    public static Response error(HttpStatus status, String message) {
        return Response.builder()
                .code(status.value())
                .status(status)
                .message(message)
                .build();
    }

    public static Response error(HttpStatus status, List<?> data) {
        return Response.builder()
                .code(status.value())
                .status(status)
                .data(data)
                .build();
    }

    public static Response error(HttpStatusCode code, String message) {
        return Response.builder()
                .code(code.value())
                .message(message)
                .build();
    }
}