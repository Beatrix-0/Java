package bd.edu.seu.siam.Controller;

import bd.edu.seu.siam.Model.MySeries;
import bd.edu.seu.siam.Service.MySeriesService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private TextField name;

    @FXML
    private TextField rating;

    @FXML
    private TextField season;

    @FXML
    private TextField year;

    MySeriesService mySeriesService = new MySeriesService();
    String a = "";
    String b = "";
    String c = "";
    String d = "";

    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    @FXML
    void save(ActionEvent event) {
        String seriesName = name.getText();
        int Season = Integer.parseInt(season.getText());
        int Year = Integer.parseInt(year.getText());
        Double seriesRating = Double.parseDouble(rating.getText());
//         a = seriesName ;
//         b = year.getText();
//         c = season.toString();
//         d = year.getText();
//        //System.out.println(a + " " + b + " " + c + " " + d );
//
//        if (  a.isEmpty() ||  name.getText().isEmpty() ||){
//            System.out.println("Siam");
//            alert.setTitle("Information");
//            alert.setHeaderText(null);
//            alert.setContentText("Name is empty");
//            alert.showAndWait();
//        }
//        else if (season.getText().isEmpty()){
//            alert.setTitle("Information");
//            alert.setHeaderText(null);
//            alert.setContentText("Season is empty");
//            alert.showAndWait();
//        }
//        else if (year.getText().isEmpty()){
//            alert.setTitle("Information");
//            alert.setHeaderText(null);
//            alert.setContentText("Year is empty");
//            alert.showAndWait();
//        }
//        else if (rating.getText().isEmpty()){
//            alert.setTitle("Information");
//            alert.setHeaderText(null);
//            alert.setContentText("Year is empty");
//            alert.showAndWait();
//        }
        MySeries myseries = new MySeries(seriesName, Season, Year, seriesRating);
        // System.out.println(myseries.toString());
        // System.out.println(seriesName + " " + Season + " " + Year + " " + seriesRating);
        mySeriesService.save(myseries);
        alert.setTitle("Information");
        alert.setHeaderText(null);
        alert.setContentText("Series saved successfully");
        alert.showAndWait();

        System.out.println("Series saved successfully");
    }

}
