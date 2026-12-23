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
    private int Id_communaute;
    private Communaute communaute;

    public Club() {
    }

    public Club(String Club_name, String Manager_name, int Capacity, String Location) {
        this.Club_name = Club_name;
        this.Manager_name = Manager_name;
        this.Capacity = Capacity;
        this.Location = Location;
    }


    public Club(String Club_name, String Manager_name, int Capacity, String Location, int Id_communaute) {
        this.Club_name = Club_name;
        this.Manager_name = Manager_name;
        this.Capacity = Capacity;
        this.Location = Location;
        this.Id_communaute = Id_communaute;
    }

    public Club(String Club_name, String Manager_name, int Capacity, String Location, int Id_communaute, Communaute communaute) {
        this.Club_name = Club_name;
        this.Manager_name = Manager_name;
        this.Capacity = Capacity;
        this.Location = Location;
        this.Id_communaute = Id_communaute;
        this.communaute = communaute;
    }

    public Club(int Id, String Club_name, String Manager_name, int Capacity, String Location, int Id_communaute, Communaute communaute) {
        this.Id = Id;
        this.Club_name = Club_name;
        this.Manager_name = Manager_name;
        this.Capacity = Capacity;
        this.Location = Location;
        this.Id_communaute = Id_communaute;
        this.communaute = communaute;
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

    public int getId_communaute() {
        return Id_communaute;
    }

    public void setId_communaute(int Id_communaute) {
        this.Id_communaute = Id_communaute;
    }

    public Communaute getCommunaute() {
        return communaute;
    }

    public void setCommunaute(Communaute communaute) {
        this.communaute = communaute;
    }
    @Override
    public String toString() {
        return "Club{" + "Id=" + Id + ", Club_name=" + Club_name + ", Manager_name=" + Manager_name + ", Capacity=" + Capacity + ", Location=" + Location + ", Id_communaute=" + Id_communaute +'}';
    }





}
