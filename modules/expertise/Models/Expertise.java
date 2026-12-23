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
    
    private int id_expertise ;
    private String description;
    private String titre;
    private Date date; 
    
   



    public Expertise() { }

    public Expertise(int id_expertise, String description, String titre,Date date) {
        this.id_expertise = id_expertise;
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
    public int getId_expertise() {
        return id_expertise;
    }

    public void setId_expertise(int id_expertise) {
        this.id_expertise = id_expertise;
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
        return "Expertise{"+" description=" + description + ", titre=" + titre + ", date=" + date +'}';
    }

}
 

