package com.dsi.consommi_tn.entities;



import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "marques")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Marque {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private boolean collaborateurIsrael;
}
