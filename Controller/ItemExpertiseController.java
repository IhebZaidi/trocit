package Controller;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;


import Interface.MyListener10;
import Models.Expertise;

public class ItemExpertiseController {
    @FXML
    private Label nameLabel;

    @FXML
    private Label priceLable;

    @FXML
    private ImageView img;

    @FXML
    private void click(MouseEvent mouseEvent) {
        myListener10.onClickListener10(fruit);
    }

    private Expertise fruit;
    private MyListener10 myListener10;

    public void setData(Expertise fruit, MyListener10 myListener10) {
        this.fruit = fruit;
        this.myListener10 = myListener10;
        nameLabel.setText(fruit.gettitre());
        priceLable.setText( fruit.getdescription());
        
    }
}
