package com.example.demo.service;

import com.example.demo.model.Client;

import java.util.List;

public interface ClientService {

    Client saveClient(Client client);

    Client findById(Long id);

    Integer calculateTotalLastWName(String lastW);

    List<Client> maxMinClientBalanceX2();
}
