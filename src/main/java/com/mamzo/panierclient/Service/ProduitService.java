package com.mamzo.panierclient.Service;

import com.mamzo.panierclient.Model.Produit;
import com.mamzo.panierclient.Repository.IProduit;

public class ProduitService {

    private final IProduit dao;

    public ProduitService(IProduit dao) {
        this.dao = dao;
    }

    public void ajout(Produit prod){
        dao.save(prod);
    }

    public java.util.List<Produit> lister() {
        return dao.getAll();
    }

    public void supprimer(Produit p){
        dao.delete(p);
    }

    public void modifier(Produit p){
        dao.update(p);
    }
}
