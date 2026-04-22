package org.apache.pdfbox.pdmodel.interactive.action;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionGoTo;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;

public class PDActionGoTo_setDestination_Test {

    @Test
    public void setDestination_namedDestination_setsItem() throws Exception {
        // Setup:
        PDActionGoTo instance = new PDActionGoTo();
        // Use an existing COSName constant to create a named destination
        COSName namedDestCOSName = COSName.D;
        PDDestination d = PDDestination.create(namedDestCOSName); // This creates a PDNamedDestination internally
        COSDictionary cosObject = instance.getCOSObject();

        // Method calls:
        instance.setDestination(d);

        // Assertions:
        // The setDestination method stores the underlying COS object of 'd' into the COSDictionary.
        // For a PDDestination created from a COSName, its underlying object is that COSName.
        Assertions.assertSame(namedDestCOSName, cosObject.getCOSName(COSName.D));
    }

    @Test
    public void setDestination_pageDestinationEmptyArray_setsItem() throws Exception {
        // Setup:
        PDActionGoTo instance = new PDActionGoTo();
        COSArray cosArray = new COSArray();
        PDDestination d = PDDestination.create(cosArray); // This creates a PDPageDestination
        COSDictionary cosObject = instance.getCOSObject();

        // Method calls:
        instance.setDestination(d);

        // Assertions:
        // The setDestination method stores the underlying COS object of 'd' into the COSDictionary.
        // For a PDDestination created from a COSArray, its underlying object is that COSArray.
        Assertions.assertSame(cosArray, cosObject.getCOSArray(COSName.D));
    }

    @Test
    public void setDestination_pageDestinationFirstElementIsDictionary_setsItem() throws Exception {
        // Setup:
        PDActionGoTo instance = new PDActionGoTo();
        COSArray cosArray = new COSArray();
        COSDictionary pageDict = new COSDictionary();
        cosArray.add(pageDict);
        PDDestination d = PDDestination.create(cosArray); // This creates a PDPageDestination
        COSDictionary cosObject = instance.getCOSObject();

        // Method calls:
        instance.setDestination(d);

        // Assertions:
        // The setDestination method stores the underlying COS object of 'd' into the COSDictionary.
        // For a PDDestination created from a COSArray, its underlying object is that COSArray.
        Assertions.assertSame(cosArray, cosObject.getCOSArray(COSName.D));
    }

    @Test
    public void setDestination_pageDestinationFirstElementNotDictionary_throwsIllegalArgumentException() {
        // Setup:
        PDActionGoTo instance = new PDActionGoTo();
        COSArray cosArray = new COSArray();
        COSName nonDict = COSName.D; // COSName is not a COSDictionary
        cosArray.add(nonDict);
        PDDestination d = PDDestination.create(cosArray);

        // Method calls:
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setDestination(d));

        // Assertions:
        Assertions.assertEquals("Destination of a GoTo action must be a page dictionary object", exception.getMessage());
    }
}