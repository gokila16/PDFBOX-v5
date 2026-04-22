package org.apache.pdfbox.util;

import java.io.IOException;
import java.util.Calendar;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class DateConverter_toCalendar_0_Test { // Renamed class as per constraint 1

    @Test
    void toCalendarWithNullCOSString() throws Exception {
        COSString text = null;
        Calendar result = DateConverter.toCalendar(text);
        Assertions.assertNull(result);
    }

    @Test
    void toCalendarWithUnparseableCOSString() throws Exception {
        // The original line `COSString text = COSString.parseHex("test");` failed because "test" is not a valid hexadecimal string.
        // To fix this, we need to provide a valid hexadecimal string that, when parsed, results in a COSString
        // whose content (obtained via getString()) is unparseable by DateConverter.toCalendar.
        // "756E706172736561626C65" is the hexadecimal representation of "unparseable".
        COSString text = COSString.parseHex("756E706172736561626C65"); // Fixed line as per constraint 3
        Calendar result = DateConverter.toCalendar(text);
        Assertions.assertNull(result);
    }
}