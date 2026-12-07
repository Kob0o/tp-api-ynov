package fr.ynov.catalogue.controller;

import fr.ynov.catalogue.model.Produit;
import fr.ynov.catalogue.service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    @Autowired
    ProduitService service;

    @GetMapping
    public List<Produit> getAll(
            @RequestParam(required = false) String categorie,
            @RequestParam(required = false) String q) {
        if (categorie != null || q != null) {
            return service.chercher(categorie, q);
        }
        return service.tous();
    }

    @GetMapping("/{id}")
    public Produit getById(@PathVariable Long id) {
        return service.trouver(id);
    }

    @PostMapping
    public ResponseEntity<Produit> create(@RequestBody Produit produit) {
        Produit cree = service.creer(produit);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(cree.getId())
                .toUri();
        return ResponseEntity.created(location).body(cree);
    }

    @PutMapping("/{id}")
    public Produit update(@PathVariable Long id, @RequestBody Produit produit) {
        return service.modifier(id, produit);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    // Action metier = sous-ressource (vu en cours)
    @PostMapping("/{id}/stock-decrement")
    public Map<String, Object> decrementerStock(
            @PathVariable Long id,
            @RequestParam int qte) {
        return service.decrementerStock(id, qte);
    }
}
