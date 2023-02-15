/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

/**
 *
 * @author Iheb
 */
public class Club {
    private int Id;
    private String Club_name;
    private String Manager_name;
    private int Capacity;
    private String Location;

    public Club() {
    }

    public Club(int Id, String Club_name, String Manager_name, int Capacity, String Location) {
        this.Id = Id;
        this.Club_name = Club_name;
        this.Manager_name = Manager_name;
        this.Capacity = Capacity;
        this.Location = Location;
    }

    public Club(String Club_name, String Manager_name, int Capacity, String Location) {
        this.Club_name = Club_name;
        this.Manager_name = Manager_name;
        this.Capacity = Capacity;
        this.Location = Location;
    }

    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public String getClub_name() {
        return Club_name;
    }

    public void setClub_name(String Club_name) {
        this.Club_name = Club_name;
    }

    public String getManager_name() {
        return Manager_name;
    }

    public void setManager_name(String Manager_name) {
        this.Manager_name = Manager_name;
    }

    public int getCapacity() {
        return Capacity;
    }

    public void setCapacity(int Capacity) {
        this.Capacity = Capacity;
    }

    public String getLocation() {
        return Location;
    }

    public void setLocation(String Location) {
        this.Location = Location;
    }

    @Override
    public String toString() {
        return "Club{" + "Id=" + Id + ", Club_name=" + Club_name + ", Manager_name=" + Manager_name + ", Capacity=" + Capacity + ", Location=" + Location + '}';
    }
    
    
}
