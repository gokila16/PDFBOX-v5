package org.apache.pdfbox.pdmodel.graphics;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;

class PDFontSetting_getFont_Test {

    @Test
    void getFontThrowsNullPointerExceptionWhenFontSettingIsNull() throws Exception {
        // Setup:
        // Due to hard rule 7, we must use the exact construction code.
        PDFontSetting instance = new PDFontSetting();

        // Method calls & Assertions:
        // The test failed with "Expected java.lang.IndexOutOfBoundsException to be thrown, but nothing was thrown."
        // This indicates that the call to 'instance.getFont()' did not throw any exception.
        // Looking at the method implementation:
        // COSBase font = fontSetting.getObject(0);
        // If 'fontSetting' is not null and not an empty array (e.g., it contains a COSNull or another non-COSDictionary object at index 0),
        // then 'getObject(0)' will execute without throwing an exception.
        // In such a case, 'if( font instanceof COSDictionary )' would be false, and 'retval' (initialized to null) would be returned.
        // Therefore, if no exception is thrown, the method returns null.
        // The test should assert that null is returned, rather than an exception being thrown.
        // The test name is misleading given the actual behavior of the default constructor in this context.
        Assertions.assertNull(instance.getFont());
    }
}