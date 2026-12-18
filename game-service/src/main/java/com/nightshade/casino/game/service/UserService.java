// Achtung: Datei übernommen aus der Vorlage aus Github, muss noch angepasst oder ggf. auch gelöscht werden

package com.nightshade.casino.game.service;

import org.springframework.web.client.RestClient;

import com.nightshade.casino.game.utilities.IError;
import com.nightshade.casino.game.utilities.Result;

public class UserService implements IUserService {

    public UserService(RestClient restClient) {

    }

    @Override
    public Result<Boolean, IError> exists(Long userId) {

        throw new UnsupportedOperationException("Unimplemented method 'exists'");
    }
}