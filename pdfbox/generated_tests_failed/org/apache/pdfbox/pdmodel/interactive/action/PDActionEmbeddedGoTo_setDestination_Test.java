package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import java.util.List;
import java.util.Arrays; // Added import for Arrays
import java.io.IOException; // Added import for IOException
import java.lang.IllegalArgumentException;

public class PDActionEmbeddedGoTo_setDestination_Test {

    @Test
    void setDestinationWithNonPageDestination() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        // Using COSName.XYZ to create a valid PDNamedDestination via PDDestination.create
        // to ensure the destination is not null when retrieved from the dictionary.
        PDDestination d = PDDestination.create(COSName.XYZ);
        COSDictionary cosDictionary = instance.getCOSObject();

        // Method calls:
        instance.setDestination(d);

        // Assertions:
        Assertions.assertNotNull(cosDictionary.getItem(COSName.D));
        // This assertion relies on PDDestination.create being able to reconstruct the original PDDestination
        // and that assertSame will pass for the specific PDFBox implementation.
        Assertions.assertSame(d, PDDestination.create(cosDictionary.getItem(COSName.D)));
    }

    @Test
    void setDestinationWithPageDestinationAndEmptyArray() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        // The original emptyArray caused an IOException because it's not a valid destination format.
        // Create a valid PDPageDestination array (e.g., [0 /XYZ 0 0 0]) to fix the IOException.
        COSArray validPageArray = new COSArray();
        validPageArray.add((COSInteger) COSArray.ofCOSIntegers(Arrays.asList(0)).getObject(0)); // Page number
        validPageArray.add(COSName.XYZ); // Destination type
        validPageArray.add((COSInteger) COSArray.ofCOSIntegers(Arrays.asList(0)).getObject(0)); // Left
        validPageArray.add((COSInteger) COSArray.ofCOSIntegers(Arrays.asList(0)).getObject(0)); // Top
        validPageArray.add((COSInteger) COSArray.ofCOSIntegers(Arrays.asList(0)).getObject(0)); // Zoom
        PDDestination d = PDDestination.create(validPageArray); // Fixed line 42
        COSDictionary cosDictionary = instance.getCOSObject();

        // Method calls:
        instance.setDestination(d);

        // Assertions:
        Assertions.assertNotNull(cosDictionary.getItem(COSName.D));
        // This assertion relies on PDDestination.create being able to reconstruct the original PDDestination
        // and that assertSame will pass for the specific PDFBox implementation.
        Assertions.assertSame(d, PDDestination.create(cosDictionary.getItem(COSName.D)));
    }

    @Test
    void setDestinationWithPageDestinationAndNonIntegerPage() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        // COSName is not COSInteger.
        COSArray arrayWithNonInteger = COSArray.ofCOSNames(Arrays.asList("PageName"));
        // The original PDDestination.create(arrayWithNonInteger) caused an IOException.
        // Create PDPageDestination directly to allow setDestination to be called and throw IllegalArgumentException.
        PDDestination d = new PDPageDestination(arrayWithNonInteger); // Fixed line 62

        // Method calls & Assertions:
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setDestination(d));
    }

    @Test
    void setDestinationWithPageDestinationAndIntegerPage() throws Exception {
        // Setup:
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        // COSInteger at index 0.
        COSArray arrayWithInteger = COSArray.ofCOSIntegers(Arrays.asList(10));
        // The original PDDestination.create(arrayWithInteger) caused an IOException.
        // Create PDPageDestination directly to allow setDestination to be called.
        PDDestination d = new PDPageDestination(arrayWithInteger); // Fixed line 75
        COSDictionary cosDictionary = instance.getCOSObject();

        // Method calls:
        instance.setDestination(d);

        // Assertions:
        Assertions.assertNotNull(cosDictionary.getItem(COSName.D));
        // This assertion relies on PDDestination.create being able to reconstruct the original PDDestination
        // and that assertSame will pass for the specific PDFBox implementation.
        Assertions.assertSame(d, PDDestination.create(cosDictionary.getItem(COSName.D)));
    }
}