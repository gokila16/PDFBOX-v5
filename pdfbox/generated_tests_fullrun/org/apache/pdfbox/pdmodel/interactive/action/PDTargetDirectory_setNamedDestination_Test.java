package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;
import java.io.IOException;

public class PDTargetDirectory_setNamedDestination_Test {

    @Test
    void setNamedDestination_nullDestRemovesEntry() throws IOException {
        // Setup:
        PDTargetDirectory instance = new PDTargetDirectory();
        PDNamedDestination initialDest = new PDNamedDestination();
        initialDest.setNamedDestination("initialName");
        instance.setNamedDestination(initialDest); // Pre-populate the dictionary

        // Method calls:
        instance.setNamedDestination(null);

        // Assertions:
        COSBase dictBase = ((COSObjectable) instance).getCOSObject();
        COSDictionary dict = (COSDictionary) dictBase;
        Assertions.assertNull(dict.getItem(COSName.P));
    }

    @Test
    void setNamedDestination_nonNullDestSetsEntry() throws IOException {
        // Setup:
        PDTargetDirectory instance = new PDTargetDirectory();
        PDNamedDestination dest = new PDNamedDestination();
        dest.setNamedDestination("testDestination");

        // Method calls:
        instance.setNamedDestination(dest);

        // Assertions:
        COSBase dictBase = ((COSObjectable) instance).getCOSObject();
        COSDictionary dict = (COSDictionary) dictBase;
        COSBase retrievedItem = dict.getItem(COSName.P);
        Assertions.assertNotNull(retrievedItem);
        Assertions.assertEquals(dest.getNamedDestination(), ((COSString) retrievedItem).getString());
    }
}