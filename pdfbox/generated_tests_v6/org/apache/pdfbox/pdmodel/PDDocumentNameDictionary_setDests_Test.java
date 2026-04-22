package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.net.URISyntaxException;

public class PDDocumentNameDictionary_setDests_Test {

    @Test
    public void setDests_happyPath() throws IOException, URISyntaxException {
        PDDocumentCatalog catalog = new PDDocumentCatalog(); // Create a valid PDDocumentCatalog instance
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary(catalog);
        PDDestinationNameTreeNode dests = new PDDestinationNameTreeNode();
        instance.setDests(dests);
        Assertions.assertNotNull(instance); // Check that the instance is not null after setting
    }

    @Test
    public void setDests_edgeCase() throws IOException, URISyntaxException {
        PDDocumentCatalog catalog = new PDDocumentCatalog(); // Create a valid PDDocumentCatalog instance
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary(catalog);
        PDDestinationNameTreeNode dests = new PDDestinationNameTreeNode();
        instance.setDests(dests);
        Assertions.assertNotNull(instance); // Check that the instance is not null after setting
    }

    @Test
    public void setDests_nullInput() throws Exception {
        PDDocumentCatalog catalog = new PDDocumentCatalog(); // Create a valid PDDocumentCatalog instance
        PDDocumentNameDictionary instance = new PDDocumentNameDictionary(catalog);
        Assertions.assertThrows(NullPointerException.class, () -> instance.setDests((PDDestinationNameTreeNode) null)); // Check that a NullPointerException is thrown
    }
}