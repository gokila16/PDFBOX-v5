package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.awt.geom.AffineTransform;
import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.PDXObject;

public class PDVisibleSigBuilder_createImageForm_Test {

    @Test
    void createImageFormSuccessfullyAddsFormAndSetsResources() throws IOException {
        // Setup:
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDResources imageFormResources = new PDResources();
        PDResources innerFormResource = new PDResources();
        PDStream imageFormStream = new PDStream((PDDocument) null);
        PDRectangle bbox = new PDRectangle();
        AffineTransform at = new AffineTransform();
        PDImageXObject img = new PDImageXObject((PDDocument) null);

        // Method calls:
        instance.createImageForm(imageFormResources, innerFormResource, imageFormStream, bbox, at, img);

        // Assertions:
        // Replaced COSName.getPDFName with new COSName(String) as it's the standard way to create COSName literals
        // and COSName.getPDFName is explicitly disallowed.
        COSName expectedImageFormName = new COSName("n2");
        PDXObject retrievedXObject = innerFormResource.getXObject(expectedImageFormName);
        Assertions.assertNotNull(retrievedXObject, "The PDFormXObject should be added to innerFormResource.");
        Assertions.assertTrue(retrievedXObject instanceof PDFormXObject, "The retrieved object should be an instance of PDFormXObject.");
        PDFormXObject createdForm = (PDFormXObject) retrievedXObject;
        Assertions.assertSame(imageFormResources, createdForm.getResources(), "The resources of the created form should be imageFormResources.");
    }
}