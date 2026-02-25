package com.mamzo.panierclient.Repository.Implementation;

import com.mamzo.panierclient.Model.Panier;
import com.mamzo.panierclient.Repository.IPanierDAO;

public class PanierDAOImplement extends GenericDAOImplement<Panier> implements IPanierDAO {

    public PanierDAOImplement(){
        super(Panier.class);
    }
}
