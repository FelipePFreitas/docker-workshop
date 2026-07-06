package com.foursys.cliente.adapter.out.persistence;

import com.foursys.cliente.domain.model.ClientUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientUserJPARepository extends JpaRepository<ClientUser, String> {
}
