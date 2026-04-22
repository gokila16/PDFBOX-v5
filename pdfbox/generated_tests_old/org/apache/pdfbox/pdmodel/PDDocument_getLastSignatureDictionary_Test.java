package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class PDDocument_getLastSignatureDictionary_Test {

    private PDDocument pdDocument;

    @BeforeEach
    void setUp() {
        pdDocument = new PDDocument() {
            private List<PDSignature> signatureDictionaries = new ArrayList<>();

            @Override
            public List<PDSignature> getSignatureDictionaries() {
                return signatureDictionaries;
            }

            public void addSignature(PDSignature signature) {
                signatureDictionaries.add(signature);
            }
        };
    }

    @Test
    void testGetLastSignatureDictionary_WithMultipleSignatures() throws IOException {
        PDSignature firstSignature = new PDSignature();
        PDSignature secondSignature = new PDSignature();
        
        pdDocument.addSignature(firstSignature);
        pdDocument.addSignature(secondSignature);

        PDSignature lastSignature = pdDocument.getLastSignatureDictionary();

        assertEquals(secondSignature, lastSignature, "The last signature should be the second one added.");
    }

    @Test
    void testGetLastSignatureDictionary_WithSingleSignature() throws IOException {
        PDSignature singleSignature = new PDSignature();
        
        pdDocument.addSignature(singleSignature);

        PDSignature lastSignature = pdDocument.getLastSignatureDictionary();

        assertEquals(singleSignature, lastSignature, "The last signature should be the only one added.");
    }

    @Test
    void testGetLastSignatureDictionary_WithNoSignatures() throws IOException {
        PDSignature lastSignature = pdDocument.getLastSignatureDictionary();

        assertNull(lastSignature, "When there are no signatures, the result should be null.");
    }
}