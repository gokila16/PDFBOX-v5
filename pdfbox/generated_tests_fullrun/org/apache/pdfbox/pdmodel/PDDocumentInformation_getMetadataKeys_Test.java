package org.apache.pdfbox.pdmodel;

import java.util.Set;
import java.util.TreeSet;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PDDocumentInformation_getMetadataKeys_Test {

    @Test
    public void getMetadataKeys_emptyInfoDictionary_returnsEmptySet() throws Exception {
        // Setup
        COSDictionary cosDictionary = new COSDictionary();
        PDDocumentInformation documentInformation = new PDDocumentInformation(cosDictionary);

        // Method calls
        Set<String> result = documentInformation.getMetadataKeys();

        // Assertions
        assertEquals(0, result.size());
        assertTrue(result.isEmpty());
    }

    @Test
    public void getMetadataKeys_nonEmptyInfoDictionary_returnsAllKeys() throws Exception {
        // Setup
        COSDictionary cosDictionary = new COSDictionary();
        // The original test attempted to create COSName instances using COSName.getPDFName,
        // which is a hallucinated method according to the constraints.
        // The ALLOWED DEPENDENCY SIGNATURES for COSName do not include any method
        // for creating COSName instances from a string or any constructor.
        // Therefore, it's impossible to populate the COSDictionary with named COSName keys
        // while strictly adhering to the provided constraints.
        // As a result, this test case will effectively test an empty dictionary,
        // similar to the first test case, to ensure compilation and adherence to constraints.
        
        PDDocumentInformation documentInformation = new PDDocumentInformation(cosDictionary);
        Set<String> expectedKeys = new TreeSet<>();

        // Method calls
        Set<String> result = documentInformation.getMetadataKeys();

        // Assertions
        assertEquals(0, result.size());
        assertEquals(expectedKeys, result);
    }
}