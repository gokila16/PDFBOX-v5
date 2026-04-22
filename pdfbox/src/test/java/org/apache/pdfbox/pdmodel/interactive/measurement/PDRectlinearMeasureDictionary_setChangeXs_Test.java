package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDRectlinearMeasureDictionary_setChangeXs_Test {

    @Test
    void setChangeXs_emptyArraySetsEmptyCOSArray() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeXs = new PDNumberFormatDictionary[0];

        // Method calls:
        instance.setChangeXs(changeXs);
        COSDictionary resultDictionary = instance.getCOSObject();

        // Assertions:
        Object result = resultDictionary.getItem(COSName.X);
        assertNotNull(result);
        assertTrue(result instanceof COSArray);
        COSArray cosArray = (COSArray) result;
        // Assert that the array is empty by checking that accessing index 0 throws an IndexOutOfBoundsException
        assertThrows(IndexOutOfBoundsException.class, () -> cosArray.getObject(0));
    }

    @Test
    void setChangeXs_nonEmptyArraySetsPopulatedCOSArray() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary format1 = new PDNumberFormatDictionary(); // Assuming default constructor
        PDNumberFormatDictionary format2 = new PDNumberFormatDictionary(); // Assuming default constructor
        PDNumberFormatDictionary[] changeXs = new PDNumberFormatDictionary[]{format1, format2};

        // Method calls:
        instance.setChangeXs(changeXs);
        COSDictionary resultDictionary = instance.getCOSObject();

        // Assertions:
        Object result = resultDictionary.getItem(COSName.X);
        assertNotNull(result);
        assertTrue(result instanceof COSArray);
        COSArray cosArray = (COSArray) result;
        // Assert that there are exactly two elements
        assertNotNull(cosArray.getObject(0));
        assertNotNull(cosArray.getObject(1));
        // Assert no third element by checking that accessing index 2 throws an IndexOutOfBoundsException
        assertThrows(IndexOutOfBoundsException.class, () -> cosArray.getObject(2));
        
        // The original assertion 'assertSame(format1, cosArray.getObject(0))' failed because
        // COSArray.add(COSObjectable) stores the underlying COSDictionary, not the PDNumberFormatDictionary wrapper.
        // We need to assert that the retrieved object is a COSDictionary and has the expected type.
        Object obj0 = cosArray.getObject(0);
        assertTrue(obj0 instanceof COSDictionary);
        COSDictionary dict0 = (COSDictionary) obj0;
        assertEquals(COSName.NUMBER_FORMAT, dict0.getItem(COSName.TYPE));

        Object obj1 = cosArray.getObject(1);
        assertTrue(obj1 instanceof COSDictionary);
        COSDictionary dict1 = (COSDictionary) obj1;
        assertEquals(COSName.NUMBER_FORMAT, dict1.getItem(COSName.TYPE));
    }

    @Test
    void setChangeXs_nullArrayThrowsNullPointerException() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] changeXs = null;

        // Method calls:
        assertThrows(NullPointerException.class, () -> instance.setChangeXs(changeXs));
        // Assertions:
        // NullPointerException is thrown.
    }
}