/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import Services.LivraisonService;
import controller.WelcomeController;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import models.Wallet;
import services.Userservices;
import services.Walletservices;

/**
 * FXML Controller class
 *
 * @author Youssef
 */
public class LivreurRecController implements Initializable {

    @FXML
    private Label livreur_prenom;
    @FXML
    private Label livreur_nom1;
    @FXML
    private Label livreur_numero;
    @FXML
    private Label nbr_commandes;
    @FXML
    private Button recompense;
    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
            LivraisonService ps = new LivraisonService();
            Userservices us= new Userservices();
          
            livreur_nom1.setText(  us.getbyid_user(Integer.valueOf(ps.Calcul_Livreur())).getNom());
            livreur_prenom.setText(  us.getbyid_user(Integer.valueOf(ps.Calcul_Livreur())).getPrenom());
            livreur_numero.setText(  String.valueOf(us.getbyid_user(Integer.valueOf(ps.Calcul_Livreur())).getNumero()));
            
            nbr_commandes.setText(String.valueOf(ps.Calcul_Livreur2()));

            
            
            
            
               
        
        // TODO
    }    

    @FXML
    private void recompense(ActionEvent event) {
         LivraisonService ps = new LivraisonService();
            Userservices us= new Userservices();
        Walletservices wsd ;
        wsd = new Walletservices();
        int bb=us.getbyid_user(Integer.valueOf(ps.Calcul_Livreur())).getWallet().getNb_transaction();

       
        int aa=Integer.valueOf( 20 + us.getbyid_user(Integer.valueOf(ps.Calcul_Livreur())).getWallet().getNb_jeton());
        System.out.println(bb);
        bb++;
         System.out.println(bb);
       Wallet t = new Wallet(aa,bb,"azeeza");
       wsd.modifierwallet(t,us.getbyid_user(Integer.valueOf(ps.Calcul_Livreur())).getWallet().getId_wallet());
        
    }
    
}
