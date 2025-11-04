package com.smidev.appclientes.persistence.repositories;


import com.azure.spring.data.cosmos.repository.CosmosRepository;
import com.smidev.appclientes.persistence.entities.Cliente;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository  extends CosmosRepository<Cliente, String> {

}
