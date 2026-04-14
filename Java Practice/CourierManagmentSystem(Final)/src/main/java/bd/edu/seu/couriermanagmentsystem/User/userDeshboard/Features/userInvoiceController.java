package bd.edu.seu.couriermanagmentsystem.User.userDeshboard.Features;

import bd.edu.seu.couriermanagmentsystem.HelloApplication;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Text;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.element.LineSeparator;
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
    private Label text9;

    @FXML
    void back(ActionEvent event) {
        HelloApplication.changeScene("userDeshboard");
    }

    @FXML
    void download(ActionEvent event) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Invoice");
        fileChooser.setInitialFileName("invoice_" + track1 + ".pdf");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("PDF Files", "*.pdf"));
        File file = fileChooser.showSaveDialog(null);

        if (file != null) {
            try {
                PdfWriter writer = new PdfWriter(file.getAbsolutePath());
                PdfDocument pdfDoc = new PdfDocument(writer);
                Document doc = new Document(pdfDoc);

                // Header with styling
                Paragraph header = new Paragraph()
                        .add(new Text("COURIER MANAGEMENT SYSTEM\n")
                                .setFontSize(18)
                                .setBold()
                                .setFontColor(ColorConstants.BLUE))
                        .add(new Text("INVOICE\n\n")
                                .setFontSize(24)
                                .setBold())
                        .setTextAlignment(TextAlignment.CENTER);
                doc.add(header);

//                // Horizontal line
//                doc.add(new com.itextpdf.layout.element.LineSeparator(
//                        new com.itextpdf.layout.properties.SolidLine())
//                        .setWidth(300)
//                        .setMarginBottom(15));

                // Invoice details in two columns
                float[] columnWidths = {200, 300};
                com.itextpdf.layout.element.Table table = new com.itextpdf.layout.element.Table(columnWidths);

                addTableRow(table, "Tracking Number:", track1);
                addTableRow(table, "Customer Name:", nameR1);
                addTableRow(table, "Phone Number:", numberR1);
                addTableRow(table, "Pickup Zone:", zoneR1);
                addTableRow(table, "Delivery Address:", adressR1);
                addTableRow(table, "Package Weight:", weightR1);
                addTableRow(table, "Invoice Date:", dateR1);
                addTableRow(table, "Item Price:", priceR1);
                addTableRow(table, "Description:", descriptionR1);

                doc.add(table);
                doc.add(new Paragraph("\n"));

                // Thank you note
                Paragraph footer = new Paragraph()
                        .add(new Text("Thank you for using our service!\n")
                                .setItalic()
                                .setFontSize(14))
                        .add(new Text("Contact: support@couriersystem.com | Phone: +1234567890")
                                .setFontSize(10))
                        .setTextAlignment(TextAlignment.CENTER);
                doc.add(footer);

                doc.close();

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Success");
                alert.setHeaderText(null);
                alert.setContentText("Invoice saved successfully at:\n" + file.getAbsolutePath());
                alert.showAndWait();

            } catch (Exception e) {
                e.printStackTrace();
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("Failed to save invoice: " + e.getMessage());
                alert.showAndWait();
            }
        }
    }

    private void addTableRow(com.itextpdf.layout.element.Table table, String label, String value) {
        table.addCell(new Paragraph(label)
                .setBold()
                .setFontColor(ColorConstants.DARK_GRAY));
        table.addCell(new Paragraph(value != null ? value : "N/A"));
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        text1.setText(track1 != null ? track1 : "N/A");
        text2.setText(nameR1 != null ? nameR1 : "N/A");
        text3.setText(numberR1 != null ? numberR1 : "N/A");
        text4.setText(zoneR1 != null ? zoneR1 : "N/A");
        text5.setText(adressR1 != null ? adressR1 : "N/A");
        text6.setText(weightR1 != null ? weightR1 : "N/A");
        text7.setText(dateR1 != null ? dateR1 : "N/A");
        text8.setText(priceR1 != null ? priceR1 : "N/A");
        text9.setText(descriptionR1 != null ? descriptionR1 : "N/A");
    }
}