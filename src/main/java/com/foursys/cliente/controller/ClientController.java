package com.foursys.cliente.controller;

import com.foursys.cliente.application.port.in.CreateClientUseCase;
import com.foursys.cliente.application.port.out.ClientRepositoryPort;
import com.foursys.cliente.domain.dto.ClientUserDTO;
import com.foursys.cliente.domain.model.ClientUser;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/client")
public class ClientController {

    private final CreateClientUseCase createClientUseCase;
    private final ClientRepositoryPort clientRepositoryPort;

    public ClientController(CreateClientUseCase createClientUseCase, ClientRepositoryPort clientRepositoryPort) {
        this.createClientUseCase = createClientUseCase;
        this.clientRepositoryPort = clientRepositoryPort;
    }

    @PostMapping
    public ResponseEntity<ClientUser> createClient(@RequestBody ClientUserDTO client) {
        return ResponseEntity.ok(createClientUseCase.create(client));
    }

    @GetMapping
    public ResponseEntity<List<ClientUser>> listClients() {
        return ResponseEntity.ok(clientRepositoryPort.findAll());
    }
}
