// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.banking.service.transaction;

import org.springframework.web.client.RestClient;

import com.nightshade.casino.banking.utilities.transaction.IError;
import com.nightshade.casino.banking.utilities.transaction.Result;

public class UserService implements IUserService {

    public UserService(RestClient restClient) {

    }

    @Override
    public Result<Boolean, IError> exists(Long userId) {

        throw new UnsupportedOperationException("Unimplemented method 'exists'");
    }
}