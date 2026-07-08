package com.foursys.cliente.adapter.out.persistence;

import com.foursys.cliente.application.port.out.ClientRepositoryPort;
import com.foursys.cliente.domain.model.ClientUser;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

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

    @Override
    public Optional <ClientUser> findById(String id) {
        return clientUserJPARepository.findById(id);
    }

    @Override
    public void deleteById(String uuid) {
        clientUserJPARepository.deleteById(uuid);
    }
}