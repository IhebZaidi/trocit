/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Models.Livraison;
import Models.Troc;
import Services.LivraisonService;
import Services.TrocService;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIconView;
import javafx.scene.input.MouseEvent;
import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.util.List;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Callback;

/**
 * FXML Controller class
 *
 * @author Youssef
 */
public class AfficherLivraisonController implements Initializable {

    
    @FXML
    private TableView<Livraison> afficher;
   
    @FXML
    private TableColumn<Livraison, Integer> id_livreur;
    @FXML
    private TableColumn<Livraison, Date> date_demande;
    @FXML
    private TableColumn<Livraison, Date> date_livraison;
    @FXML
    private TableColumn<Livraison, String> etat_livraison;
    
    @FXML
    private TableColumn<Livraison, String> ModifCol;

    
    public static Livraison livraison ;
    
    public static int x ;

     @FXML
     private void addLivraison(MouseEvent event) {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("../GUI/ajoutlivraison.fxml"));
            Scene scene = new Scene(parent);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.initStyle(StageStyle.UTILITY);
            stage.show();
        } catch (IOException ex) {
            Logger.getLogger(AfficherController.class.getName()).log(Level.SEVERE, null, ex);
        }
     
   
        
        
    }
     
     @FXML
    private void refreshTable() {
        
            LivraisonService os = new LivraisonService(); 
        List<Livraison> listlivraison;
        listlivraison = os.refreshLivraison();
        ObservableList<Livraison> liste = FXCollections.observableList(listlivraison);
        
        afficher.setItems(liste);
    }
     
     

    
   
    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        
         LivraisonService os = new LivraisonService(); 
        List<Livraison> listlivraison;
        listlivraison = os.fetchLivraisons();
        ObservableList<Livraison> liste = FXCollections.observableList(listlivraison);
      
        id_livreur.setCellValueFactory(new PropertyValueFactory<Livraison,Integer>("id_livreur"));
        date_demande.setCellValueFactory(new PropertyValueFactory<Livraison,Date>("date_demande"));
        date_livraison.setCellValueFactory(new PropertyValueFactory<Livraison,Date>("date_livraison"));
        etat_livraison.setCellValueFactory(new PropertyValueFactory<Livraison,String>("etat"));
        
        
        
        //add cell of button edit 
         Callback<TableColumn<Livraison, String>, TableCell<Livraison, String>> cellFoctory = (TableColumn<Livraison, String> param) -> {
            // make cell containing buttons
            final TableCell<Livraison, String> cell = new TableCell<Livraison, String>() {
                @Override
                public void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    //that cell created only on non-empty rows
                    if (empty) {
                        setGraphic(null);
                        setText(null);

                    } else {

                        FontAwesomeIconView deleteIcon = new FontAwesomeIconView(FontAwesomeIcon.TRASH);
                        FontAwesomeIconView editIcon = new FontAwesomeIconView(FontAwesomeIcon.PENCIL_SQUARE);

                        deleteIcon.setStyle(
                                " -fx-cursor: hand ;"
                                + "-glyph-size:28px;"
                                + "-fx-fill:#ff1744;"
                        );
                        editIcon.setStyle(
                                " -fx-cursor: hand ;"
                                + "-glyph-size:28px;"
                                + "-fx-fill:#00E676;"
                        );
                        deleteIcon.setOnMouseClicked((MouseEvent event) -> {
                            
                            livraison = afficher.getSelectionModel().getSelectedItem();
                            os.RemoveLivraison(livraison.getId_livraison());
                            refreshTable();
                            
                           

                          

                        });
                        editIcon.setOnMouseClicked((MouseEvent event) -> {
                            
                            livraison = afficher.getSelectionModel().getSelectedItem();
                            FXMLLoader loader = new FXMLLoader ();
                            loader.setLocation(getClass().getResource("../GUI/modifLivraison.fxml"));
                            try {
                                loader.load();
                            } catch (IOException ex) {
                                Logger.getLogger(AfficherController.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            
                            ModifLivraisonController ModifLivraisonController = loader.getController();
                            ModifLivraisonController.setUpdate(true);
                            ModifLivraisonController.setTextField(String.valueOf(livraison.getId_troc()),String.valueOf(livraison.getId_livreur()),
                                    livraison.getEtat());
                            Parent parent = loader.getRoot();
                            Stage stage = new Stage();
                            stage.setScene(new Scene(parent));
                            stage.initStyle(StageStyle.UTILITY);
                            stage.show();
                            x = livraison.getId_livraison();

                            

                           

                        });

                        HBox managebtn = new HBox(editIcon, deleteIcon);
                        managebtn.setStyle("-fx-alignment:center");
                        HBox.setMargin(deleteIcon, new Insets(2, 2, 0, 3));
                        HBox.setMargin(editIcon, new Insets(2, 3, 0, 2));

                        setGraphic(managebtn);

                        setText(null);

                    }
                }

            };

            return cell;
        };
         ModifCol.setCellFactory(cellFoctory);


       
       
        afficher.setItems(liste);
        // TODO
    }    
    
  
    
    
}
