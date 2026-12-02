package com.dsi.consommi_tn.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "produits")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String codeBarre;
    private String statutBoycotte; // Ex: "BOYCOTTE", "NON_BOYCOTTE"

    @ManyToOne
    @JoinColumn(name = "marque_id")
    private Marque marque;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "produit_id")
    private List<MagasinDispo> magasinsDispo;

    // Relation réflexive pour les alternatives (proposer des alternatives)
    @ManyToMany
    @JoinTable(
            name = "produit_alternatives",
            joinColumns = @JoinColumn(name = "produit_id"),
            inverseJoinColumns = @JoinColumn(name = "alternative_id")
    )
    private Set<Produit> alternatives;
}
