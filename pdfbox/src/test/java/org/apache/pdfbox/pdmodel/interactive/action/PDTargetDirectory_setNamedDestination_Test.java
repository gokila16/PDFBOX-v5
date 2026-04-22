package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDTargetDirectory;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSString; // Added for instanceof check

public class PDTargetDirectory_setNamedDestination_Test {

    @Test
    public void setNamedDestination_nullDestRemovesEntry() throws Exception {
        // Setup:
        PDTargetDirectory instance = new PDTargetDirectory();
        PDNamedDestination initialDest = new PDNamedDestination();
        // Ensure 'P' is present initially by setting a non-null destination
        instance.setNamedDestination(initialDest); 

        // Method calls:
        instance.setNamedDestination((PDNamedDestination) null);

        // Assertions:
        COSDictionary dictionary = instance.getCOSObject();
        assertFalse(dictionary.containsKey(COSName.P));
    }

    @Test
    public void setNamedDestination_nonNullDestSetsEntry() throws Exception {
        // Setup:
        PDTargetDirectory instance = new PDTargetDirectory();
        PDNamedDestination dest = new PDNamedDestination();
        // Set a name for the destination
        dest.setNamedDestination("TestDestination");

        // Method calls:
        instance.setNamedDestination(dest);

        // Assertions:
        COSDictionary dictionary = instance.getCOSObject();
        assertTrue(dictionary.containsKey(COSName.P));
        COSBase storedItem = dictionary.getItem(COSName.P);
        assertNotNull(storedItem);
        // Assuming PDNamedDestination wraps a COSString for its name,
        // we can assert the type of the stored COSBase.
        assertTrue(storedItem instanceof COSString);
    }
}