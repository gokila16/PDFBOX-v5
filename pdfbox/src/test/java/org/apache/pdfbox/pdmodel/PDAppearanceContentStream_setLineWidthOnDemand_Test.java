package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDFormXObject;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.PDAppearanceContentStream;
import org.apache.pdfbox.pdmodel.PDDocument;

public class PDAppearanceContentStream_setLineWidthOnDemand_Test {

    @Test
    public void setLineWidthOnDemand_lineWidthNotOne_emitsCommand() throws IOException {
        // Setup:
        // The original COSStream() constructor is deprecated and implicitly creates a COSDocument.
        // For robust testing, it's better to explicitly associate the COSStream with a PDDocument.
        // This ensures the COSStream is properly managed within a document context,
        // which can prevent issues during test discovery or execution in some environments.
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream(document.getDocument());
        PDFormXObject formStream = new PDFormXObject(cosStream);
        PDAppearanceStream appearanceStream = new PDAppearanceStream(formStream);
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearanceStream);
        float lineWidth = 2.5f;

        // Method calls:
        instance.setLineWidthOnDemand(lineWidth);
        instance.close();

        // Assertions:
        byte[] contentBytes = appearanceStream.getCOSObject().getUnfilteredStream();
        String content = new String(contentBytes, StandardCharsets.US_ASCII);
        Assertions.assertEquals("2.5 W\n", content);
        document.close(); // Close the document to release resources
    }

    @Test
    public void setLineWidthOnDemand_lineWidthIsOne_noCommandEmitted() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream(document.getDocument());
        PDFormXObject formStream = new PDFormXObject(cosStream);
        PDAppearanceStream appearanceStream = new PDAppearanceStream(formStream);
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearanceStream);
        float lineWidth = 1.0f;

        // Method calls:
        instance.setLineWidthOnDemand(lineWidth);
        instance.close();

        // Assertions:
        byte[] contentBytes = appearanceStream.getCOSObject().getUnfilteredStream();
        String content = new String(contentBytes, StandardCharsets.US_ASCII);
        Assertions.assertTrue(content.isEmpty());
        document.close();
    }

    @Test
    public void setLineWidthOnDemand_lineWidthCloseToOne_noCommandEmitted() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream(document.getDocument());
        PDFormXObject formStream = new PDFormXObject(cosStream);
        PDAppearanceStream appearanceStream = new PDAppearanceStream(formStream);
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearanceStream);
        float lineWidth = 1.0f + 5e-7f; // This value is less than 1e-6 away from 1.0f

        // Method calls:
        instance.setLineWidthOnDemand(lineWidth);
        instance.close();

        // Assertions:
        byte[] contentBytes = appearanceStream.getCOSObject().getUnfilteredStream();
        String content = new String(contentBytes, StandardCharsets.US_ASCII);
        Assertions.assertTrue(content.isEmpty());
        document.close();
    }

    @Test
    public void setLineWidthOnDemand_lineWidthFarFromOne_emitsCommand() throws IOException {
        // Setup:
        PDDocument document = new PDDocument();
        COSStream cosStream = new COSStream(document.getDocument());
        PDFormXObject formStream = new PDFormXObject(cosStream);
        PDAppearanceStream appearanceStream = new PDAppearanceStream(formStream);
        PDAppearanceContentStream instance = new PDAppearanceContentStream(appearanceStream);
        float lineWidth = 1.0f + 2e-6f; // This value is more than 1e-6 away from 1.0f

        // Method calls:
        instance.setLineWidthOnDemand(lineWidth);
        instance.close();

        // Assertions:
        byte[] contentBytes = appearanceStream.getCOSObject().getUnfilteredStream();
        String content = new String(contentBytes, StandardCharsets.US_ASCII);
        Assertions.assertEquals(String.valueOf(lineWidth) + " W\n", content);
        document.close();
    }
}