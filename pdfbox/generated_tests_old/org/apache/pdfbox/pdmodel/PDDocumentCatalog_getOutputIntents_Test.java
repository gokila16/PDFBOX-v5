package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDOutputIntent {
    // Mock implementation for the purpose of this test
    public PDOutputIntent(COSDictionary dictionary) {
        // Initialize with the dictionary
    }
}

class PDDocumentCatalog {
    private COSArray root;

    public PDDocumentCatalog(COSArray root) {
        this.root = root;
    }

    public List<PDOutputIntent> getOutputIntents() {
        List<PDOutputIntent> retval = new ArrayList<>();
        COSArray array = root.getCOSArray(COSName.OUTPUT_INTENTS);
        if (array != null) {
            for (COSBase cosBase : array) {
                if (cosBase instanceof COSObject) {
                    cosBase = ((COSObject) cosBase).getObject();
                }
                PDOutputIntent oi = new PDOutputIntent((COSDictionary) cosBase);
                retval.add(oi);
            }
        }
        return retval;
    }
}

public class PDDocumentCatalog_getOutputIntents_Test {

    @Test
    public void testGetOutputIntents_WithValidOutputIntents() {
        // Arrange
        COSArray outputIntentsArray = new COSArray();
        COSDictionary intent1 = new COSDictionary();
        COSDictionary intent2 = new COSDictionary();
        outputIntentsArray.add(new COSObject(intent1));
        outputIntentsArray.add(new COSObject(intent2));

        PDDocumentCatalog documentCatalog = new PDDocumentCatalog(outputIntentsArray);

        // Act
        List<PDOutputIntent> outputIntents = documentCatalog.getOutputIntents();

        // Assert
        assertNotNull(outputIntents, "Output intents list should not be null");
        assertEquals(2, outputIntents.size(), "Output intents list should contain 2 intents");
    }

    @Test
    public void testGetOutputIntents_WithNoOutputIntents() {
        // Arrange
        COSArray emptyArray = new COSArray();
        PDDocumentCatalog documentCatalog = new PDDocumentCatalog(emptyArray);

        // Act
        List<PDOutputIntent> outputIntents = documentCatalog.getOutputIntents();

        // Assert
        assertNotNull(outputIntents, "Output intents list should not be null");
        assertEquals(0, outputIntents.size(), "Output intents list should be empty");
    }
}