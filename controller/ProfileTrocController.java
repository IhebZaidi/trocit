/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import Models.Livraison;
import Models.Troc;
import Services.LivraisonService;
import Services.TrocService;
import Utilities.sms;
import gui.MyListenerTroc;
import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Pagination;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import models.Categorie;
import models.User;
import services.Userservices;
import services.categorieService;
import services.offreService;

/**
 * FXML Controller class
 *
 * @author Youssef
 */
public class ProfileTrocController implements Initializable {

    @FXML
    private VBox chosenFruitCard;
    @FXML
    private Label id_troc;
    @FXML
    private ScrollPane scroll;
    @FXML
    private GridPane grid;
    @FXML
    private Label num2;
    @FXML
    private Label nom2;
    @FXML
    private Label num1;
    @FXML
    private Label adresse1;
    @FXML
    private Label adresse2;
    @FXML
    private Label nom1;
    @FXML
    private Button supprimer;
    
    
    
    
     private List<Troc> fruits = new ArrayList<>();
    private Image image;
    private MyListenerTroc myListener;
        TrocService gs = new TrocService();
            Userservices us= new Userservices();
             Categorie c = new Categorie();
   offreService os = new offreService(); 
   categorieService cs = new categorieService();
               int idoffre = controller.ClientitemController.of.getId();

           User user= us.getbyid_user(os.afficherOffreIdUser(idoffre));
    @FXML
    private Button ajoutlivraison;

        private List<Troc> getData() {
        List<Troc> fruits = new ArrayList<>();
       //  int x = user.getNumero();

        
        fruits =gs.fetchTrocsParUser(ClientinterfaceController.x);
            System.out.println(ClientinterfaceController.x);
        
        

        return fruits;
    }
        
         private void setChosenFruit(Troc fruit) {
        nom1.setText(fruit.getNom1());
        nom2.setText(fruit.getNom2());
        adresse1.setText(fruit.getShipping_adress1());
        adresse2.setText(fruit.getShipping_adress2());
        num1.setText(Integer.toString(fruit.getNumtel1()));
        num2.setText(Integer.toString(fruit.getNumtel2()));
        id_troc.setText(Integer.toString(fruit.getId_troc()));
        
        
        
        


        


      //image = new Image(getClass().getResourceAsStream(fruit.getImgSrc()));
        //fruitImg.setImage(image);
     
    }


    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
          fruits.addAll(getData());
        if (fruits.size() > 0) {
            setChosenFruit(fruits.get(0));
            myListener = new MyListenerTroc() {
               

                @Override
                public void onClickListener(Troc t) {
                         setChosenFruit(t);
                }
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < fruits.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../GUI/ItemTroc.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                Controller.TrocItemController itemController = fxmlLoader.getController();
                itemController.setData(fruits.get(i),myListener);

                if (column == 3) {
                    column = 0;
                    row++;
                }

                grid.add(anchorPane, column++, row); //(child,column,row)
                //set grid width
                grid.setMinWidth(Region.USE_COMPUTED_SIZE);
                grid.setPrefWidth(Region.USE_COMPUTED_SIZE);
                grid.setMaxWidth(Region.USE_PREF_SIZE);

                //set grid height
                grid.setMinHeight(Region.USE_COMPUTED_SIZE);
                grid.setPrefHeight(Region.USE_COMPUTED_SIZE);
                grid.setMaxHeight(Region.USE_PREF_SIZE);

                GridPane.setMargin(anchorPane, new Insets(10));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        // TODO
    }    

    private void profile(ActionEvent event) throws IOException {
        Parent root7 = FXMLLoader.load(getClass().getResource("../gui/profile.fxml"));
            Scene scene7 = new Scene(root7);
            Stage stage7;
            stage7 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage7.setScene(scene7);
            stage7.show(); 
        
    }

    @FXML
    private void supprimer(ActionEvent event) {
        
        gs.RemoveTroc(Integer.valueOf(id_troc.getText()));
        fruits = getData();
        refreshGrid();
    }

    @FXML
    private void ajoutlivriaosn(ActionEvent event) {
        Livraison l = new Livraison();

        LocalDate currentDate = LocalDate.now();


        int resIDTROC = Integer.valueOf(id_troc.getText());
        int resIDLIVREUE = 9;
        Date resDateDemande = Date.valueOf(currentDate);
        Date resDateLivraison = Date.valueOf(currentDate);
        String resEtat = "En Attente";

        LivraisonService  psd = new LivraisonService ();

        //Walletservices wcd = new Walletservices();
        l = new Livraison(resIDTROC,resIDLIVREUE,resDateDemande,resDateLivraison,resEtat);
                
        psd.addLivraison(l);
        sms.sendsms();
        
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText(null);
        alert.setContentText("Votre demande de livraison est effectuée avec succès, vous allez reçevoir un SMS pour la confirmation");
        alert.showAndWait();
        
        
        
        
    }
    
    private void refreshGrid() {
    // Effacer toutes les lignes actuelles de la grille
    grid.getChildren().clear();
    grid.getRowConstraints().clear();
    // Regénérer la grille avec les données mises à jour
    int column = 0;
    int row = 1;
    try {
        for (int i = 0; i < fruits.size(); i++) {
            FXMLLoader fxmlLoader = new FXMLLoader();
            fxmlLoader.setLocation(getClass().getResource("../GUI/ItemTroc.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                Controller.TrocItemController itemController = fxmlLoader.getController();
                itemController.setData(fruits.get(i),myListener);

                if (column == 3) {
                    column = 0;
                    row++;
                }

                grid.add(anchorPane, column++, row); //(child,column,row)
                //set grid width
                grid.setMinWidth(Region.USE_COMPUTED_SIZE);
                grid.setPrefWidth(Region.USE_COMPUTED_SIZE);
                grid.setMaxWidth(Region.USE_PREF_SIZE);

                //set grid height
                grid.setMinHeight(Region.USE_COMPUTED_SIZE);
                grid.setPrefHeight(Region.USE_COMPUTED_SIZE);
                grid.setMaxHeight(Region.USE_PREF_SIZE);

                GridPane.setMargin(anchorPane, new Insets(10));
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    }
    
}
