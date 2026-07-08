package com.foursys.cliente.application.port.out;

import com.foursys.cliente.domain.model.ClientUser;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClientRepositoryPort {
    ClientUser save(ClientUser client);

    List<ClientUser> findAll();

    Optional <ClientUser> findById(String id);

    void deleteById(String uuid);
}
