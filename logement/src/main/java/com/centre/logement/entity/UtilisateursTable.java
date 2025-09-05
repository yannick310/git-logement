package com.centre.logement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "utilisateurs")
@Getter
@Setter
public class UtilisateursTable {

    @Id
    private UUID id;
    @Column(name = "nom")
    private String nom;
    @Column(name = "prenom")
    private String prenom;
    @Column(name = "contact")
    private String contact;
    @Column(name = "nationalite")
    private String nationalite;


}
