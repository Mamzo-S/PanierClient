package com.mamzo.panierclient;

import com.mamzo.panierclient.Utilitaire.Navigation;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    private StackPane stackPane;
    @FXML
    protected void onHelloButtonClick() {

        welcomeText.setText("Welcome to JavaFX Application!");

    }

    @FXML
    protected void afficheAjoutPanier(){
        Navigation.loadView("ajoutPanier.fxml",stackPane);
    }
    @FXML
    protected void afficheListePanier(){
        Navigation.loadView("listPanier.fxml",stackPane);
    }

    @FXML
    protected void afficheAjoutProd(){
        Navigation.loadView("ajoutProd.fxml",stackPane);
    }
    @FXML
    protected void afficheListeProd(){
        Navigation.loadView("listProd.fxml",stackPane);
    }

    @FXML
    protected void afficheAjoutLignePanier(){
        Navigation.loadView("ajoutLignePanier.fxml",stackPane);
    }
    @FXML
    protected void afficheListeLignePanier(){
        Navigation.loadView("listLignePanier.fxml",stackPane);
    }

}
