/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

import java.sql.Date;

/**
 *
 * @author MSI
 */
public class Expertise {
    
    private int id ;
    private String description;
    private String titre;
    private Date date; 
   



    public Expertise() { }

    public Expertise(int id, String description, String titre,Date date) {
        this.id = id;
        this.description = description;
        this.titre = titre;
        this.date = date;
        

    }
      public Expertise(String description, String titre,Date date) {
        
        this.description = description;
        this.titre = titre;
        this.date = date;
        

    }

 
    //getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

   public String getdescription() {
        return description;
    }

    public void setdescription(String description) {
        this.description = description;
    }

    public String gettitre() {
        return titre;
    }

    public void settitre(String titre) {
        this.titre = titre;
    }

 

    public Date getdate() {
        return date;
    }

    public void setdate(Date date) 
{
        this.date = date;
                   }

    //display

    @Override
    public String toString() {
        return "Expertise{" + "id=" + id + ", description=" + description + ", titre=" + titre + ", date=" + date +'}';
    }

}
 

