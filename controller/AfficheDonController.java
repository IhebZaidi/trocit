/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import models.Don;
import services.Donservice;

/**
 * FXML Controller class
 *
 * @author barranihamza
 */
public class AfficheDonController implements Initializable {
    
         public static int s;

    @FXML
    private ListView<Don> listeview;
    public static int m;
    Donservice ds = new Donservice(); 
    List<Don> listDon;
    
    private final ObservableList<String> data = FXCollections.observableArrayList();
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        List<Don> listDon = ds.affichDon();
        listeview.getItems().clear();
        listeview.getItems().addAll(listDon);
    }    

    
        
        
    

    @FXML
    private void modif(MouseEvent event) {
        int selectedIndex = listeview.getSelectionModel().getSelectedIndex();
        
        if (selectedIndex >= 0) {
            Don r = listeview.getSelectionModel().getSelectedItem();
             m = r.getId_don();
             s = r.getId_association();
             System.out.println(r.getId_don());
             System.out.println(r.getId_association());
        try {
            Parent root = FXMLLoader.load(getClass().getResource("../gui/modifDon.fxml"));
            
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.initStyle(StageStyle.UTILITY);
            stage.show();
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }
    }

    @FXML
    private void supprime(MouseEvent event) {
        
        int selectedIndex = listeview.getSelectionModel().getSelectedIndex();
        
        if (selectedIndex >= 0) {
            Don r = listeview.getSelectionModel().getSelectedItem();
             m = r.getId_don();
             System.out.println(r.getId_don());
             Donservice dss = new Donservice();
        
      
        Don d = new Don();
    
         dss.supprimeDon(m);
        System.out.println("Done!");
    }
    }

    @FXML
    private void ajout(MouseEvent event) {
        
        try {
            Parent root = FXMLLoader.load(getClass().getResource("../gui/afficheDon.fxml"));
            
            Scene scene = new Scene(root);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.initStyle(StageStyle.UTILITY);
            stage.show();
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }

   
    
}

