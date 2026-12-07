package fr.ynov.catalogue.repository;

import fr.ynov.catalogue.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Long> {

    List<Produit> findByCategorie(String categorie);

    @Query("SELECT p FROM Produit p WHERE "
            + "(:categorie IS NULL OR p.categorie = :categorie) AND "
            + "(:motCle IS NULL OR LOWER(p.nomProduit) LIKE LOWER(CONCAT('%', :motCle, '%')))")
    List<Produit> rechercher(@Param("categorie") String categorie, @Param("motCle") String motCle);
}
