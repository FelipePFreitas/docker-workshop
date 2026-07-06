package com.foursys.cliente.application.port.out;

import com.foursys.cliente.domain.model.ClientUser;
import java.util.List;

public interface ClientRepositoryPort {
    ClientUser save(ClientUser client);

    List<ClientUser> findAll();
}
