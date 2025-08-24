package by.svyat.mockclient.configuration;

import by.svyat.mockclient.client.UserClientProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.ExchangeFilterFunctions;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class ClientConfiguration {

    @Bean("externalClient")
    public WebClient userClient(
            UserClientProperties userClientProperties
    ) {
        return WebClient.builder()
                .baseUrl(userClientProperties.getUrl())
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .filter(ExchangeFilterFunctions.basicAuthentication(
                        userClientProperties.getUsername(),
                        userClientProperties.getPassword()
                ))
                .build();
    }
}
