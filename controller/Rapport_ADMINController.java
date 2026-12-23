/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Controller;


import gui.MyListenerRapport;
import models.Rapport;

import services.RapportService;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.embed.swing.SwingFXUtils;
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
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javax.imageio.ImageIO;

/**
 * FXML Controller class
 *
 * @author MSI
 */
public class Rapport_ADMINController implements Initializable {

    @FXML
    private VBox chosenFruitCard;
    @FXML
    private ScrollPane scroll;
    @FXML
    private GridPane grid;
    @FXML
    private Label Titrelab;
   
    
    
    
    private List<Rapport> fruits = new ArrayList<>();
    private Image image;
    private MyListenerRapport myListenerRapport;
    RapportService rs = new RapportService();
    @FXML
    private Button profile;
    @FXML
    private Label Desclab;
    @FXML
    private Label datelab;
    @FXML
    private Button supprimerR;
    public static int y;
    @FXML
    private Label REF;

    private List<Rapport> getData() {
        List<Rapport> fruits = new ArrayList<>();
        
        fruits =rs.afficherrapport();
        
        

        return fruits;
    }

    private void setChosenFruit(Rapport fruit) {
         LocalDate localDate = LocalDate.now();
        Titrelab.setText(fruit.getTitre_rapport());
       //jeton.setText(String.valueOf(fruit.getWallet().getNb_jeton()));
      //image = new Image(getClass().getResourceAsStream(fruit.getImgSrc()));
        //fruitImg.setImage(image);
        Desclab.setText(fruit.getDescription_produit());
       datelab.setText(localDate.toString());       
       REF.setText(String.valueOf(fruit.getReference()));
       y = Integer.valueOf(REF.getText());
       
    }
    
  

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        fruits.addAll(getData());
        if (fruits.size() > 0) {
            setChosenFruit(fruits.get(0));
            myListenerRapport = new MyListenerRapport() {
               
                @Override
                public void onClickListener11(Rapport u) {
                    setChosenFruit(u);
                }
                
            };
        }
        int column = 0;
        int row = 1;
        try {
            for (int i = 0; i < fruits.size(); i++) {
                FXMLLoader fxmlLoader = new FXMLLoader();
                fxmlLoader.setLocation(getClass().getResource("../GUI/Itemrapport.fxml"));
                AnchorPane anchorPane = fxmlLoader.load();

                ItemrapportController itemrapportController = fxmlLoader.getController();
                itemrapportController.setData(fruits.get(i),myListenerRapport);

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
    private void profile(ActionEvent event) {
    }

    
    @FXML
    private void qrcode(ActionEvent event) throws FileNotFoundException, DocumentException, IOException {
         String afficher;
       afficher="DESCRIPTION :" + Titrelab.getText() + "\n";
       afficher="TITRE :" + Desclab.getText() + "\n" ;
       afficher="Date :" + datelab.getText() + "\n" ;
   QRCodeWriter qrCodeWriter = new QRCodeWriter();
    String myWeb = afficher;
    int width = 300;
    int height = 300;
    String fileType = "png";

    // Create PDF file with the contents of afficher
    Document document = new Document();
    PdfWriter.getInstance(document, new FileOutputStream("myPdfFile.pdf"));
    document.open();
   Paragraph title = new Paragraph("RAPPORT", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, Font.BOLD, BaseColor.RED));
title.setAlignment(Element.ALIGN_CENTER); // Align the title to the center of the page
document.add(title);

// Add an empty line to separate the title from the content
document.add(new Paragraph("\n"));

// Add the content of afficher to the document
document.add(new Paragraph(afficher));

document.close();



    // Create QR code image using the PDF file
    BufferedImage bufferedImage = null;
    try {
        BitMatrix byteMatrix = qrCodeWriter.encode("myPdfFile.pdf "+document, BarcodeFormat.QR_CODE, width, height);
        bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        bufferedImage.createGraphics();

        Graphics2D graphics = (Graphics2D) bufferedImage.getGraphics();
        graphics.setColor(Color.WHITE);
        graphics.fillRect(0, 0, width, height);
        graphics.setColor(Color.BLACK);

        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {

                if (!byteMatrix.get(i, j)) {
                    graphics.fillRect(i, j, 1, 1);
                } else {
                    // do nothing
                }
            }
        }
        System.out.println("Success...");
    } catch (WriterException ex) {
        java.util.logging.Logger.getLogger(AjouterExpertiseController.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
    }

    // Display QR code image in JavaFX ImageView
    ImageView qrView = new ImageView();
    qrView.setImage(SwingFXUtils.toFXImage(bufferedImage, null));
    File outputfile = new File("myQRCode.png");
ImageIO.write(bufferedImage, "png", outputfile);
}

    @FXML
    private void supprimerR(ActionEvent event) {
             RapportService rs = new RapportService();
       Alert alert = new Alert(Alert.AlertType.INFORMATION);
		alert.setTitle("Supprimer Rapport");
		alert.setHeaderText(null);
		alert.setContentText("Rapport supprimé avec succès ! !");
		alert.showAndWait();
              rs.supprimerrapport(Rapport_ADMINController.y);
        
    }

    @FXML
    private void ModifierR(ActionEvent event) throws IOException {
             Parent root2 = FXMLLoader.load(getClass().getResource("../gui/ModfierRapport.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
    }

    @FXML
    private void RetourEXP(ActionEvent event) throws IOException {
           Parent root2 = FXMLLoader.load(getClass().getResource("../gui/ExpertiseADMIN.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
    }

    }
    

