package com.mamzo.panierclient.Controller;

import com.mamzo.panierclient.Model.Produit;
import com.mamzo.panierclient.Repository.Implementation.ProduitDAOImplement;
import com.mamzo.panierclient.Service.ProduitService;
import javafx.beans.property.SimpleFloatProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.time.LocalDate;

public class ProduitController {

    @FXML
    private TextField libelle;
    @FXML
    private TextField qte;
    @FXML
    private TextField prix;
    @FXML
    private DatePicker datePrev;

    @FXML
    private TableView<Produit> tableProduit;
    @FXML
    private TableColumn<Produit, Integer> colId;
    @FXML
    private TableColumn<Produit, String> colLibelle;
    @FXML
    private TableColumn<Produit, Integer> colQuantite;
    @FXML
    private TableColumn<Produit, Float> colPrix;
    @FXML
    private TableColumn<Produit, LocalDate> colDatePrev;

    private final ProduitDAOImplement iprod = new ProduitDAOImplement();
    private final ObservableList<Produit> produits = FXCollections.observableArrayList();
    private final ProduitService produitService = new ProduitService(iprod);

    public void initialize() {
        if (colId != null) {
            colId.setCellValueFactory(cellData ->
                    new SimpleIntegerProperty(cellData.getValue().getIdPro()).asObject());
            colLibelle.setCellValueFactory(cellData ->
                    new SimpleStringProperty(cellData.getValue().getLibelle()));
            colQuantite.setCellValueFactory(cellData ->
                    new SimpleIntegerProperty(cellData.getValue().getQuantite()).asObject());
            colPrix.setCellValueFactory(cellData ->
                    new SimpleFloatProperty(cellData.getValue().getPrix()).asObject());
            colDatePrev.setCellValueFactory(cellData ->
                    new SimpleObjectProperty<>(cellData.getValue().getDatePrev()));
            listProduit();
        }
    }

    @FXML
    protected void addProduit() {
        Produit p = new Produit();
        p.setLibelle(libelle.getText());
        p.setPrix(Float.parseFloat(prix.getText()));
        p.setDatePrev(datePrev.getValue());
        p.setQuantite(Integer.parseInt(qte.getText()));
        produitService.ajout(p);
        listProduit();
    }

    private void listProduit() {
        if (tableProduit == null) {
            return;
        }
        produits.setAll(produitService.lister());
        tableProduit.setItems(produits);
    }

    @FXML
    protected void deleteProduit() {
        Produit p = tableProduit.getSelectionModel().getSelectedItem();
        produitService.supprimer(p);
        listProduit();
    }
}
