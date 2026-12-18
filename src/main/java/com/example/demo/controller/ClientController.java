package com.example.demo.controller;

import com.example.demo.model.Client;
import com.example.demo.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ClientController {
    private ClientService clientService;

    @Autowired
    ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping("Client/save")
    Client saveClient(@RequestBody Client client) {
        return clientService.saveClient(client);
    }

    @GetMapping("Client/findById")
    Client findById(@RequestParam("id") Long id) {
        return clientService.findById(id);
    }

    @GetMapping("Client/calculateLastWName")
    Integer calculateLastWName(@RequestParam("lastW") String lastW) {
        return clientService.calculateTotalLastWName(lastW);
    }

    @GetMapping("Client/maxMinX2")
    List<Client> maxMinX2() {
        return clientService.maxMinClientBalanceX2();
    }
}
