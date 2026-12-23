/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NewController;

import Models.Club;
import Models.Communaute;
import Models.Rating;
import Services.ClubServices;
import Services.CommunauteServices;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import trocit2.MyListener;

/**
 * FXML Controller class
 *
 * @author Iheb
 */
public class clubviewController implements Initializable {

    @FXML
    private VBox chosenFruitCard;
    @FXML
    private Label Capacity;
    @FXML
    private ImageView fruitImg;
    @FXML
    private Label Club_name;
    @FXML
    private Label Manager_name;
    @FXML
    private HBox hboxtransport;
    @FXML
    private ScrollPane scroll;
    @FXML
    private GridPane grid;
    @FXML
    private AnchorPane anchorforedit;

    /**
     * Initializes the controller class.
     */
     Club currentcamp;
     private Parent fxml;
      private List<Club> campings = new ArrayList<>();
    private Image image;
    private MyListener myListener;
    @FXML
    private Label Location;
    @FXML
    private TextField searchbox;
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        hboxtransport.setVisible(false);
        anchorforedit.setVisible(false);
        try {
            // TODO
            afficher();
        } catch (SQLException ex) {
            Logger.getLogger(communauteviewController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }    
    
    
    
    

 public void afficher() throws SQLException
    {
               campings.addAll(getData());
        if (campings.size() > 0) {
            setChosenCamping(campings.get(0));
            myListener = new MyListener() {
           

            

                @Override
                public void onClickListener(Communaute communaute) {
                 
                      throw new UnsupportedOperationException("Not supported yet.");
                }

                @Override
                public void onClickListener(Club club) {
                    setChosenCamping(club); //To change body of generated methods, choose Tools | Templates.
                }

                @Override
                public void onClickListener(Rating rate) {
                    throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
                }
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < campings.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../NewGui/oneclubview.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                OneclubviewController OneclubviewController = fxmlLoader.getController();
                OneclubviewController.setData(campings.get(i),myListener);

                if (column == 2) {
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
    private void gotocamping(MouseEvent event) throws IOException {
             FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/communauteview.fxml"));
                           Parent root =load.load();
                           communauteviewController c2=  load.getController();
                           Scene ss= new Scene(root);
                           Stage se= new Stage();
                           se=(Stage)((Node)event.getSource()).getScene().getWindow();
                           se.setScene(ss);
                           se.show();
    }
    
    
     
    private List<Club> getData() throws SQLException {
      
            List<Club> campings = new ArrayList<>();
        ClubServices s = new ClubServices();
        Club camp1;

        for (int i = 0; i < s.afficherClub().size(); i++) {
            Club get = s.afficherClub().get(i);
            
            
            camp1 = new Club();
            camp1.setId(get.getId());
            camp1.setClub_name(get.getClub_name());
            camp1.setCapacity(get.getCapacity());
            camp1.setCommunaute(get.getCommunaute());
            camp1.setManager_name(get.getManager_name());
          camp1.setLocation(get.getLocation());
           camp1.setId_communaute(get.getId_communaute());
            
         
            campings.add(camp1);
        }
    

      
        return campings;
    }
    
    
    
    
     private void setChosenCamping(Club camp) {
        currentcamp=camp;
        currentcamp.setId(camp.getId());
        Club_name.setText(camp.getClub_name());
        Capacity.setText(""+ camp.getCapacity());
        Location.setText(""+camp.getLocation());
       Manager_name.setText(""+camp.getManager_name());

     Manager_name.setText(""+camp.getManager_name());
        chosenFruitCard.setStyle("-fx-background-color: #6DD100;\n" +
                "    -fx-background-radius: 30;");
    }


    @FXML
    private void modifierclub(ActionEvent event) throws IOException {
        
                   anchorforedit.setVisible(true);
           
                            fxml = FXMLLoader.load(getClass().getResource("../NewGui/modifierclub.fxml"));
                         FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/modifierclub.fxml"));
                           Parent root =load.load();
                           ModifierclubController c2=  load.getController();
                           c2.getinfo(currentcamp);
                          fxml=root;
                            anchorforedit.getChildren().removeAll();
                             anchorforedit.getChildren().setAll(fxml);
                              anchorforedit.setVisible(true);   
        
    }

    @FXML
    private void supprimerclub(ActionEvent event) throws IOException {
        
         ClubServices s = new ClubServices();
        s.supprimerClub(currentcamp.getId());
        Alert a = new Alert(Alert.AlertType.INFORMATION, "your club has been deleted");
                a.show();
                           FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/clubview.fxml"));
                           Parent root =load.load();
                           clubviewController c2=  load.getController();
                           Scene ss= new Scene(root);
                           Stage se= new Stage();
                           se=(Stage)((Node)event.getSource()).getScene().getWindow();
                           se.setScene(ss);
                           se.show();
        
    }

    @FXML
    private void Recommandation(ActionEvent event) {
         ClubServices s = new ClubServices();
      
        Alert a = new Alert(Alert.AlertType.INFORMATION,s.Calcul_Comunaute());
        a.show();
    }

    @FXML
    private void rechercher(KeyEvent event) throws SQLException {
        
        
        
         campings.clear();
               campings.addAll(getData(searchbox.getText()));
        if (campings.size() > 0) {
              grid.getChildren().clear();
            setChosenCamping(campings.get(0));
            myListener = new MyListener() {
           

            

          
                @Override
                public void onClickListener(Club club) {
                   setChosenCamping(club);
                }

                  @Override
                  public void onClickListener(Communaute communaute) {
                      throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
                  }

                  @Override
                  public void onClickListener(Rating rate) {
                      throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
                  }

      
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < campings.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../NewGui/oneclubview.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                OneclubviewController OneclubviewController = fxmlLoader.getController();
                OneclubviewController.setData(campings.get(i),myListener);

                if (column == 2) {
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
    
    
    
    
      private List<Club> getData(String recherche) throws SQLException {
      
            List<Club> campings = new ArrayList<>();
        ClubServices s = new ClubServices();
        Club camp1;

        for (int i = 0; i < s.recherche(recherche).size(); i++) {
            Club get = s.recherche(recherche).get(i);
            
            
            camp1 = new Club();
            camp1.setId(get.getId());
            camp1.setClub_name(get.getClub_name());
            camp1.setManager_name(get.getManager_name());
            camp1.setCapacity(get.getCapacity());
            camp1.setLocation(get.getLocation());
         
           
            
         
            campings.add(camp1);
        }
    

      
        return campings;
    }
}
