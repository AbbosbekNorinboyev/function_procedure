package uz.brb.function_procedure.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import uz.brb.function_procedure.dto.Response;
import uz.brb.function_procedure.dto.UserDto;
import uz.brb.function_procedure.entity.User;
import uz.brb.function_procedure.exception.CustomException;
import uz.brb.function_procedure.mapper.UserMapper;
import uz.brb.function_procedure.repository.UserRepository;
import uz.brb.function_procedure.repository.custom.CustomUserRepository;
import uz.brb.function_procedure.service.UserService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final CustomUserRepository customUserRepository;

    @Override
    public Response create(UserDto dto) {
        User user = userMapper.toEntity(dto);
        userRepository.save(user);
        return Response.success();
    }

    @Override
    public Response get(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new CustomException("User not found"));
        return Response.success(user);
    }

    @Override
    public Response getAll() {
        List<User> users = userRepository.findAll();
        return Response.success(users);
    }

    @Override
    public Response getByYearAndMonthByFunction(Integer year, Integer month) {
        List<UserDto> users = customUserRepository.getUsersByYearAndMonthByFunction(year, month);
        return Response.success(users);
    }

    @Override
    public Response getByYearAndMonthByProcedure(Integer year, Integer month) {
        List<UserDto> list = customUserRepository.getUsersByYearAndMonthByProcedure(year, month);
        return Response.success(list);
    }
}
