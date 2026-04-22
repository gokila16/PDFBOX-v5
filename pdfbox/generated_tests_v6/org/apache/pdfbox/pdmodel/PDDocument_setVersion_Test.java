package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDDocument_setVersion_Test {

    @Test
    public void setVersion_happyPath() throws Exception {
        PDDocument document = new PDDocument();
        document.setVersion(1.4f);
        document.setVersion(1.5f);
        assertEquals(1.5f, document.getVersion());
    }

    @Test
    public void setVersion_downgradeNotAllowed() throws Exception {
        PDDocument document = new PDDocument();
        document.setVersion(1.5f);
        document.setVersion(1.4f);
        assertEquals(1.5f, document.getVersion());
    }

    @Test
    public void setVersion_sameVersion() throws Exception {
        PDDocument document = new PDDocument();
        document.setVersion(1.4f);
        document.setVersion(1.4f);
        assertEquals(1.4f, document.getVersion());
    }
}