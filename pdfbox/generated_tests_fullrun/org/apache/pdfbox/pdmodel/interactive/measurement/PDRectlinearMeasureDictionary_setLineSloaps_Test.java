package org.apache.pdfbox.pdmodel.interactive.measurement;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import java.lang.NullPointerException;

public class PDRectlinearMeasureDictionary_setLineSloaps_Test {

    // Assuming PDRectlinearMeasureDictionary and PDNumberFormatDictionary are available on the classpath
    // and their constructors/methods behave as expected for the test scenarios.

    @Test
    void setLineSloaps_emptyArray_noException() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] lineSloaps = new PDNumberFormatDictionary[0];
        Assertions.assertDoesNotThrow(() -> instance.setLineSloaps(lineSloaps));
    }

    @Test
    void setLineSloaps_arrayWithNullElements_noException() throws Exception {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] lineSloaps = new PDNumberFormatDictionary[] { null, null };
        Assertions.assertDoesNotThrow(() -> instance.setLineSloaps(lineSloaps));
    }

    @Test
    void setLineSloaps_nullArray_throwsNullPointerException() {
        PDRectlinearMeasureDictionary instance = new PDRectlinearMeasureDictionary();
        PDNumberFormatDictionary[] lineSloaps = null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.setLineSloaps(lineSloaps));
    }
}