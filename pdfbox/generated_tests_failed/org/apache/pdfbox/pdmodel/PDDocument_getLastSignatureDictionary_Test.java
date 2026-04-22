package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.pdmodel.PDPage; // Required to add a page to the document

public class PDDocument_getLastSignatureDictionary_Test {

    @Test
    public void getLastSignatureDictionary_nonEmptyList() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();
        // The error "Cannot sign an empty document" indicates that the PDDocument needs at least one page
        // before a signature can be added.
        document.addPage(new PDPage()); 
        PDSignature signature1 = new PDSignature();
        PDSignature signature2 = new PDSignature();
        document.addSignature(signature1);
        document.addSignature(signature2);

        // Method calls:
        PDSignature actualSignature = document.getLastSignatureDictionary();

        // Assertions:
        Assertions.assertSame(signature2, actualSignature);
    }

    @Test
    public void getLastSignatureDictionary_emptyList() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();

        // Method calls:
        PDSignature actualSignature = document.getLastSignatureDictionary();

        // Assertions:
        Assertions.assertNull(actualSignature);
    }

    @Test
    public void getLastSignatureDictionary_singleSignature() throws Exception {
        // Setup:
        PDDocument document = new PDDocument();
        // The error "Cannot sign an empty document" indicates that the PDDocument needs at least one page
        // before a signature can be added.
        document.addPage(new PDPage());
        PDSignature signature1 = new PDSignature();
        document.addSignature(signature1);

        // Method calls:
        PDSignature actualSignature = document.getLastSignatureDictionary();

        // Assertions:
        Assertions.assertSame(signature1, actualSignature);
    }
}