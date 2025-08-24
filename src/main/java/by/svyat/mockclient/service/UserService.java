package by.svyat.mockclient.service;

import by.svyat.mockclient.client.UserClient;
import by.svyat.mockclient.client.dto.UserDto;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserClient userClient;

    public List<UserDto> getAllUsers(){
        return userClient.getAllUsers().block();
    }

    @Retry(name = "userService")
    public UserDto getUserById(Long id){
        return userClient.getUser(id).block();
    }

    public void createUser(UserDto userDto){
        userClient.createUser(userDto);
    }

}
