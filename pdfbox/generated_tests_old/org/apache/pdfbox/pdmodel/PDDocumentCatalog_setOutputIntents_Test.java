package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Mock class for PDOutputIntent
class PDOutputIntent {
    private String type;
    private String name;
    private String url;
    private COSArray array;

    public PDOutputIntent(String type, String name, String url, COSArray array) {
        this.type = type;
        this.name = name;
        this.url = url;
        this.array = array;
    }
}

class PDDocumentCatalog_setOutputIntents_Test {

    private PDDocumentCatalog documentCatalog;

    @BeforeEach
    void setUp() {
        // Create a PDDocument instance to pass to the PDDocumentCatalog constructor
        PDDocument document = new PDDocument();
        documentCatalog = new PDDocumentCatalog(document, new COSDictionary());
    }

    @Test
    void testSetOutputIntents_WithNonEmptyList_ShouldSetOutputIntents() {
        // Arrange
        PDOutputIntent outputIntent1 = new PDOutputIntent("application/pdf", "sRGB IEC61966-2.1", "http://www.color.org", new COSArray());
        PDOutputIntent outputIntent2 = new PDOutputIntent("application/pdf", "Adobe RGB (1998)", "http://www.color.org", new COSArray());
        List<PDOutputIntent> outputIntents = new ArrayList<>();
        outputIntents.add(outputIntent1);
        outputIntents.add(outputIntent2);

        // Act
        documentCatalog.setOutputIntents(outputIntents);

        // Assert
        COSArray outputIntentsArray = (COSArray) documentCatalog.getCOSObject().getDictionaryObject(COSName.OUTPUT_INTENTS);
        assertEquals(2, outputIntentsArray.size(), "The number of output intents should be 2.");
    }

    @Test
    void testSetOutputIntents_WithEmptyList_ShouldRemoveAllOutputIntents() {
        // Arrange
        PDOutputIntent outputIntent = new PDOutputIntent("application/pdf", "sRGB IEC61966-2.1", "http://www.color.org", new COSArray());
        documentCatalog.setOutputIntents(Collections.singletonList(outputIntent));

        // Act
        documentCatalog.setOutputIntents(Collections.emptyList());

        // Assert
        COSArray outputIntentsArray = (COSArray) documentCatalog.getCOSObject().getDictionaryObject(COSName.OUTPUT_INTENTS);
        assertEquals(0, outputIntentsArray.size(), "The number of output intents should be 0 after setting an empty list.");
    }
}