package com.mamzo.panierclient.Repository.Implementation;

import com.mamzo.panierclient.Model.Produit;
import com.mamzo.panierclient.Repository.IProduit;
import com.mamzo.panierclient.config.FactoryJPA;

import javax.persistence.EntityManager;
import java.util.List;

public class ProduitDAOImplement extends GenericDAOImplement<Produit> implements IProduit {

    public ProduitDAOImplement(){
        super(Produit.class);
    }

}
