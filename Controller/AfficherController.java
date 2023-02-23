/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;

import Models.Troc;
import Services.TrocService;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIconView;
import javafx.scene.input.MouseEvent;
import java.io.IOException;
import java.net.URL;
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
public class AfficherController implements Initializable {
    
    @FXML
    private TableView<Troc> afficher;
    
     @FXML
    private TableColumn<Troc, Integer> produit1ref;
    @FXML
    private TableColumn<Troc, Integer> produit2ref;
    @FXML
    private TableColumn<Troc, String> nom1;
    @FXML
    private TableColumn<Troc, String> nom2;
    @FXML
    private TableColumn<Troc, Integer> numtel1;
    @FXML
    private TableColumn<Troc, Integer> numtel2;
    @FXML
    private TableColumn<Troc, String> shipping_adress1;
    @FXML
    private TableColumn<Troc, String> shipping_adress2;
    @FXML
    private TableColumn<Troc, String> description;
    
    @FXML
    private TableColumn<Troc, String> ModifCol;

    
    public static Troc troc ;
    
    public static int x ;

     @FXML
     private void addTroc(MouseEvent event) {
        try {
            Parent parent = FXMLLoader.load(getClass().getResource("../GUI/Ajout.fxml"));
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
        
            TrocService os = new TrocService(); 
        List<Troc> listtroc;
        listtroc = os.refreshTroc();
        ObservableList<Troc> liste = FXCollections.observableList(listtroc);
        afficher.setItems(liste);
    }
     
     

    
   
    

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        
         TrocService os = new TrocService(); 
        List<Troc> listtroc;
        listtroc = os.fetchTrocs();
        ObservableList<Troc> liste = FXCollections.observableList(listtroc);
      
        produit1ref.setCellValueFactory(new PropertyValueFactory<Troc,Integer>("produit1ref"));
        produit2ref.setCellValueFactory(new PropertyValueFactory<Troc,Integer>("produit2ref"));
        nom1.setCellValueFactory(new PropertyValueFactory<Troc,String>("nom1"));
        nom2.setCellValueFactory(new PropertyValueFactory<Troc,String>("nom2"));
        numtel1.setCellValueFactory(new PropertyValueFactory<Troc,Integer>("numtel1"));
        numtel2.setCellValueFactory(new PropertyValueFactory<Troc,Integer>("numtel2"));
        shipping_adress1.setCellValueFactory(new PropertyValueFactory<Troc,String>("shipping_adress1"));
        shipping_adress2.setCellValueFactory(new PropertyValueFactory<Troc,String>("shipping_adress2"));
        description.setCellValueFactory(new PropertyValueFactory<Troc,String>("Description"));
        
        
        //add cell of button edit 
         Callback<TableColumn<Troc, String>, TableCell<Troc, String>> cellFoctory = (TableColumn<Troc, String> param) -> {
            // make cell containing buttons
            final TableCell<Troc, String> cell = new TableCell<Troc, String>() {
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
                            
                            troc = afficher.getSelectionModel().getSelectedItem();
                            os.RemoveTroc(troc.getId_troc());
                            refreshTable();
                            
                           

                          

                        });
                        editIcon.setOnMouseClicked((MouseEvent event) -> {
                            
                            troc = afficher.getSelectionModel().getSelectedItem();
                            FXMLLoader loader = new FXMLLoader ();
                            loader.setLocation(getClass().getResource("../GUI/modifTroc.fxml"));
                            try {
                                loader.load();
                            } catch (IOException ex) {
                                Logger.getLogger(AfficherController.class.getName()).log(Level.SEVERE, null, ex);
                            }
                            
                            ModifTrocController ModifTrocController = loader.getController();
                            ModifTrocController.setUpdate(true);
                            ModifTrocController.setTextField(String.valueOf(troc.getProduit1ref()), String.valueOf(troc.getProduit2ref()),
                                    troc.getNom1(),troc.getNom2(),String.valueOf(troc.getNumtel1()),String.valueOf(troc.getNumtel2()),
                                    troc.getShipping_adress1(),
                                    troc.getShipping_adress2(),troc.getDescription());
                            Parent parent = loader.getRoot();
                            Stage stage = new Stage();
                            stage.setScene(new Scene(parent));
                            stage.initStyle(StageStyle.UTILITY);
                            stage.show();
                            x = troc.getId_troc();

                            

                           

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
