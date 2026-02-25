package com.mamzo.panierclient.Repository.Implementation;

import com.mamzo.panierclient.Model.LignePanier;
import com.mamzo.panierclient.Repository.GenericDAO;
import com.mamzo.panierclient.Repository.ILignePanier;

public class LignePanierDAOImplement extends GenericDAOImplement<LignePanier> implements ILignePanier {

    public LignePanierDAOImplement() {
        super(LignePanier.class);
    }
}
