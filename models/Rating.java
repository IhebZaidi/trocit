/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Models;

/**
 *
 * @author Iheb
 */
public class Rating {
    private int id;
    private String avis;
    private int rate;
    private int id_comm;
    private int id_utilisateur;

    public Rating() {
    }

    public Rating(int id, String avis, int rate, int id_comm, int id_utilisateur) {
        this.id = id;
        this.avis = avis;
        this.rate = rate;
        this.id_comm = id_comm;
        this.id_utilisateur = id_utilisateur;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAvis() {
        return avis;
    }

    public void setAvis(String avis) {
        this.avis = avis;
    }

    public int getRate() {
        return rate;
    }

    public void setRate(int rate) {
        this.rate = rate;
    }

    public int getId_comm() {
        return id_comm;
    }

    public void setId_comm(int id_comm) {
        this.id_comm = id_comm;
    }

    public int getId_utilisateur() {
        return id_utilisateur;
    }

    public void setId_utilisateur(int id_utilisateur) {
        this.id_utilisateur = id_utilisateur;
    }

    @Override
    public String toString() {
        return "Rating{" + "id=" + id + ", avis=" + avis + ", rate=" + rate + ", id_comm=" + id_comm + ", id_utilisateur=" + id_utilisateur + '}';
    }
    
  
    
    
    
}
