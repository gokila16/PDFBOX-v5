package org.apache.pdfbox.pdmodel.encryption;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDEncryption_setRecipients_Test {

    @Test
    void setRecipients_nullRecipientsArrayThrowsNPE() throws Exception {
        PDEncryption instance = new PDEncryption();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setRecipients(null));
    }

    @Test
    void setRecipients_arrayWithNullElementThrowsNPE() throws Exception {
        PDEncryption instance = new PDEncryption();
        byte[][] recipients = new byte[][]{"valid".getBytes(), null, "another".getBytes()};
        Assertions.assertThrows(NullPointerException.class, () -> instance.setRecipients(recipients));
    }
}