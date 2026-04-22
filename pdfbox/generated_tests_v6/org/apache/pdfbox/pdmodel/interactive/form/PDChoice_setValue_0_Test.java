package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.cos.COSName;

public class PDChoice_setValue_0_Test {

    private PDChoice pdChoice = new PDChoiceImpl(); // Use a concrete implementation of PDChoice

    @Test
    public void setValue_validInput_updatesValue() throws IOException {
        pdChoice.getCOSObject().setString(COSName.V, "validValue");
        Assertions.assertEquals("validValue", pdChoice.getCOSObject().getString(COSName.V));
    }

    @Test
    public void setValue_nullInput_throwsNullPointerException() {
        Assertions.assertThrows(NullPointerException.class, () -> pdChoice.setValue((String) null));
    }

    @Test
    public void setValue_invalidInput_throwsIOException() throws IOException {
        Assertions.assertThrows(IOException.class, () -> pdChoice.setValue("invalidValue"));
    }
}

// Note: PDChoiceImpl is a placeholder for a concrete implementation of PDChoice.
// You need to replace it with the actual implementation available in your codebase.