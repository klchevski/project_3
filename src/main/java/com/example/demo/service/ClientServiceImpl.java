package com.example.demo.service;

import com.example.demo.exception.ClientNotFoundException;
import com.example.demo.model.Client;
import com.example.demo.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

    @Override
    public List<Client> maxMinClientBalanceX2() {
        List<Client> allClients = clientRepository.findAll();
        ArrayList<Client> clientArrayList = new ArrayList<>();
        Client maxClient = null;
        Client minClient = allClients.get(0);
        int max = 0;
        int min = allClients.get(0).getBalance();

        for (Client client : allClients) {
            if (client.getBalance() > max) {
                maxClient = client;
                max = client.getBalance();
            }

            if (client.getBalance() < min) {
                minClient = client;
                min = client.getBalance();
            }
        }

        maxClient.setBalance(max * 2);
        minClient.setBalance(min * 2);

        clientArrayList.add(maxClient);
        clientArrayList.add(minClient);

        return clientArrayList;
    }

}
