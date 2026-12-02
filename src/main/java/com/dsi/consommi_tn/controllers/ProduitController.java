package com.dsi.consommi_tn.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.dsi.consommi_tn.entities.Produit;
import com.dsi.consommi_tn.services.ProduitService;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Pour l'intégration future avec Angular
public class ProduitController {

    private final ProduitService produitService;

    // 1. VERIFICATION (Scan & Saisie Manuelle)
    @GetMapping("/verification/scan/{codeBarre}")
    public ResponseEntity<?> verifierProduit(@PathVariable String codeBarre) {
        return produitService.verifierProduitParCodeBarre(codeBarre)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/verification/saisir")
    public ResponseEntity<List<Produit>> saisirProduit(@RequestParam String nom) {
        return ResponseEntity.ok(produitService.verifierProduitParNom(nom));
    }

    // 2. RECHERCHE MULTI-CRITERES
    @GetMapping("/recherche/prix")
    public ResponseEntity<List<Produit>> rechercherParPrix(@RequestParam float maxPrix) {
        return ResponseEntity.ok(produitService.rechercherParPrix(maxPrix));
    }

    @GetMapping("/recherche/qualite")
    public ResponseEntity<List<Produit>> rechercherParQualite(@RequestParam String qualite) {
        return ResponseEntity.ok(produitService.rechercherParQualite(qualite));
    }

    @GetMapping("/recherche/localisation")
    public ResponseEntity<List<Produit>> rechercherParLocalisation(@RequestParam String local) {
        return ResponseEntity.ok(produitService.rechercherParLocalisation(local));
    }

    // 3. ESPACE ADMINISTRATEUR (Gérer Produit)
    @PostMapping("/admin/gerer")
    public ResponseEntity<Produit> ajouterProduit(@RequestBody Produit produit) {
        return ResponseEntity.ok(produitService.ajouterOuModifierProduit(produit));
    }

    @PutMapping("/admin/gerer/{id}")
    public ResponseEntity<Produit> modifierProduit(@PathVariable Long id, @RequestBody Produit produit) {
        produit.setId(id);
        return ResponseEntity.ok(produitService.ajouterOuModifierProduit(produit));
    }

    @DeleteMapping("/admin/gerer/{id}")
    public ResponseEntity<Void> supprimerProduit(@PathVariable Long id) {
        produitService.supprimerProduit(id);
        return ResponseEntity.noContent().build();
    }

    // 4. SCRAPPING (Diagramme de séquence Scraping)
    @PostMapping("/admin/scrapping")
    public ResponseEntity<String> extraireProduitsBoycottes(@RequestParam String sourceUrl) {
        produitService.simulerScrappingEtImport(sourceUrl);
        return ResponseEntity.ok("Extraction lancée et base mise à jour avec succès.");
    }
}