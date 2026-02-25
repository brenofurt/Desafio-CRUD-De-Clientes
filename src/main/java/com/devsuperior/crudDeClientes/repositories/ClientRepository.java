package com.devsuperior.crudDeClientes.repositories;

import com.devsuperior.crudDeClientes.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {

}
