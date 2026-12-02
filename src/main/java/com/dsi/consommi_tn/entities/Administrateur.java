package com.dsi.consommi_tn.entities;


import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ADMIN")
public class Administrateur extends User {
    // Hérite de id, nom, email, password et possède les droits de gestion
}