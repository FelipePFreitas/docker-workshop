package com.foursys.cliente.application.port.out;

import java.util.List;
import com.foursys.cliente.domain.model.Address;

public interface AddressRepositoryPort {
    Address save(Address client);
    List<Address> findAll();
}
