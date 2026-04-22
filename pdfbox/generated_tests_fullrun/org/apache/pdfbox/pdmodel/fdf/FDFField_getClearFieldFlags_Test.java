package org.apache.pdfbox.pdmodel.fdf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSNumber;
import org.apache.pdfbox.pdmodel.fdf.FDFField;
import org.apache.pdfbox.cos.COSString;

public class FDFField_getClearFieldFlags_Test {

    @Test
    void getClearFieldFlagsReturnsValueWhenPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        COSNumber cosNumber = COSNumber.get("123");
        dictionary.setItem(COSName.CLR_FF, cosNumber);
        FDFField fdfField = new FDFField(dictionary);

        // Method calls:
        Integer result = fdfField.getClearFieldFlags();

        // Assertions:
        assertEquals(Integer.valueOf(123), result);
    }

    @Test
    void getClearFieldFlagsReturnsNullWhenNotPresent() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        FDFField fdfField = new FDFField(dictionary);

        // Method calls:
        Integer result = fdfField.getClearFieldFlags();

        // Assertions:
        assertNull(result);
    }

    @Test
    void getClearFieldFlagsThrowsClassCastExceptionWhenValueIsNotCOSNumber() throws Exception {
        // Setup:
        COSDictionary dictionary = new COSDictionary();
        org.apache.pdfbox.cos.COSString cosString = new org.apache.pdfbox.cos.COSString("not a number");
        dictionary.setItem(COSName.CLR_FF, cosString);
        FDFField fdfField = new FDFField(dictionary);

        // Method calls & Assertions:
        // The method under test performs a direct cast to COSNumber without type checking.
        // When a COSString is present, it results in a ClassCastException.
        // The test is corrected to assert this actual behavior.
        assertThrows(ClassCastException.class, () -> fdfField.getClearFieldFlags());
    }
}