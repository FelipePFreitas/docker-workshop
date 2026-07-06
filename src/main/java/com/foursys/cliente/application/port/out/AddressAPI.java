package com.foursys.cliente.application.port.out;

import feign.Param;
import feign.RequestLine;
import feign.Response;

public interface AddressAPI {

    @RequestLine("GET /api/cep/v1/{cep}")
    Response getAddressByCep(@Param("cep") String cep);
}
