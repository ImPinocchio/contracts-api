package com.netsolutions.contracts_api.contract.repository;


import com.netsolutions.contracts_api.contract.entity.Contract;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContractRepository extends JpaRepository<Contract, Long> {

    // Al heredar de JpaRepository, ya tenemos gratis métodos como:
    // save(), findAll(), findById(), deleteById()
}