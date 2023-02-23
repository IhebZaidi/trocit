/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import models.User;
import models.Wallet;
import services.Userservices;
import services.Walletservices;

/**
 * FXML Controller class
 *
 * @author ncib
 */
public class AfficherController implements Initializable {
    
     @FXML
    private TableView<User> afficher;
   
     
     @FXML
    private TableColumn<User, String> nom;
    @FXML
    private TableColumn<User, String> prenom;
    @FXML
    private TableColumn<User, String> password;
    @FXML
    private TableColumn<User, String> role;
    @FXML
    private TableColumn<User, String> genre;
    @FXML
    private TableColumn<User, Integer> numero;
    @FXML
    private TableColumn<User, String> adresse;
    @FXML
    private TableColumn<User, String> email;
    
    @FXML
    private Button supprimer;
    @FXML
    private Button modifier;  
    
    @FXML
    private TextField nom1;
    @FXML
    private TextField prenom1;
    @FXML
     private TextField numero1;
    @FXML
    private TextField email1;
    @FXML
    private TextField adresse1;
    @FXML
     private TextField password1;
    @FXML
    private TextField genre1;
    @FXML
    private TextField role1;
    @FXML
    private TableColumn<User, Integer> id;
    @FXML
    private TextField id1;
    @FXML
    private ListView<User> Listview;
     
    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        
        // TODO
        
        afficher.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
    if (newSelection != null) {
        // Récupérer l'objet user sélectionné
        User user = afficher.getSelectionModel().getSelectedItem();
        // Mettre à jour les champs de texte avec les valeurs user
        id1.setText(String.valueOf(user.getId()));
        nom1.setText(user.getNom());
        prenom1.setText(user.getPrenom());
        numero1.setText(String.valueOf(user.getNumero()));
        email1.setText(user.getEmail());
        password1.setText(user.getPassword());
        adresse1.setText(user.getAdresse());
        genre1.setText(user.getGenre());
        role1.setText(user.getRole());
    }
});
        
        
        show();
        
        
        
        
    }  

    
    @FXML
    private void modifier(ActionEvent event) {
        
        int x =Integer.valueOf(id1.getText());
        String resProd1 = nom1.getText();
        String resProd2 = prenom1.getText();
        int resNom1 = Integer.valueOf(numero1.getText());
        String resNom2 = email1.getText();
        String resNum1 = adresse1.getText();
        String resNum2= password1.getText();
        String resAdress1 = genre1.getText();
        String resAdress2 = role1.getText();
        

        
        Userservices pcd = new Userservices();
        Walletservices  ws = new Walletservices ();
        Wallet w5 = new Wallet(2,100,1,"20/01/2023");
        User t = new User(resProd1,resProd2,resNom1,resNom2,resNum1,resNum2,resAdress1,resAdress2,w5);
              
        
        
        pcd.modifieruser(t,x);
        System.out.println("Done!");
        show();
        
        
        
        
    }   
    @FXML
    private void supprimer(ActionEvent event) {
        
        
         int x =Integer.valueOf(id1.getText());
         Userservices pcd = new Userservices();
         pcd.supprimeruser(x);
         show();
        
    }   
        public void show(){
        
        Userservices os = new Userservices(); 
        List<User> listuser;
        listuser = os.afficheruser();
        ObservableList<User> liste = FXCollections.observableList(listuser);
      
        nom.setCellValueFactory(new PropertyValueFactory<User,String>("Nom"));
        prenom.setCellValueFactory(new PropertyValueFactory<User,String>("Prenom"));
        numero.setCellValueFactory(new PropertyValueFactory<User,Integer>("Numero"));
        email.setCellValueFactory(new PropertyValueFactory<User,String>("Email"));
        adresse.setCellValueFactory(new PropertyValueFactory<User,String>("Adresse"));
        password.setCellValueFactory(new PropertyValueFactory<User,String>("Password"));
        genre.setCellValueFactory(new PropertyValueFactory<User,String>("Genre"));
        role.setCellValueFactory(new PropertyValueFactory<User,String>("Role"));
       
       
        afficher.setItems(liste);
        
        
        }
        
   

   

    
}
