/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Models;

import java.sql.Date;

/**
 *
 * @author Youssef
 */
public class Livraison {
    private int id_livraison,id_livreur;
    public Date date_demande;
    private Date date_livraison;
    private String etat;
    private Troc troc;
    private int id_troc;

    public Livraison() {
    }

    public Livraison(int id_livraison, int id_troc , int id_livreur, Date date_demande, Date date_livraison, String etat) {
        this.id_livraison = id_livraison;
        this.id_livreur = id_livreur;
        this.date_demande = date_demande;
        this.date_livraison = date_livraison;
        this.etat = etat;
        this.id_troc = id_troc;
    }

    public Livraison( int id_troc,int id_livreur, Date date_demande, Date date_livraison, String etat) {
        this.id_livreur = id_livreur;
        this.date_demande = date_demande;
        this.date_livraison = date_livraison;
        this.etat = etat;
        this.id_troc=id_troc;
    }

    public int getId_livraison() {
        return id_livraison;
    }

    public void setId_livraison(int id_livraison) {
        this.id_livraison = id_livraison;
    }

    public int getId_livreur() {
        return id_livreur;
    }

    public void setId_livreur(int id_livreur) {
        this.id_livreur = id_livreur;
    }

    public Date getDate_demande() {
        return date_demande;
    }

    public void setDate_demande(Date date_demande) {
        this.date_demande = date_demande;
    }

    public Date getDate_livraison() {
        return date_livraison;
    }

    public void setDate_livraison(Date date_livraison) {
        this.date_livraison = date_livraison;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public Troc getTroc() {
        return troc;
    }

    public void setTroc(Troc troc) {
        this.troc = troc;
    }

    public int getId_troc() {
        return id_troc;
    }

    public void setId_troc(int id_troc) {
        this.id_troc = id_troc;
    }

    @Override
    public String toString() {
        return "Livraison{" + "id_livraison=" + id_livraison + ", id_troc=" + id_troc +", id_livreur=" + id_livreur + ", date_demande=" + date_demande + ", date_livraison=" + date_livraison + ", etat=" + etat + ", troc=" + troc + '}';
    }
    
    

 
     
    
    
    
    
    
}
