/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;

import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.stage.Stage;
import models.User;
import models.Wallet;
import services.Userservices;
import services.Walletservices;





/**
 * FXML Controller class
 *
 * @author ncib
 */
public class InscrirController implements Initializable {
    
    
    @FXML
    private TextField nom;
    @FXML
    private TextField prenom;
    @FXML
     private TextField numero;
    @FXML
    private TextField email;
    @FXML
    private TextField adresse;
    @FXML
     private TextField password;
    @FXML
    private TextField genre;
    @FXML
    private TextField role;
    @FXML
    private Button ajouter;
    @FXML
    private TextField ConfirmPassword;
  
    int i=1;
    
    User t =new User();
    @FXML
    private RadioButton homme;
    @FXML
    private ToggleGroup sexe;
    @FXML
    private RadioButton femme;
    @FXML
    private ComboBox<String> comb;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
        
        ObservableList<String> list = FXCollections.observableArrayList("troqeur","livreur","admin");
        comb.setItems(list);
        
    }    
        @FXML
    private void Select(ActionEvent event) {
        String s = comb.getSelectionModel().getSelectedItem().toString();
       // label.setText(s);
    }

  public  String genree;

    @FXML
    private void getsexe(ActionEvent event) {
           if(homme.isSelected()){
       genree="homme";
   }
   else if(femme.isSelected()){
      genree="femme";
   }
    }
     
  
    
    @FXML
    private void ajouter(ActionEvent event) throws IOException {
        if (nom.getText().isEmpty() || prenom.getText().isEmpty() || 
            comb.getValue() == null || email.getText().isEmpty()||
            password.getText().isEmpty() || ConfirmPassword.getText().isEmpty() || numero.getText().isEmpty()  || adresse.getText().isEmpty()  ) {
        // Alert user to fill in all fields
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText("Veuillez remplir tous les champs!");
        alert.showAndWait();
        return;
    }
        String s="";
        s=(String) comb.getValue();
        String resProd1 = nom.getText();
        String resProd2 = prenom.getText();
        int resNom1 = Integer.valueOf(numero.getText());
        String resNom2 = email.getText();
        String resNum1 = adresse.getText();
        String resNum2= password.getText();
        String resNum4= ConfirmPassword.getText();
        String resAdress1 = genree;
        String resAdress2 = s;
        
        
        Pattern pattern = Pattern.compile("\\b[\\w.%-]+@gmail\\.com\\b");
email.textProperty().addListener((observable, oldValue, newValue) -> {
    if (!pattern.matcher(newValue).matches()) {
        email.setStyle("-fx-border-color: red ; -fx-border-width: 2px ;");
    } else {
        email.setStyle("");
    }
});

 String email1 = email.getText();
    if (pattern.matcher(email1).matches()) {
       i=0;
    } else {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText("Adresse e-mail invalide");
        alert.setContentText("L'adresse e-mail doit être une adresse Gmail.");
        alert.showAndWait();
    }

    
    
    Pattern pattern1 = Pattern.compile("\\d{8}");
numero.textProperty().addListener((observable, oldValue, newValue) -> {
    if (!pattern.matcher(newValue).matches()) {
        numero.setStyle("-fx-border-color: red ; -fx-border-width: 2px ;");
    } else {
        numero.setStyle("");
    }
});
         String number = numero.getText();
    if (number.length() != 8 || !pattern.matcher(number).matches()) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText("Numéro invalide");
        alert.setContentText("Le numéro doit être composé exactement de 8 chiffres.");
        alert.showAndWait();
        
    }
    else{i=0;}
        
        if(i==0){
        if(password.getText().toString().equals(ConfirmPassword.getText().toString())){
        
        Userservices pcd = new Userservices();
        Walletservices  ws = new Walletservices ();
        Wallet w5 = new Wallet(7,100,1,"20/01/2023");
        
        
        User t = new User(resProd1,resProd2,resNom1,resNom2,resNum1,resNum2,resAdress1,resAdress2,w5);
                 if (pcd.test_used_email(t)) {  pcd.ajouteruser(t);}
                 else {
                 Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("erreur !");
                alert.setHeaderText(null);
                alert.setContentText("used email!");
                alert.showAndWait();
                 }
      
        System.out.println("Done!");
        Parent root2 = FXMLLoader.load(getClass().getResource("../gui/welcome.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
        }
        else {
        
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("erreur !");
                alert.setHeaderText(null);
                alert.setContentText("Password incorrect!");
                alert.showAndWait();
        
        
        }
        
        }
        
        
        
        
    }


    
    
    
    
    
}
