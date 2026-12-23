package Controller;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;


import gui.MyListenerExpertise;
import models.Expertise;

public class ItemExpertiseController {
    @FXML
    private Label nameLabel;

    @FXML
    private Label priceLable;

    @FXML
    private ImageView img;

    @FXML
    private void click(MouseEvent mouseEvent) {
        myListenerExpertise.onClickListener10(fruit);
    }

    private Expertise fruit;
    private MyListenerExpertise myListenerExpertise;

    public void setData(Expertise fruit, MyListenerExpertise myListenerExpertise) {
        this.fruit = fruit;
        this.myListenerExpertise = myListenerExpertise;
        nameLabel.setText(fruit.gettitre());
        priceLable.setText( fruit.getdescription());
        
    }
}
