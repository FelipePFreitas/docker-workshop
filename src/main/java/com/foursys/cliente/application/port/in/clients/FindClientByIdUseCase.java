package com.foursys.cliente.application.port.in.clients;

import com.foursys.cliente.domain.model.ClientUser;

public interface FindClientByIdUseCase {
    ClientUser findById(String uuid);
}
