package com.centre.logement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;
@Entity
@Table(name = "echanges")
@Getter
@Setter
public class EchangesTable {

    @Id
    private UUID id;
    @Column(name = "userId")
    private UUID userId;
    @Column(name = "logementId")
    private UUID logementId;
    @Column(name = "objet")
    private String Objet;
    @Column(name = "message")
    private String message;

}
