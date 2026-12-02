package com.dsi.consommi_tn.entities;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "magasins_dispo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MagasinDispo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private float prix;
    private String qualite;
    private String local; // Correspond au champ 'local' du diagramme (localisation)
}
