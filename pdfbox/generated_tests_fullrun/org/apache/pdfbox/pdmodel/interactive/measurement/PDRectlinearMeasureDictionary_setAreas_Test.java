package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.lang.NullPointerException;
import java.lang.IndexOutOfBoundsException;
import org.apache.pdfbox.cos.COSBase;

public class PDRectlinearMeasureDictionary_setAreas_Test {

    @Test
    public void setAreas_nullArray_throwsNullPointerException() {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] areas = null;

        // Assertions:
        assertThrows(NullPointerException.class, () -> instance.setAreas(areas));
    }

    @Test
    public void setAreas_emptyArray_setsEmptyCOSArray() throws Exception {
        // Setup:
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] areas = new PDNumberFormatDictionary[0];

        // Method calls:
        instance.setAreas(areas);
        COSDictionary cosObject = instance.getCOSObject();
        COSBase item = cosObject.getItem(COSName.A);

        // Assertions:
        assertNotNull(item);
        assertTrue(item instanceof COSArray);
        COSArray cosArray = (COSArray) item;
        // For an empty array, accessing index 0 should throw IndexOutOfBoundsException.
        assertThrows(IndexOutOfBoundsException.class, () -> cosArray.getObject(0));
    }
}