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
public class cagnotte {
    private int somme;

    public cagnotte() {
    }

    public cagnotte(int somme) {
        this.somme = somme;
    }

    public int getSomme() {
        return somme;
    }

    public void setSomme(int somme) {
        this.somme = somme;
    }

    @Override
    public String toString() {
        return "cagnotte{" + "somme=" + somme + '}';
    }
    
}
