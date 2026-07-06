package com.foursys.cliente.adapter.out.persistence;

import com.foursys.cliente.application.port.out.ClientRepositoryPort;
import com.foursys.cliente.domain.model.ClientUser;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class ClientUserRepository implements ClientRepositoryPort {

    private final ClientUserJPARepository clientUserJPARepository;

    public ClientUserRepository(ClientUserJPARepository clientUserJPARepository) {
        this.clientUserJPARepository = clientUserJPARepository;
    }

    @Override
    public ClientUser save(ClientUser client) {
        return clientUserJPARepository.save(client);
    }

    @Override
    public List<ClientUser> findAll() {
        return clientUserJPARepository.findAll();
    }
}
