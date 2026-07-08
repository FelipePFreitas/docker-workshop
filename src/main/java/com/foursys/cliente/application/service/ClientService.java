package com.foursys.cliente.application.service;

import com.foursys.cliente.application.port.in.clients.DeleteClientUseCase;
import com.foursys.cliente.application.port.in.clients.FindClientByIdUseCase;
import com.foursys.cliente.application.port.in.clients.ListClienteUseCase;
import com.foursys.cliente.application.port.in.clients.UpdateClientUseCase;
import com.foursys.cliente.application.port.out.ClientRepositoryPort;
import com.foursys.cliente.domain.model.ClientUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService implements FindClientByIdUseCase, UpdateClientUseCase, DeleteClientUseCase, ListClienteUseCase {

    private final ClientRepositoryPort clientRepositoryPort;

    @Override
    @Transactional(readOnly = true)
    public ClientUser findById(String uuid) {

        return clientRepositoryPort.findById(uuid).orElseThrow(() -> new RuntimeException("Not found"));
    }

    @Override
    @Transactional
    public ClientUser update(String uuid, ClientUser clientUser) {

        ClientUser clientUserExist =
                clientRepositoryPort.findById(uuid).orElseThrow(() -> new RuntimeException("Not found"));;

        clientUserExist.setName(clientUser.getName());
        clientUserExist.setEmail(clientUser.getEmail());
        clientUserExist.setCep(clientUser.getCep());
        clientUserExist.setPhone(clientUser.getPhone());

        return clientRepositoryPort.save(clientUserExist);
    }

    @Override
    @Transactional
    public void delete(String uuid) {
        clientRepositoryPort.deleteById(uuid);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ClientUser> findAll() {
        return clientRepositoryPort.findAll();
    }
}
