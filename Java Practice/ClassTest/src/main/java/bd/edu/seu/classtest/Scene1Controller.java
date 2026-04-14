package bd.edu.seu.classtest;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.net.URL;
import java.util.RandomAccess;
import java.util.ResourceBundle;

public class Scene1Controller implements Initializable {

    public static String X_book = "A" , X_genre = "A", x_status = "A";

    @FXML
    private TextField bookName;

    @FXML
    private ChoiceBox<String> genreSelect;

    @FXML
    private RadioButton one;

    @FXML
    private ToggleGroup same;

    @FXML
    private RadioButton two;

//    @FXML
//    void bookSelect() {
//        X_genre = genreSelect.getValue();
//        threef = true;
//    }


    @FXML
    void choseStatus() {
        if(one.isSelected()) {
            x_status = "Available";
        }
        else {
            x_status = "Not Available";
        }
    }
//    @FXML
//    void bookNamef() {
//        X_book = bookName.getText();
//        twof = true;
//    }

    @FXML
    void save() {
        X_genre = genreSelect.getValue();
        X_book = bookName.getText();

        try{
            RandomAccessFile raf = new RandomAccessFile("data.txt" , "rw");
            String line = X_book + " " + X_genre + " " + x_status;
            raf.seek(raf.length());
            raf.write(line.getBytes());
        }catch(IOException ex){
            ex.printStackTrace();
        }
        //HelloApplication.changeScene("Scene2");
       // System.out.println(X_book + " " + X_genre + " " + x_status);
        if(X_book.equals("A") || X_genre.equals("A") || x_status.equals("A") ){

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Alert");
            alert.setHeaderText("Input missing");
        }
        else {
            HelloApplication.changeScene("Scene2");
            System.out.println(X_book + " " + X_genre + " " + x_status);

        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<String> book_genre = FXCollections.observableArrayList();
        book_genre.add("Ficton");
        book_genre.add("Novel");
        book_genre.add("Poetry");

        genreSelect.setItems(book_genre);

    }
}
