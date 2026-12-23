/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import models.cagnotte;
import models.famille;
import services.cagnotteservice;
import services.familleservice;

/**
 * FXML Controller class
 *
 * @author barranihamza
 */
public class AdmincagnotteController implements Initializable {
    
    
    @FXML
    private ListView<famille> listeview;
    @FXML
    private ListView<cagnotte> listeview1;
    
    cagnotteservice cs = new cagnotteservice();
    List<cagnotte> listcag;
    
    familleservice as = new familleservice(); 
    List<famille> listassociation;
    
    private final ObservableList<String> data = FXCollections.observableArrayList();
    @FXML
    private TextField id_famille;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        List<cagnotte> listcon = cs.affichDon();
        listeview1.getItems().clear();
        listeview1.getItems().addAll(listcon);
        
        List<famille> listDon = as.affichDon();
        listeview.getItems().clear();
        listeview.getItems().addAll(listDon);
    }    

    @FXML
    private void gerer(ActionEvent event) throws SQLException {
        
        cagnotteservice ds = new cagnotteservice();
        familleservice fs = new familleservice();
        System.out.print(fs.calculerPriorite(Integer.valueOf(id_famille.getText()))*(cs.calculateSum()/(fs.getTotalID()*3)));
        String resultat = Integer.toString(fs.calculerPriorite(Integer.valueOf(id_famille.getText()))*(cs.calculateSum()/(fs.getTotalID()*3)));
        Alert a = new Alert(Alert.AlertType.INFORMATION, resultat);
        a.show();
    }

    
    /**
     * Initializes the controller class.
     */
      
    
}
