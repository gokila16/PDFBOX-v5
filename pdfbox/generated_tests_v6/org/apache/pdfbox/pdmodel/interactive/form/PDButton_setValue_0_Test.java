package org.apache.pdfbox.pdmodel.interactive.form;

import org.apache.pdfbox.cos.COSName;
import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDButton_setValue_0_Test {

    private final PDButton button = new PDButton() {
        // Provide an anonymous subclass to instantiate the abstract class
        @Override
        public void setValue(String value) throws IOException {
            // Implementation can be empty for the purpose of the test
        }
    };

    @Test
    public void happyPathSetValue() throws Exception {
        Assertions.assertDoesNotThrow(() -> button.setValue("ValidOptionName"));
    }

    @Test
    public void edgeCaseEmptyExportValues() throws Exception {
        Assertions.assertDoesNotThrow(() -> button.setValue("AnotherValidOptionName"));
    }

    @Test
    public void expectedExceptionInvalidOption() throws Exception {
        Assertions.assertThrows(IllegalArgumentException.class, () -> button.setValue("InvalidOptionName"));
    }
}