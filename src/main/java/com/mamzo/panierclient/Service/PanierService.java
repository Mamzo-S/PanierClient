package com.mamzo.panierclient.Service;

import com.mamzo.panierclient.Model.Panier;
import com.mamzo.panierclient.Repository.IPanierDAO;

import java.util.List;

public class PanierService {

    private  final IPanierDAO dao;

    public PanierService(IPanierDAO dao) {
        this.dao = dao;
    }

    public void ajout(Panier panier){
        dao.save(panier);
    }

    public List<Panier> lister() {
        return dao.getAll();
    }

//    public void supprimer(Panier p){
//        dao.delete(p);
//    }
//
//    public void modifier(Panier p){
//        dao.update(p);
//    }
}
