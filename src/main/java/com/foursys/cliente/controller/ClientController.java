package com.foursys.cliente.controller;

import com.foursys.cliente.application.port.in.clients.*;
import com.foursys.cliente.domain.dto.ClientUserDTO;
import com.foursys.cliente.domain.model.ClientUser;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/client")
public class ClientController {
    private final DeleteClientUseCase deleteClientUseCase;
    private final UpdateClientUseCase updateClientUseCase;
    private final FindClientByIdUseCase findClientByIdUseCase;
    private final CreateClientUseCase createClientUseCase;
    private final ListClienteUseCase listClienteUseCase;

    @PostMapping
    public ResponseEntity<@NonNull ClientUser> createClient(@RequestBody ClientUserDTO client) {
        return ResponseEntity.ok(createClientUseCase.create(client));
    }

    @GetMapping
    public ResponseEntity<@NonNull List<ClientUser>> listClients() {
        return ResponseEntity.ok(listClienteUseCase.findAll());
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<@NonNull ClientUser> findById(@PathVariable String uuid) {
        return ResponseEntity.ok(findClientByIdUseCase.findById(uuid));
    }

    @PutMapping("/{uuid}")
    public ResponseEntity<@NonNull ClientUser> update(@PathVariable String uuid, @RequestBody ClientUser clientUser) {
        return ResponseEntity.ok(updateClientUseCase.update(uuid, clientUser));
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<@NonNull Map<String, String>> delete(@PathVariable String uuid) {
        deleteClientUseCase.delete(uuid);
        Map<String, String> response = Map.of("message", "Client deleted successfully");
        return ResponseEntity.ok(response);
    }
}