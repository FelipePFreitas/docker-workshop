package com.foursys.cliente.application.port.in;

import com.foursys.cliente.domain.dto.ClientUserDTO;
import com.foursys.cliente.domain.model.ClientUser;

public interface CreateClientUseCase {
    ClientUser create(ClientUserDTO client);
}
