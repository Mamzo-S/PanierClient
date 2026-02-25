package com.mamzo.panierclient.Controller;

import com.mamzo.panierclient.Model.LignePanier;
import com.mamzo.panierclient.Model.Panier;
import com.mamzo.panierclient.Model.Produit;
import com.mamzo.panierclient.Repository.Implementation.LignePanierDAOImplement;
import com.mamzo.panierclient.Repository.Implementation.ProduitDAOImplement;
import com.mamzo.panierclient.Service.LignePanierService;
import com.mamzo.panierclient.Service.ProduitService;
import javafx.beans.property.SimpleFloatProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.List;

public class LignePanierController {

    @FXML
    private ComboBox<Panier> cmbPanier;
    @FXML
    private ComboBox<Produit> cmbProd;
    @FXML
    private TextField qte;

    @FXML
    private TableView<LignePanier> tableLP;
//    @FXML
//    private TableColumn<Produit, Integer> colId;
//    @FXML
//    private TableColumn<Produit, String> colLibelle;
//    @FXML
//    private TableColumn<Produit, Integer> colQuantite;
//    @FXML
//    private TableColumn<Produit, Float> colPrix;
//    @FXML
//    private TableColumn<Produit, LocalDate> colDatePrev;

    private final LignePanierDAOImplement ilp = new LignePanierDAOImplement();
    private final ObservableList<LignePanier> ligneP = FXCollections.observableArrayList();
    private final LignePanierService lpService = new LignePanierService(ilp);

    public void initialize() {
//        List<Panier> = FXCollections.observableArrayList()
    }

    @FXML
    protected void addLP() {
        LignePanier lp = new LignePanier();
        lp.setPanier(cmbPanier.getValue());
        lp.setProduit(cmbProd.getValue());
        lp.setQuantite(Integer.parseInt(qte.getText()));
        lpService.ajout(lp);
        listLP();
    }

    private void listLP() {
        if (tableLP == null) return;

        ligneP.setAll(lpService.lister());
        tableLP.setItems(ligneP);
    }

    @FXML
    protected void deleteProduit() {
        LignePanier lp = tableLP.getSelectionModel().getSelectedItem();
        lpService.supprimer(lp);
        listLP();
    }
}
