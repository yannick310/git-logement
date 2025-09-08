package com.centre.logement.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;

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

    @Enumerated(EnumType.STRING) // ou EnumType.ORDINAL
    @NotNull
    @Column(name = "statut")
    private StatutReservation  statut;
    @Column(name = "email")
    private String email;
    @Column(name = "civilite")
    private String civilite;

    public StatutReservation getStatut() {
        return statut;
    }

    public void setStatut(StatutReservation statut) {
        this.statut = statut;
    }
}
