package com.foursys.cliente.application.service;

import com.foursys.cliente.application.port.in.clients.CreateClientUseCase;
import com.foursys.cliente.application.port.out.ClientRepositoryPort;
import com.foursys.cliente.domain.dto.AddressDTO;
import com.foursys.cliente.domain.dto.ClientUserDTO;
import com.foursys.cliente.domain.model.Address;
import com.foursys.cliente.domain.model.ClientUser;
import java.time.OffsetDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateClientService implements CreateClientUseCase {

    private final ClientRepositoryPort clientRepositoryPort;
    private final AddressService addressService;

    public CreateClientService(ClientRepositoryPort clientRepositoryPort, AddressService addressService) {
        this.clientRepositoryPort = clientRepositoryPort;
        this.addressService = addressService;
    }

    @Override
    @Transactional
    public ClientUser create(ClientUserDTO request) {
        ClientUser clientUser = new ClientUser();
        clientUser.setName(request.name());
        clientUser.setEmail(request.email());
        clientUser.setPhone(request.phone());
        clientUser.setCep(request.cep());
        clientUser.setCreateDate(OffsetDateTime.now().toString());
        clientUser.setAddress(toAddress(addressService.getAddressByCEP(request.cep())));
        
        return clientRepositoryPort.save(clientUser);
    }
    
    private Address toAddress(AddressDTO addressDto) {
        return new Address(
                addressDto.street(),
                addressDto.cep(),
                addressDto.state(),
                addressDto.city(),
                addressDto.neighborhood(),
                addressDto.service()
        );
    }

}
