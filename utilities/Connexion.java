/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utilities;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author barranihamza
 */
public class Connexion {
    
    //DB Credentials
    final String USERNAME = "root";
    final String PASSWORD = "";
    final String URL = "jdbc:mysql://127.0.0.1:3306/trocit";
//var
    Connection cnx;
    //1 privatisation du constructeur
    //2 créer une instance static de MaConnection
    static Connexion instance;
    
    
    //constructeur
    private Connexion() {
        try {
            cnx = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Connection etablie avec succes !!!");
        } catch (SQLException e) {
        }

    }
    
    //3 getter static
    public static Connexion getInstance() {
        if(instance == null){
            instance = new Connexion();
        }
        return instance;
    }

    public static void setInstance(Connexion instance) {
        Connexion.instance = instance;
    }

    public Connection getCnx() {
        return cnx;
    }

    public void setCnx(Connection cnx) {
        this.cnx = cnx;
    }
}
