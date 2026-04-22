package org.apache.pdfbox.pdmodel.graphics.form;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDFormXObject_setBBox_Test {

    @Test
    void setBBoxWithNullRemovesBBox() throws Exception {
        // Setup
        // The original line 'PDFormXObject instance = new PDFormXObject(null);'
        // caused a NullPointerException because the constructor expects a non-null PDStream object.
        // To fix this, we create a valid PDStream.
        PDDocument document = new PDDocument(); // Create a PDDocument
        PDStream stream = new PDStream(document); // Create a PDStream from the document
        PDFormXObject instance = new PDFormXObject(stream); // Use the valid PDStream
        PDRectangle initialBBox = new PDRectangle();
        instance.setBBox(initialBBox); // Set an initial bbox to ensure there's something to remove

        // Method calls
        instance.setBBox((PDRectangle) null);

        // Assertions
        PDRectangle resultBBox = instance.getBBox();
        Assertions.assertNull(resultBBox);
    }

    @Test
    void setBBoxWithNonNullSetsBBox() throws Exception {
        // Setup
        // The original line 'PDFormXObject instance = new PDFormXObject(null);'
        // caused a NullPointerException because the constructor expects a non-null PDStream object.
        // To fix this, we create a valid PDStream.
        PDDocument document = new PDDocument(); // Create a PDDocument
        PDStream stream = new PDStream(document); // Create a PDStream from the document
        PDFormXObject instance = new PDFormXObject(stream); // Use the valid PDStream
        PDRectangle expectedBBox = new PDRectangle();

        // Method calls
        instance.setBBox(expectedBBox);

        // Assertions
        PDRectangle actualBBox = instance.getBBox();
        Assertions.assertEquals(expectedBBox, actualBBox);
    }
}