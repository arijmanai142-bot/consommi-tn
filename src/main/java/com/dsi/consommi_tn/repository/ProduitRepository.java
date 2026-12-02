package com.dsi.consommi_tn.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.dsi.consommi_tn.entities.Produit;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    Optional<Produit> findByCodeBarre(String codeBarre);

    List<Produit> findByNomContainingIgnoreCase(String nom);

    @Query("SELECT p FROM Produit p JOIN p.magasinsDispo m WHERE m.prix <= :prixMax")
    List<Produit> rechercherParPrix(@Param("prixMax") float prixMax);

    @Query("SELECT p FROM Produit p JOIN p.magasinsDispo m WHERE m.qualite = :qualite")
    List<Produit> rechercherParQualite(@Param("qualite") String qualite);

    @Query("SELECT p FROM Produit p JOIN p.magasinsDispo m WHERE m.local = :localisation")
    List<Produit> rechercherParLocalisation(@Param("localisation") String localisation);
}