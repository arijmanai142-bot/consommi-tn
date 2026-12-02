package com.dsi.consommi_tn.services;

import com.dsi.consommi_tn.entities.Marque;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.dsi.consommi_tn.entities.Produit;
import com.dsi.consommi_tn.repository.ProduitRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProduitService {

    private final ProduitRepository produitRepository;

    // Correspond au diagramme de séquence : Verifier Produit (Scan ou Saisie)
    public Optional<Produit> verifierProduitParCodeBarre(String codeBarre) {
        return produitRepository.findByCodeBarre(codeBarre);
    }

    public List<Produit> verifierProduitParNom(String nom) {
        return produitRepository.findByNomContainingIgnoreCase(nom);
    }

    // Critères de recherche multicritères (Diagramme de séquence de recherche)
    public List<Produit> rechercherParPrix(float prix) {
        return produitRepository.rechercherParPrix(prix);
    }

    public List<Produit> rechercherParQualite(String qualite) {
        return produitRepository.rechercherParQualite(qualite);
    }

    public List<Produit> rechercherParLocalisation(String localisation) {
        return produitRepository.rechercherParLocalisation(localisation);
    }

    // Actions Admin : Gérer Produit
    public Produit ajouterOuModifierProduit(Produit produit) {
        // Logique de vérification automatique du statut de boycott basé sur la marque
        if (produit.getMarque() != null && produit.getMarque().isCollaborateurIsrael()) {
            produit.setStatutBoycotte("BOYCOTTE");
        } else {
            produit.setStatutBoycotte("NON_BOYCOTTE");
        }
        return produitRepository.save(produit);
    }

    public void supprimerProduit(Long id) {
        produitRepository.deleteById(id);
    }

    // Simulation de la séquence "Extraction des produits boycottés par scrapping"
    public void simulerScrappingEtImport(String urlSource) {
        System.out.println("Scrapping des données depuis : " + urlSource);
    }
}