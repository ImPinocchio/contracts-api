package com.netsolutions.contracts_api.contract.service;

import com.netsolutions.contracts_api.client.ClientClient;
import com.netsolutions.contracts_api.contract.dto.ContractCreateDto;
import com.netsolutions.contracts_api.contract.dto.ContractDto;
import com.netsolutions.contracts_api.contract.entity.Contract;
import com.netsolutions.contracts_api.contract.enums.ContractStatus;
import com.netsolutions.contracts_api.contract.repository.ContractRepository;
import feign.FeignException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContractService {

    private final ContractRepository contractRepository;
    private final ClientClient clientClient;

    public ContractService(ContractRepository contractRepository, ClientClient clientClient) {
        this.contractRepository = contractRepository;
        this.clientClient = clientClient;
    }

    // CREAR CONTRATO
    public ContractDto createContract(ContractCreateDto createDto) {
        try {
            clientClient.obtenerCliente(createDto.getClientId());
        } catch (FeignException.NotFound e) {
            throw new RuntimeException("Error: El cliente con ID " + createDto.getClientId() + " no existe en el sistema de Clientes.");
        } catch (Exception e) {
            throw new RuntimeException("Error al comunicarse con el servicio de Clientes.");
        }

        //CREAR EL CONTRATO Solo guardamos el ID
        Contract contract = new Contract();
        contract.setIdentificador(createDto.getIdentificador());
        contract.setFechaInicio(createDto.getFechaInicio());
        contract.setFechaFin(createDto.getFechaFin());
        contract.setMontoMensual(createDto.getMontoMensual());
        contract.setEstado(createDto.getEstado());
        contract.setClientId(createDto.getClientId()); // Guardamos solo el número

        Contract savedContract = contractRepository.save(contract);
        return toDto(savedContract);
    }

    // LISTAR TODOS
    public List<ContractDto> getAllContracts() {
        return contractRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    // GET POR ID
    public ContractDto getContractById(Long id) {
        Contract contract = contractRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: Contrato no encontrado"));
        return toDto(contract);
    }

    // ACTUALIZAR
    public ContractDto updateContract(Long id, ContractCreateDto updateDto) {
        Contract contract = contractRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: Contrato no encontrado"));

        // Validamos si el cliente existe
        try {
            clientClient.obtenerCliente(updateDto.getClientId());
        } catch (FeignException.NotFound e) {
            throw new RuntimeException("Error: El cliente indicado no existe.");
        }

        contract.setIdentificador(updateDto.getIdentificador());
        contract.setFechaInicio(updateDto.getFechaInicio());
        contract.setFechaFin(updateDto.getFechaFin());
        contract.setMontoMensual(updateDto.getMontoMensual());
        contract.setEstado(updateDto.getEstado());
        // Actualizamos el ID del cliente
        contract.setClientId(updateDto.getClientId());

        Contract updatedContract = contractRepository.save(contract);
        return toDto(updatedContract);
    }

    // BORRADO LÓGICO
    public void deleteContract(Long id) {
        Contract contract = contractRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: Contrato no encontrado"));

        contract.setEstado(ContractStatus.CANCELADO);
        contractRepository.save(contract);
    }

    // RESTAURAR
    public ContractDto restoreContract(Long id) {
        Contract contract = contractRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: Contrato no encontrado"));

        contract.setEstado(ContractStatus.ACTIVO);
        Contract updatedContract = contractRepository.save(contract);
        return toDto(updatedContract);
    }

    // CONVERTIDOR A DTO (Mapper)
    public ContractDto toDto(Contract contract) {
        ContractDto dto = new ContractDto();
        dto.setId(contract.getId());
        dto.setIdentificador(contract.getIdentificador());
        dto.setFechaInicio(contract.getFechaInicio());
        dto.setFechaFin(contract.getFechaFin());
        dto.setMontoMensual(contract.getMontoMensual());
        dto.setEstado(contract.getEstado());
        // Mapeamos directo el ID
        dto.setClientId(contract.getClientId());

        return dto;
    }
}



