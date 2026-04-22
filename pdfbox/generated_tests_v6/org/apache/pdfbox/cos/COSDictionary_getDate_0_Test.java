package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.Calendar;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.util.DateConverter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class COSDictionary_getDate_0_Test {

    @Test
    public void happyPathValidDate() throws IOException, URISyntaxException {
        COSString validDate = COSString.parseHex("20230315"); // Example hex representation of a valid date
        COSName key = new COSName("dateKey"); // Use the public static method to create instance of COSName
        // Mock the behavior of getDictionaryObject to return validDate when key is passed.
        // Assuming getDictionaryObject is implemented in the class being tested
        Calendar result = getDate(key);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2023, result.get(Calendar.YEAR));
        Assertions.assertEquals(3, result.get(Calendar.MONTH) + 1); // Months are 0-based
        Assertions.assertEquals(15, result.get(Calendar.DAY_OF_MONTH));
    }

    @Test
    public void edgeCaseInvalidDate() throws IOException, URISyntaxException {
        COSString invalidDate = COSString.parseHex("invalidHex"); // Example hex representation of an invalid date
        COSName key = new COSName("invalidDateKey"); // Use the public static method to create instance of COSName
        // Mock the behavior of getDictionaryObject to return invalidDate when key is passed.
        // Assuming getDictionaryObject is implemented in the class being tested
        Calendar result = getDate(key);
        Assertions.assertNull(result);
    }

    @Test
    public void expectedExceptionNullKey() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> getDate((COSName) null));
    }
}