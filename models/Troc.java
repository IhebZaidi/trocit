/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Models;

/**
 *
 * @author Youssef
 */
public class Troc {
    
    private int id_troc,produit1ref,produit2ref,numtel1,numtel2;
    private String nom1,nom2,shipping_adress1,shipping_adress2,description;

    public Troc() {
    }

    public Troc(int id_troc, int produit1ref, int produit2ref, int numtel1, int numtel2, String nom1, String nom2, String shipping_adress1, String shipping_adress2, String description) {
        this.id_troc = id_troc;
        this.produit1ref = produit1ref;
        this.produit2ref = produit2ref;
        this.numtel1 = numtel1;
        this.numtel2 = numtel2;
        this.nom1 = nom1;
        this.nom2 = nom2;
        this.shipping_adress1 = shipping_adress1;
        this.shipping_adress2 = shipping_adress2;
        this.description = description;
    }

    public Troc(int produit1ref, int produit2ref, int numtel1, int numtel2, String nom1, String nom2, String shipping_adress1, String shipping_adress2, String description) {
        this.produit1ref = produit1ref;
        this.produit2ref = produit2ref;
        this.numtel1 = numtel1;
        this.numtel2 = numtel2;
        this.nom1 = nom1;
        this.nom2 = nom2;
        this.shipping_adress1 = shipping_adress1;
        this.shipping_adress2 = shipping_adress2;
        this.description = description;
    }

    public int getId_troc() {
        return id_troc;
    }

    public void setId_troc(int id_troc) {
        this.id_troc = id_troc;
    }

    public int getProduit1ref() {
        return produit1ref;
    }

    public void setProduit1ref(int produit1ref) {
        this.produit1ref = produit1ref;
    }

    public int getProduit2ref() {
        return produit2ref;
    }

    public void setProduit2ref(int produit2ref) {
        this.produit2ref = produit2ref;
    }

    public int getNumtel1() {
        return numtel1;
    }

    public void setNumtel1(int numtel1) {
        this.numtel1 = numtel1;
    }

    public int getNumtel2() {
        return numtel2;
    }

    public void setNumtel2(int numtel2) {
        this.numtel2 = numtel2;
    }

    public String getNom1() {
        return nom1;
    }

    public void setNom1(String nom1) {
        this.nom1 = nom1;
    }

    public String getNom2() {
        return nom2;
    }

    public void setNom2(String nom2) {
        this.nom2 = nom2;
    }

    public String getShipping_adress1() {
        return shipping_adress1;
    }

    public void setShipping_adress1(String shipping_adress1) {
        this.shipping_adress1 = shipping_adress1;
    }

    public String getShipping_adress2() {
        return shipping_adress2;
    }

    public void setShipping_adress2(String shipping_adress2) {
        this.shipping_adress2 = shipping_adress2;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Troc{" + "id_troc=" + id_troc + ", produit1ref=" + produit1ref + ", produit2ref=" + produit2ref + ", numtel1=" + numtel1 + ", numtel2=" + numtel2 + ", nom1=" + nom1 + ", nom2=" + nom2 + ", shipping_adress1=" + shipping_adress1 + ", shipping_adress2=" + shipping_adress2 + ", description=" + description + '}';
    }
    
    
}
