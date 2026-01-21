package uz.brb.function_procedure.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import uz.brb.function_procedure.dto.Response;
import uz.brb.function_procedure.dto.UserDto;
import uz.brb.function_procedure.service.BaseUrl;
import uz.brb.function_procedure.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(BaseUrl.V1 + BaseUrl.USER)
public class UserController {
    private final UserService userService;

    @PostMapping(BaseUrl.CREATE)
    public Response create(@Valid @RequestBody UserDto dto) {
        return userService.create(dto);
    }

    @GetMapping(BaseUrl.GET)
    public Response get(@RequestParam("id") Long id) {
        return userService.get(id);
    }

    @GetMapping(BaseUrl.GET + BaseUrl.ALL)
    public Response getAll() {
        return userService.getAll();
    }

    @GetMapping(BaseUrl.GET + "/year-and-month-by-function")
    public Response getByYearAndMonth(@RequestParam("year") Integer year,
                                      @RequestParam("month") Integer month) {
        return userService.getByYearAndMonthByFunction(year, month);
    }

    @GetMapping(BaseUrl.GET + "/year-and-month-by-procedure")
    public Response getByYearAndMonthByProcedure(@RequestParam("year") Integer year,
                                                 @RequestParam("month") Integer month) {
        return userService.getByYearAndMonthByProcedure(year, month);
    }
}