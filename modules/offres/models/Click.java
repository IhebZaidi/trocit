/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

/**
 *
 * @author Root
 */
public class Click {
    private int id ; 
    private int id_offre; 
    private int id_user; 
    public boolean click ; 

    public Click(int id, int id_offre, int id_user, boolean click) {
        this.id = id;
        this.id_offre = id_offre;
        this.id_user = id_user;
        this.click = click;
    }

    public Click(int id_offre, int id_user, boolean click) {
        this.id_offre = id_offre;
        this.id_user = id_user;
        this.click = click;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_offre() {
        return id_offre;
    }

    public void setId_offre(int id_offre) {
        this.id_offre = id_offre;
    }

    public int getId_user() {
        return id_user;
    }

    public void setId_user(int id_user) {
        this.id_user = id_user;
    }

    public boolean isClick() {
        return click;
    }

    public void setClick(boolean click) {
        this.click = click;
    }

    @Override
    public String toString() {
        return "Click{" + "id_offre=" + id_offre + ", id_user=" + id_user + ", click=" + click + '}';
    }
    
    
}
