package com.centre.logement.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;
@Entity
@Table(name = "TypeLogement")
@Getter
@Setter
public class TypeLogementTabe {

    @Id
    private UUID id;
    @Column(name = "libelle")
    private String libelle;
    @Column(name = "typeId")
    private UUID  typeId;



}
