package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDDocumentInformation_setTrapped_Test {

    private final PDDocumentInformation instance = new PDDocumentInformation();

    @Test
    public void setTrappedValidValueTest() throws Exception {
        instance.setTrapped("True");
    }

    @Test
    public void setTrappedInvalidValueTest() throws Exception {
        assertThrows(IllegalArgumentException.class, () -> instance.setTrapped("InvalidValue"));
    }

    @Test
    public void setTrappedNullValueTest() throws Exception {
        assertThrows(NullPointerException.class, () -> instance.setTrapped((String) null));
    }
}