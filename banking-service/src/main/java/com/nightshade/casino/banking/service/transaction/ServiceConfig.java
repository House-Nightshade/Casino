// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.service.transaction;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;


@Configuration
public class ServiceConfig {

    @Bean
    public IUserService userService(@Value("${user.service.url}") String userServiceUrl) {

        var restClient = RestClient.builder()
            .baseUrl(userServiceUrl)
            .build();

        return new UserService(restClient);
    }
}