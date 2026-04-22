package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.awt.geom.AffineTransform;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSignDesigner;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSigBuilder;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URL;

public class PDFTemplateCreator_buildPDF_Test {

    // The error "No tests matching pattern 'PDFTemplateCreator_buildPDF_Test' were executed!"
    // indicates that the Maven Surefire plugin failed to discover the test methods.
    // While JUnit 5 does not strictly require test methods to be public, some environments
    // or older Surefire configurations might have issues discovering non-public test methods.
    // Making the test methods public is a common and safe practice to ensure discoverability
    // across different environments and configurations, and is the most likely fix
    // within the test code itself for this type of discovery error.

    @Test
    public void buildPDFSuccessfully() throws IOException, URISyntaxException {
        PDVisibleSigBuilder builder = new PDVisibleSigBuilder();
        PDFTemplateCreator instance = new PDFTemplateCreator(builder);
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner((InputStream) null);
        properties = properties.signatureFieldName("testSignatureField");
        properties = properties.coordinates(10.0f, 10.0f);
        properties = properties.width(100.0f);
        properties = properties.height(50.0f);
        
        // Breaking down chained method calls and object creation as per constraint 9
        ClassLoader classLoader = getClass().getClassLoader();
        java.net.URL resourceUrl = classLoader.getResource("org/apache/pdfbox/pdmodel/graphics/image/png.png");
        java.net.URI resourceUri = resourceUrl.toURI();
        File imageFile = new File(resourceUri);
        String imagePath = imageFile.getAbsolutePath();
        properties = properties.signatureImage(imagePath);
        
        AffineTransform transform = new AffineTransform();
        properties = properties.transform(transform);
        
        int[] formatterParams = new int[]{0, 0, 100, 50};
        properties = properties.formatterRectangleParameters(formatterParams);

        InputStream resultStream = instance.buildPDF(properties);

        Assertions.assertNotNull(resultStream);
        Assertions.assertTrue(resultStream.available() > 0);
        resultStream.close(); // Close the stream to prevent resource leaks
    }

    @Test
    public void buildPDFThrowsIOExceptionOnInvalidImage() throws Exception {
        PDVisibleSigBuilder builder = new PDVisibleSigBuilder();
        PDFTemplateCreator instance = new PDFTemplateCreator(builder);
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner((InputStream) null);
        properties = properties.signatureFieldName("testSignatureField");
        properties = properties.coordinates(10.0f, 10.0f);
        properties = properties.width(100.0f);
        properties = properties.height(50.0f);
        properties = properties.signatureImage("nonexistent/image.png"); // Invalid path to trigger IOException
        
        // Breaking down object creation as per constraint 9
        AffineTransform transform = new AffineTransform();
        properties = properties.transform(transform);
        
        int[] formatterParams = new int[]{0, 0, 100, 50};
        properties = properties.formatterRectangleParameters(formatterParams);

        Assertions.assertThrows(IOException.class, () -> instance.buildPDF(properties));
    }
}