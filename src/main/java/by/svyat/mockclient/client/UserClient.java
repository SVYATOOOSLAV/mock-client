package by.svyat.mockclient.client;

import by.svyat.mockclient.client.dto.UserDto;
import io.github.resilience4j.reactor.retry.RetryOperator;
import io.github.resilience4j.retry.Retry;
import io.github.resilience4j.retry.RetryConfig;
import io.github.resilience4j.retry.RetryRegistry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
@RequiredArgsConstructor
public class UserClient {

    private final WebClient userClient;
    private final RetryRegistry retryRegistry;

    public Mono<List<UserDto>> getAllUsers(){
        return userClient.get()
                .uri("/api/users")
                .retrieve()
                .bodyToFlux(UserDto.class)
                .collectList();
    }

    public Mono<UserDto> getUser(Long id){
        Retry retry = retryRegistry.retry("userService");

        return userClient.get()
                .uri("/api/users/{id}", id)
                .retrieve()
                .bodyToMono(UserDto.class)
                .transformDeferred(RetryOperator.of(retry));
    }

    public void createUser(UserDto userDto){
        userClient.post()
                .uri("/api/users")
                .bodyValue(userDto)
                .retrieve()
                .bodyToMono(Void.class)
                .block();
    }
}
