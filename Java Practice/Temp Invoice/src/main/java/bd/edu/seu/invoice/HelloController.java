package bd.edu.seu.invoice;

import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.File;

public class HelloController {

    @FXML
    private TextField customerNameField;

    @FXML
    private TextField invoiceDateField;

    @FXML
    private TextField itemDescField;

    @FXML
    private TextField itemPriceField;

    @FXML
    private Label statusLabel;

    @FXML
    protected void onGeneratePDFClick() {
        String customerName = customerNameField.getText();
        String invoiceDate = invoiceDateField.getText();
        String itemDesc = itemDescField.getText();
        String itemPrice = itemPriceField.getText();

        if (customerName.isEmpty() || invoiceDate.isEmpty() || itemDesc.isEmpty() || itemPrice.isEmpty()) {
            statusLabel.setText("Please fill in all fields!");
            statusLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        try {
            double price = Double.parseDouble(itemPrice);

            // Sample values (in real app, take from input)
            String trackingNumber = "TRK123456789";
            String number = "017XXXXXXXX";
            String pickupZone = "Dhaka";
            String address = "123/A, Some Street, Some City";
            String weight = "1.2 kg";

            String outputPath = System.getProperty("user.home") + File.separator + "invoice.pdf";
            PdfWriter writer = new PdfWriter(outputPath);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document doc = new Document(pdfDoc);

            // Title
            Object TextAlignment = null;
            Paragraph title = new Paragraph("INVOICE")
                    .setBold()
                    .setFontSize(24).add("");
            doc.add(title);

            doc.add(new Paragraph("\n"));

            // Customer and Order Info
            doc.add(new Paragraph("Tracking Number: " + trackingNumber));
            doc.add(new Paragraph("Customer Name: " + customerName));
            doc.add(new Paragraph("Phone Number: " + number));
            doc.add(new Paragraph("Pickup Zone: " + pickupZone));
            doc.add(new Paragraph("Delivery Address: " + address));
            doc.add(new Paragraph("Weight: " + weight));
            doc.add(new Paragraph("Invoice Date: " + invoiceDate));
            doc.add(new Paragraph("Item Description: " + itemDesc));
            doc.add(new Paragraph(String.format("Item Price: $%.2f", price)));

            doc.add(new Paragraph("\n"));

            // Footer / Thank You Message
            Paragraph thankYou = new Paragraph("Thank you for using our service!").setItalic().setFontSize(12).add("");
            doc.add(thankYou);
            doc.close();

            statusLabel.setText("PDF generated successfully at: " + outputPath);
            statusLabel.setStyle("-fx-text-fill: green;");
        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid price format!");
            statusLabel.setStyle("-fx-text-fill: red;");
        } catch (Exception e) {
            statusLabel.setText("Error generating PDF: " + e.getMessage());
            statusLabel.setStyle("-fx-text-fill: red;");
            e.printStackTrace();
        }
    }
}
