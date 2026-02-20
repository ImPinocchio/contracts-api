package com.netsolutions.contracts_api.client;

import com.netsolutions.contracts_api.config.FeignClientConfig;
import com.netsolutions.contracts_api.contract.dto.ClientDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "ms-clients", url = "${CLIENTS_SERVICE_URL}", configuration = FeignClientConfig.class)
public interface ClientClient {

    @GetMapping("/{id}")
    ClientDto obtenerCliente(@PathVariable("id") Long id);
}