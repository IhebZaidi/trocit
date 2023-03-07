/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

/**
 *
 * @author barranihamza
 */
public class famille {

    public famille(int nbr_pers, int nbr_trv) {
        this.nbr_pers = nbr_pers;
        this.nbr_trv = nbr_trv;
    }
    
    private int id;
    private int nbr_pers;
    private int nbr_trv;
    private String addresse;
    private int montant;

    public famille() {
    }
    

   
    
    

    public famille(int id, int nbr_pers, int nbr_trv, String addresse, int montant) {
        this.id = id;
        this.nbr_pers = nbr_pers;
        this.nbr_trv = nbr_trv;
        this.addresse = addresse;
        this.montant = montant;
    }

    

    
    public famille(int nbr_pers, int nbr_trv, String addresse, int montant) {
        this.nbr_pers = nbr_pers;
        this.nbr_trv = nbr_trv;
        this.addresse = addresse;
        this.montant = montant;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getNbr_pers() {
        return nbr_pers;
    }

    public void setNbr_pers(int nbr_pers) {
        this.nbr_pers = nbr_pers;
    }

    public int getNbr_trv() {
        return nbr_trv;
    }

    public void setNbr_trv(int nbr_trv) {
        this.nbr_trv = nbr_trv;
    }

    public String getAddresse() {
        return addresse;
    }

    public void setAddresse(String addresse) {
        this.addresse = addresse;
    }

    public int getMontant() {
        return montant;
    }

    public void setMontant(int montant) {
        this.montant = montant;
    }

    
    @Override
    public String toString() {
        return "famille{" + "id=" + id + ", nbr_pers=" + nbr_pers + ", nbr_trv=" + nbr_trv + ", addresse=" + addresse + ", montant=" + montant + '}';
    }
    
}
