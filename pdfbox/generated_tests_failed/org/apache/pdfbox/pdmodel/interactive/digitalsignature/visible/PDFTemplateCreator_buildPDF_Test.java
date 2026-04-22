package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.awt.geom.AffineTransform;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSignDesigner;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFTemplateCreator_buildPDF_Test {

    @Test
    void buildPDFThrowsNullPointerExceptionWhenPdfBuilderIsNull() throws Exception {
        PDFTemplateCreator instance = new PDFTemplateCreator((PDFTemplateBuilder) null);
        // Fix: Provide a valid image stream to the PDVisibleSignDesigner constructor to avoid NullPointerException
        InputStream imageStream = PDFTemplateCreator_buildPDF_Test.class.getResourceAsStream("/org/apache/pdfbox/pdmodel/graphics/image/png.png");
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner(imageStream);
        Assertions.assertThrows(NullPointerException.class, () -> instance.buildPDF(properties));
    }

    @Test
    void buildPDFSuccessfullyCreatesPdfWithValidProperties() throws IOException {
        // Assuming PDVisibleSigBuilder is a concrete implementation of PDFTemplateBuilder as per real usage example
        PDVisibleSigBuilder builder = new PDVisibleSigBuilder();
        PDFTemplateCreator instance = new PDFTemplateCreator(builder);
        // Fix: Provide a valid image stream to the PDVisibleSignDesigner constructor to avoid NullPointerException
        InputStream imageStream = PDFTemplateCreator_buildPDF_Test.class.getResourceAsStream("/org/apache/pdfbox/pdmodel/graphics/image/png.png");
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner(imageStream);
        properties.signatureImage("org/apache/pdfbox/pdmodel/graphics/image/png.png");
        properties.coordinates(10.0f, 10.0f);
        properties.width(100.0f);
        properties.height(50.0f);
        properties.signatureFieldName("TestSignature");

        InputStream resultInputStream = instance.buildPDF(properties);

        Assertions.assertNotNull(resultInputStream);
        Assertions.assertTrue(resultInputStream.available() > 0);
        resultInputStream.close(); // Close the stream after use
    }

    @Test
    void buildPDFThrowsIOExceptionWithInvalidFormatterRectangleParameters() throws Exception {
        // Assuming PDVisibleSigBuilder is a concrete implementation of PDFTemplateBuilder
        PDVisibleSigBuilder builder = new PDVisibleSigBuilder();
        PDFTemplateCreator instance = new PDFTemplateCreator(builder);
        // Fix: Provide a valid image stream to the PDVisibleSignDesigner constructor to avoid NullPointerException
        InputStream imageStream = PDFTemplateCreator_buildPDF_Test.class.getResourceAsStream("/org/apache/pdfbox/pdmodel/graphics/image/png.png");
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner(imageStream);
        properties.formatterRectangleParameters(new int[]{}); // An empty array is likely an invalid parameter for rectangle creation
        properties.coordinates(10.0f, 10.0f);
        properties.width(100.0f);
        properties.height(50.0f);
        properties.signatureImage("org/apache/pdfbox/pdmodel/graphics/image/png.png"); // Provide a valid image to ensure this part doesn't fail first

        Assertions.assertThrows(IOException.class, () -> instance.buildPDF(properties));
    }
}