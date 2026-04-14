package bd.edu.seu.couriermanagmentsystem.User.userDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.IPropertyContainer;
import com.itextpdf.layout.element.Paragraph;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;

import static bd.edu.seu.couriermanagmentsystem.User.userDeshboard.Features.userCourierController.*;

public class userInvoiceController implements Initializable {

    @FXML
    private Label text1;

    @FXML
    private Label text2;

    @FXML
    private Label text3;

    @FXML
    private Label text4;

    @FXML
    private Label text5;

    @FXML
    private Label text6;

    @FXML
    private Label text7;

    @FXML
    private Label text8;

    @FXML
    void back(ActionEvent event) {
        HelloApplication.changeScene("userDeshboard");
    }
    @FXML
    void download(ActionEvent event) {
        try {
            String outputPath = System.getProperty("user.home") + File.separator + "invoice.pdf";
            PdfWriter writer = new PdfWriter(outputPath);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document doc = new Document(pdfDoc);

            // Title
            Paragraph title = new Paragraph("INVOICE").setBold().setFontSize(24).setItalic();
            doc.add(title);
            doc.add(new Paragraph("\n"));

            // Info
            doc.add(new Paragraph("Tracking Number: " + track1));
            doc.add(new Paragraph("Customer Name: " + nameR1));
            doc.add(new Paragraph("Phone Number: " + numberR1));
            doc.add(new Paragraph("Pickup Zone: " + zoneR1));
            doc.add(new Paragraph("Delivery Address: " + adressR1));
            doc.add(new Paragraph("Weight: " + weightR1));
            doc.add(new Paragraph("Invoice Date: " + dateR1));
            doc.add(new Paragraph("Item Price: " + priceR1));

            // Thank you note
            doc.add(new Paragraph("\n"));
            Paragraph thankYou = new Paragraph("Thank you for using our service!").setItalic().setFontSize(12).add("");
            doc.add(thankYou);
            doc.close();
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation");
            alert.setHeaderText(null);
            alert.setContentText("Invoice has been successfully downloaded");
            alert.showAndWait();
            HelloApplication.changeScene("userDeshboard");
        } catch (NumberFormatException e) {
            e.printStackTrace();
            System.out.println("Problem in userInvoiceController");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Problem in userInvoiceController");
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        text1.setText(track1);
        text2.setText(nameR1);
        text3.setText(numberR1);
        text4.setText(zoneR1);
        text5.setText(adressR1);
        text6.setText(weightR1);
        text7.setText(dateR1);
        text8.setText(priceR1);
    }
}
