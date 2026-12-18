package com.example.demo.service;

import com.example.demo.exception.ClientNotFoundException;
import com.example.demo.exception.PhonesNotFoundException;
import com.example.demo.model.Client;
import com.example.demo.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClientServiceImpl implements ClientService {

    private ClientRepository clientRepository;

    @Autowired
    ClientServiceImpl(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public Client saveClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public Client findById(Long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("Id is not be negative or zero");
        }

        Optional<Client> found = clientRepository.findById(id);

        if (found.isEmpty()) {
            throw new ClientNotFoundException("Client not found by id " + id);
        }

        return found.get();
    }

    @Override
    public Integer calculateTotalLastWName(String lastW) {
        List<Client> allClients = clientRepository.findAll();
        int total = 0;
        for (Client client : allClients) {
            if (client.getName().endsWith(lastW)) {
                total += client.getBalance();
            }
        }

        return total;
    }

}
