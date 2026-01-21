package uz.brb.function_procedure.service;

import uz.brb.function_procedure.dto.Response;
import uz.brb.function_procedure.dto.UserDto;

public interface UserService {
    Response create(UserDto dto);

    Response get(Long id);

    Response getAll();

    Response getByYearAndMonthByFunction(Integer year, Integer month);

    Response getByYearAndMonthByProcedure(Integer year, Integer month);
}