package com.centre.logement.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

/**
 * @author daniel.kouame 2025-09-04
 */
@Entity
@Table(name = "adresse")
@Setter
@Getter
public class AdresseTable {

  @Id
  private UUID id;
  @Column(name = "ville")
  private String ville;
  @Column(name = "communes")
  private List<String> communes = new ArrayList<>();
}
