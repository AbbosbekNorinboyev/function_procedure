package uz.brb.function_procedure.exception;

import lombok.RequiredArgsConstructor;
import uz.brb.function_procedure.dto.Response;
import uz.brb.function_procedure.dto.ValidDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptions {
    @ExceptionHandler(UserAlreadyExistsException.class)
    public Response userAlreadyExistsException(final UserAlreadyExistsException e) {
        return Response.error(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(CustomException.class)
    public Response customException(final CustomException e) {
        return Response.error(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Response methodArgumentNotValidException(final MethodArgumentNotValidException e) {
        List<ValidDto> errorList = new ArrayList<>();
        e.getBindingResult().getFieldErrors().forEach(error -> {
            errorList.add(new ValidDto(error.getField(), error.getDefaultMessage()));
        });
        return Response.error(HttpStatus.BAD_REQUEST, errorList);
    }

    @ExceptionHandler(Exception.class)
    public Response handle(final Exception e) {
        return Response.error(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler(HttpClientErrorException.class)
    public Response handle(final HttpClientErrorException e) {
        HttpStatusCode statusCode = e.getStatusCode();
        if (statusCode instanceof HttpStatus status) {
            return Response.error(status, e.getMessage());
        }
        return Response.error(e.getStatusCode(), e.getMessage());
    }
}