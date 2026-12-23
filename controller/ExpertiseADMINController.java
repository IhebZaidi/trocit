package Controller;

import gui.MyListenerExpertise;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import models.Expertise;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import services.ExpertiseService;



import java.time.LocalDate;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class ExpertiseADMINController implements Initializable {
    @FXML
    private VBox chosenFruitCard;
/*
    @FXML
    private Label fruitNameLable;*/
     @FXML
    private Label role;
      @FXML
    private Label jeton;
     
      
       @FXML
    private Label nom;
      
/*
    @FXML
    private Label fruitPriceLabel;*/
/*
    @FXML
    private ImageView fruitImg;
*/
    @FXML
    private ScrollPane scroll;

    @FXML
    private GridPane grid;
     
   
    public static int y;

    private List<Expertise> fruits = new ArrayList<>();
    private Image image;
    private MyListenerExpertise myListenerExpertise;
    ExpertiseService gs = new ExpertiseService();
    @FXML
    private Button profile;
   
    @FXML
    private Button ajouterR;
    Expertise fruit = new Expertise();
    @FXML
    private Label id123;
    @FXML
    private Label id;

    private List<Expertise> getData() {
        List<Expertise> fruits = new ArrayList<>();
        
        fruits =gs.afficherexpertise1();
        
        

        return fruits;
    }
    

    private void setChosenFruit(Expertise fruit) {
         LocalDate localDate = LocalDate.now();
        jeton.setText(fruit.getdescription());
    
      //image = new Image(getClass().getResourceAsStream(fruit.getImgSrc()));
        //fruitImg.setImage(image);
        nom.setText(fruit.gettitre());
        role.setText(localDate.toString()); 
       // id123.setText(String.valueOf(fruit.get
     
       y=fruit.getId_expertise();
       
        System.out.println("id expert : "+fruit.getId_expertise());
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        fruits.addAll(getData());
        if (fruits.size() > 0) {
            setChosenFruit(fruits.get(0));
            myListenerExpertise = new MyListenerExpertise() {
               
                @Override
                public void onClickListener10(Expertise u) {
                    setChosenFruit(u);
                }
                
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < fruits.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../GUI/itemExpertise.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                ItemExpertiseController itemController = fxmlLoader.getController();
                itemController.setData(fruits.get(i),myListenerExpertise);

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



    @FXML
    private void profile(ActionEvent event) throws IOException {
        
         Parent root2 = FXMLLoader.load(getClass().getResource("../gui/Rapport_ADMIN.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
    }

       
    @FXML
    private void ajouterR(ActionEvent event) throws IOException {
         Parent root2 = FXMLLoader.load(getClass().getResource("../gui/AjouterRapport.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
            
           
            
            
    }

   

   

   

    
    }
  
    

