package com.mamzo.panierclient.Controller;
import com.mamzo.panierclient.Model.Panier;
import com.mamzo.panierclient.Repository.Implementation.PanierDAOImplement;
import com.mamzo.panierclient.Service.PanierService;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.LocalDate;

public class PanierController {
    @FXML
    private TextField nomComplet;

    @FXML
    private TableView<Panier> tablePanier;
    @FXML
    private TableColumn<Panier, Integer> colId;
    @FXML
    private TableColumn<Panier, String> colNomComplet;
    @FXML
    private TableColumn<Panier, LocalDate> colDate;

    private PanierDAOImplement ipan = new PanierDAOImplement();

    private final ObservableList<Panier> paniers = FXCollections.observableArrayList();

    private final PanierService panierService = new PanierService(ipan);

    public void initialize() {
        if (colId != null) {
            colId.setCellValueFactory(cellData ->
                    new SimpleIntegerProperty(cellData.getValue().getId()).asObject());
            colNomComplet.setCellValueFactory(cellData ->
                    new SimpleStringProperty(cellData.getValue().getNomComplet()));
            colDate.setCellValueFactory(cellData ->
                    new SimpleObjectProperty<>(cellData.getValue().getDateCrea()));
            listPanier();
        }
    }

    @FXML
    protected void addPanier(){
        Panier p = new Panier();
        p.setNomComplet(nomComplet.getText());
        p.setDateCrea(LocalDate.now());
        panierService.ajout(p);
        listPanier();
        nomComplet.clear();
    }

    protected void listPanier(){
        if (tablePanier == null) {
            return;
        }
        paniers.setAll(panierService.lister());
        tablePanier.setItems(paniers);
    }
}
