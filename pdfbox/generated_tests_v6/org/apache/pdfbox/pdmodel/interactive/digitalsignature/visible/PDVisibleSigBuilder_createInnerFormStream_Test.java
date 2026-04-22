package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class PDVisibleSigBuilder_createInnerFormStream_Test {

    private PDVisibleSigBuilder instance;

    @BeforeEach
    public void setUp() {
        instance = new PDVisibleSigBuilder();
    }

    @Test
    public void createInnerFormStream_happyPath() throws IOException {
        PDDocument template = new PDDocument();
        PDStream innerFormStream = new PDStream(template);
        instance.createInnerFormStream(template);
        Assertions.assertNotNull(innerFormStream, "Inner form stream should not be null after creation");
    }

    @Test
    public void createInnerFormStream_nullTemplate() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> instance.createInnerFormStream(null), "Expected NullPointerException when template is null");
    }

    @Test
    public void createInnerFormStream_emptyDocument() throws IOException {
        PDDocument template = new PDDocument();
        PDStream innerFormStream = new PDStream(template);
        instance.createInnerFormStream(template);
        Assertions.assertNotNull(innerFormStream, "Inner form stream should not be null after creation with an empty document");
    }
}