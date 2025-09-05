package com.centre.logement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;
@Entity
@Table(name = "reservation")
@Getter
@Setter
public class ReservationsTable {

    @Id
    private UUID id;
    @Column(name = "logementId")
    private UUID logementId;
    @Enumerated(EnumType.STRING)
    @Column(name = "statut")
    private Enum statut;
    @Column(name = "email")
    private String email;
    @Column(name = "civilite")
    private String civilite;
}
