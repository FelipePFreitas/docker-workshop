package com.foursys.cliente.application.port.in.clients;

import com.foursys.cliente.domain.model.ClientUser;

import java.util.List;

public interface ListClienteUseCase {
    List<ClientUser> findAll();
}
