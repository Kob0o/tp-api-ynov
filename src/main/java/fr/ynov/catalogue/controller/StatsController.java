package fr.ynov.catalogue.controller;

import fr.ynov.catalogue.service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    @Autowired
    ProduitService service;

    @GetMapping
    public Map<String, Object> stats() {
        return service.statistiques();
    }
}
