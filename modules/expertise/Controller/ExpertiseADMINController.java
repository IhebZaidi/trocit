package Controller;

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

import Models.Expertise;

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
import Services.ExpertiseService;


import Interface.MyListener10;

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
     
    public static int x;

    private List<Expertise> fruits = new ArrayList<>();
    private Image image;
    private MyListener10 myListener10;
    ExpertiseService gs = new ExpertiseService();
    @FXML
    private Button profile;
    @FXML
    private Label id;
    @FXML
    private Button ajouterR;
    @FXML
    private Button supprimerE;
    @FXML
    private Button AfficherRapportcell;

    private List<Expertise> getData() {
        List<Expertise> fruits = new ArrayList<>();
        
        fruits =gs.afficherexpertise();
        
        

        return fruits;
    }

    private void setChosenFruit(Expertise fruit) {
         LocalDate localDate = LocalDate.now();
        jeton.setText(fruit.getdescription());
       //jeton.setText(String.valueOf(fruit.getWallet().getNb_jeton()));
      //image = new Image(getClass().getResourceAsStream(fruit.getImgSrc()));
        //fruitImg.setImage(image);
        nom.setText(fruit.gettitre());
        role.setText(localDate.toString()); 
       id.setText(String.valueOf(fruit.getId_expertise()));
       x = Integer.valueOf(id.getText());
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        fruits.addAll(getData());
        if (fruits.size() > 0) {
            setChosenFruit(fruits.get(0));
            myListener10 = new MyListener10() {
               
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
                itemController.setData(fruits.get(i),myListener10);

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
        
        
    }

    @FXML
    private void CONSULTER(ActionEvent event) throws IOException {
        
        Parent root2 = FXMLLoader.load(getClass().getResource("../gui/AjouterExpertise.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
    }
       /*

    private void qrcode(ActionEvent event) throws IOException, WriterException, DocumentException {
        
     String afficher;
       afficher="DESCRIPTION :" + jeton.getText() + "\n";
       afficher="TITRE :" + nom.getText() + "\n" ;
       afficher="Date :" + role.getText() + "\n" ;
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
*/
    @FXML
    private void ajouterR(ActionEvent event) throws IOException {
         Parent root2 = FXMLLoader.load(getClass().getResource("../gui/AjouterRapport.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
    }

   
    @FXML
    private void supprimerE(ActionEvent event) {
           ExpertiseService es = new ExpertiseService();
       Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("Supprimer Expertise");
		alert.setHeaderText(null);
		alert.setContentText("Expertise supprimé avec succès ! !");
		alert.showAndWait();
       es.supprimerexpertise(ExpertiseADMINController.x);
    }

    @FXML
    private void ModfierExpertise(ActionEvent event) throws IOException {
        Parent root2 = FXMLLoader.load(getClass().getResource("../gui/ModifierExpertise.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
    }

    @FXML
    private void AfficherRapportcell(ActionEvent event) throws IOException {
        Parent root2 = FXMLLoader.load(getClass().getResource("../gui/Rapport_ADMIN.fxml"));
            Scene scene2 = new Scene(root2);
            Stage stage2;
            stage2 = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage2.setScene(scene2);
            stage2.show(); 
        
    }

    
    }
  
    

