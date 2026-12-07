package fr.ynov.catalogue.service;

import fr.ynov.catalogue.model.Produit;
import fr.ynov.catalogue.repository.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProduitService {

    @Autowired
    ProduitRepository repo;

    public List<Produit> tous() {
        return repo.findAll();
    }

    public Produit trouver(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit introuvable"));
    }

    public Produit creer(Produit p) {
        p.setId(null);
        p.setDateCreation(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH'h'mm")));
        if (p.getStatutCode() == 0) {
            p.setStatutCode(1);
        }
        return repo.save(p);
    }

    public Produit modifier(Long id, Produit p) {
        Produit existant = trouver(id);
        existant.setNomProduit(p.getNomProduit());
        existant.setReference(p.getReference());
        existant.setPrix_unitaire(p.getPrix_unitaire());
        existant.setPrixAchat(p.getPrixAchat());
        existant.setStock(p.getStock());
        existant.setCategorie(p.getCategorie());
        existant.setStatutCode(p.getStatutCode());
        return repo.save(existant);
    }

    public void supprimer(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit introuvable");
        }
        repo.deleteById(id);
    }

    public List<Produit> chercher(String categorie, String motCle) {
        return repo.rechercher(categorie, motCle);
    }

    public Map<String, Object> decrementerStock(Long id, int qte) {
        if (qte <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La quantite doit etre positive");
        }

        Produit p = trouver(id);
        if (p.getStock() < qte) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Stock insuffisant");
        }

        p.setStock(p.getStock() - qte);
        repo.save(p);

        Map<String, Object> resultat = new HashMap<>();
        resultat.put("id", p.getId());
        resultat.put("stockRestant", p.getStock());
        return resultat;
    }

    public Map<String, Object> statistiques() {
        List<Produit> produits = repo.findAll();
        double valeurStock = 0;
        for (Produit p : produits) {
            valeurStock = valeurStock + p.getPrixAchat() * p.getStock();
        }

        Map<String, Object> stats = new HashMap<>();
        stats.put("nombreProduits", produits.size());
        stats.put("valeurStockAuPrixAchat", valeurStock);
        return stats;
    }
}
