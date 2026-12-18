// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.service.transaction;

import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import com.nightshade.casino.banking.utilities.transaction.IError;
import com.nightshade.casino.banking.utilities.transaction.Result;

public class UserService implements IUserService {

    private static final String USER_PATH = "/api/user/{userId}";

    private final RestClient restClient;

    public UserService(RestClient restClient) {

        this.restClient = restClient;
    }

    @Override
    public Result<Boolean, IError> exists(Long userId) {

        try {

            restClient.get()
                .uri(USER_PATH, userId)
                .retrieve()
                .toBodilessEntity();

            return Result.success(true);
        }
        catch (HttpClientErrorException.NotFound exception) {

            return Result.success(false);
        }
        catch (RestClientException exception) {

            return Result.failure(EServiceError.VERIFICATION_FAILED);
        }
    }
}