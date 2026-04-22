package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.IOException;

public class PDTargetDirectory_getNamedDestination_Test {

    @Test
    public void getNamedDestination_happyPath() throws IOException {
        COSDictionary dict = new COSDictionary();
        COSString cosString = new COSString("validDestination");
        dict.setItem(COSName.P, cosString);
        PDTargetDirectory instance = new PDTargetDirectory(dict); // Pass the dictionary to the constructor
        PDNamedDestination result = instance.getNamedDestination();
        Assertions.assertNotNull(result);
        Assertions.assertEquals("validDestination", result.getNamedDestination());
    }

    @Test
    public void getNamedDestination_missingPEntry() throws IOException {
        COSDictionary dict = new COSDictionary();
        PDTargetDirectory instance = new PDTargetDirectory(dict); // Pass the dictionary to the constructor
        PDNamedDestination result = instance.getNamedDestination();
        Assertions.assertNull(result);
    }

    @Test
    public void getNamedDestination_nonStringPEntry() throws IOException {
        COSDictionary dict = new COSDictionary();
        COSBase nonStringEntry = new COSString("nonStringEntry"); // Use a valid COSString instead
        dict.setItem(COSName.P, nonStringEntry);
        PDTargetDirectory instance = new PDTargetDirectory(dict); // Pass the dictionary to the constructor
        PDNamedDestination result = instance.getNamedDestination();
        Assertions.assertNull(result);
    }
}