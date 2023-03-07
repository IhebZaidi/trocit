/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package NewController;

import Models.Club;
import Models.Communaute;
import Models.Rating;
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
public class communauteviewController implements Initializable {

    @FXML
    private VBox chosenFruitCard;
    @FXML
    private Label campname;
    @FXML
    private ImageView fruitImg;
    @FXML
    private Label nomlist;
    @FXML
    private Label descriptionlist;
    @FXML
    private Label type;
    @FXML
    private Label locationlist;
    @FXML
    private HBox hboxcamping;
    @FXML
    private ScrollPane scroll;
    @FXML
    private GridPane grid;
    @FXML
    private AnchorPane anchorforedit;

    /**
     * Initializes the controller class.
     */
    
     Communaute currentcamp;
     private Parent fxml;
      private List<Communaute> campings = new ArrayList<>();
    private Image image;
    private MyListener myListener;
    @FXML
    private HBox hboxcamping1;
    @FXML
    private TextField searchbox;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        hboxcamping.setVisible(false);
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
        campings.clear();
    
               campings.addAll(getData());
        if (campings.size() > 0) {
            setChosenCamping(campings.get(0));
            myListener = new MyListener() {
           

            

                @Override
                public void onClickListener(Communaute communaute) {
                   setChosenCamping(communaute);
                }

                @Override
                public void onClickListener(Club club) {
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
                fxmlLoader.setLocation(getClass().getResource("../NewGui/onecommunauteview.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                onecommunauteviewController onecommunauteviewController = fxmlLoader.getController();
                onecommunauteviewController.setData(campings.get(i),myListener);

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
    private void ajoutercommunaute(ActionEvent event) throws IOException {
        
          anchorforedit.setVisible(true);
           
                fxml = FXMLLoader.load(getClass().getResource("../NewGui/ajoutercommunaute.fxml"));
                         FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/ajoutercommunaute.fxml"));
                           Parent root =load.load();
                           ajoutercommunauteController c2=  load.getController();
                          fxml=root;
                            anchorforedit.getChildren().removeAll();
                             anchorforedit.getChildren().setAll(fxml);
                              anchorforedit.setVisible(true);   
    }

    @FXML
    private void modifiercommunaute(ActionEvent event) throws IOException {
           
           anchorforedit.setVisible(true);
           
                            fxml = FXMLLoader.load(getClass().getResource("../NewGui/modifiercommunaute.fxml"));
                         FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/modifiercommunaute.fxml"));
                           Parent root =load.load();
                           ModifiercommunauteController c2=  load.getController();
                           c2.getinfo(currentcamp);
                          fxml=root;
                            anchorforedit.getChildren().removeAll();
                             anchorforedit.getChildren().setAll(fxml);
                              anchorforedit.setVisible(true);   
    }

    @FXML
    private void supprimercommunaute(ActionEvent event) throws IOException {
        
        
        CommunauteServices s = new CommunauteServices();
        s.supprimerCommunaute(currentcamp.getId());
        Alert a = new Alert(Alert.AlertType.INFORMATION, "your communaute has been deleted");
                a.show();
                           FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/communauteview.fxml"));
                           Parent root =load.load();
                           communauteviewController c2=  load.getController();
                           Scene ss= new Scene(root);
                           Stage se= new Stage();
                           se=(Stage)((Node)event.getSource()).getScene().getWindow();
                           se.setScene(ss);
                           se.show();
    }

    @FXML
    private void gototransport(MouseEvent event) throws IOException {
        FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/clubview.fxml"));
                           Parent root =load.load();
                           clubviewController c2=  load.getController();
                           Scene ss= new Scene(root);
                           Stage se= new Stage();
                           se=(Stage)((Node)event.getSource()).getScene().getWindow();
                           se.setScene(ss);
                           se.show();
    }
    
    
    
    
    private List<Communaute> getData() throws SQLException {
      
            List<Communaute> campings = new ArrayList<>();
        CommunauteServices s = new CommunauteServices();
        Communaute camp1;

        for (int i = 0; i < s.afficherCommunaute().size(); i++) {
            Communaute get = s.afficherCommunaute().get(i);
            
            
            camp1 = new Communaute();
            camp1.setId(get.getId());
            camp1.setNom(get.getNom());
            camp1.setDescription(get.getDescription());
            camp1.setLocation(get.getLocation());
            camp1.setType(get.getType());
            camp1.setDate(get.getDate());
         
           
            
         
            campings.add(camp1);
        }
    

      
        return campings;
    }
    
    
     private void setChosenCamping(Communaute camp) {
        currentcamp=camp;
        campname.setText(camp.getNom());
        nomlist.setText(""+ camp.getNom());
       descriptionlist.setText(""+camp.getDescription());
       type.setText(camp.getType());
       locationlist.setText(camp.getLocation());
        chosenFruitCard.setStyle("-fx-background-color: #6DD100;\n" +
                "    -fx-background-radius: 30;");
    }

    @FXML
    private void ajouterclub(ActionEvent event) throws IOException {
        
        anchorforedit.setVisible(true);
           
                fxml = FXMLLoader.load(getClass().getResource("../NewGui/ajouterclub.fxml"));
                         FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/ajouterclub.fxml"));
                           Parent root =load.load();
                           ajouterClubController c2=  load.getController();
                           c2.getinfo(currentcamp);
                          fxml=root;
                            anchorforedit.getChildren().removeAll();
                             anchorforedit.getChildren().setAll(fxml);
                              anchorforedit.setVisible(true);   
        
    }

    @FXML
    private void rate(ActionEvent event) throws IOException {
        
        
         anchorforedit.setVisible(true);
           
                fxml = FXMLLoader.load(getClass().getResource("../NewGui/AjouterratingAdmin.fxml"));
                         FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/AjouterratingAdmin.fxml"));
                           Parent root =load.load();
                           AjouterratingAdminController c2=  load.getController();
                           Rating r = new Rating();
                           r.setId_comm(currentcamp.getId());
                           r.setId_utilisateur(1);
                           c2.getinfo(r);
                          fxml=root;
                            anchorforedit.getChildren().removeAll();
                             anchorforedit.getChildren().setAll(fxml);
                              anchorforedit.setVisible(true);   
    }

    @FXML
    private void gotorate(MouseEvent event) throws IOException {
        
           FXMLLoader load = new FXMLLoader(getClass().getResource("../NewGui/ratingview.fxml"));
                           Parent root =load.load();
                           rateviewController c2=  load.getController();
                           Scene ss= new Scene(root);
                           Stage se= new Stage();
                           se=(Stage)((Node)event.getSource()).getScene().getWindow();
                           se.setScene(ss);
                           se.show();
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
                public void onClickListener(Communaute communaute) {
                   setChosenCamping(communaute);
                }

                @Override
                public void onClickListener(Club club) {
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
                fxmlLoader.setLocation(getClass().getResource("../NewGui/onecommunauteview.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                onecommunauteviewController onecommunauteviewController = fxmlLoader.getController();
                onecommunauteviewController.setData(campings.get(i),myListener);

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
    
    
    
    
      private List<Communaute> getData(String recherche) throws SQLException {
      
            List<Communaute> campings = new ArrayList<>();
        CommunauteServices s = new CommunauteServices();
        Communaute camp1;

        for (int i = 0; i < s.recherche(recherche).size(); i++) {
            Communaute get = s.recherche(recherche).get(i);
            
            
            camp1 = new Communaute();
            camp1.setId(get.getId());
            camp1.setNom(get.getNom());
            camp1.setDescription(get.getDescription());
            camp1.setLocation(get.getLocation());
            camp1.setType(get.getType());
            camp1.setDate(get.getDate());
         
           
            
         
            campings.add(camp1);
        }
    

      
        return campings;
    }
    
}
