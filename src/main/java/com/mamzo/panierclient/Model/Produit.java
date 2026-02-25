package com.mamzo.panierclient.Model;

import lombok.*;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Data
@Entity
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPro;
    private String libelle;
    private int quantite;
    private float prix;
    private LocalDate datePrev;

    @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<LignePanier> lignePaniers;
}
