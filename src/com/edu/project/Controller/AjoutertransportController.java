/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.edu.project.Controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

/**
 * FXML Controller class
 *
 * @author Iheb
 */
public class AjoutertransportController implements Initializable {

    @FXML
    private AnchorPane anchorme;
    @FXML
    private TextField nameclub;
    @FXML
    private TextField Managerclub;
    @FXML
    private TextField capaiteclub;
    @FXML
    private TextField locationclub;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    

    @FXML
    private void annulerclub(ActionEvent event) {
    }

    @FXML
    private void ajouterclub(ActionEvent event) {
    }
    
}
