package com.mamzo.panierclient.Service;

import com.mamzo.panierclient.Model.LignePanier;
import com.mamzo.panierclient.Model.Produit;
import com.mamzo.panierclient.Repository.ILignePanier;
import com.mamzo.panierclient.Repository.IProduit;

public class LignePanierService {
    private final ILignePanier dao;

    public LignePanierService(ILignePanier dao) {
        this.dao = dao;
    }

    public void ajout(LignePanier lp){
        dao.save(lp);
    }

    public java.util.List<LignePanier> lister() {
        return dao.getAll();
    }

    public void supprimer(LignePanier lp){
        dao.delete(lp);
    }

    public void modifier(LignePanier lp){
        dao.update(lp);
    }
}
