import cse213.arithmeticoperationsec4.Product;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.scene.control.TextField;

public class ArithmeticOperationViewControllerSec4
{
    @javafx.fxml.FXML
    public void initialize() {
    }}
@javafx.fxml.FXML
private TextField xTextField;
@javafx.fxml.FXML
private TextField yTextField;
@javafx.fxml.FXML
private Label resultLabel;

@javafx.fxml.FXML
public void divideButtonOnMouseClicked(Event event) {
}

@javafx.fxml.FXML
public void substractButtonOnAction(ActionEvent actionEvent) {
}

@javafx.fxml.FXML
public void multiplyButtonOnMouseClicked(Event event) {
}

@javafx.fxml.FXML
public void addButtonOnMouseClicked(Event event) {

    //Product p1 = new Product(), p2 = new Product();
    //System.out.print(p1.id);

    String xStr = xTextField.getText();     //"12"
    String yStr = yTextField.getText();     //"13"
    int xVal = Integer.parseInt(xStr);      // 12 -> no
    int yVal = Integer.parseInt(yStr);      // 13 -> no
    int sum = xVal + yVal;                  // 25 -> no
    String sumStr = Integer.toString(sum);  // "25"

    resultLabel.setText(sumStr);

}

void main() {
}