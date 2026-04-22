package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createHolderFormStream_Test {

    private PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
    private PDStream pdfStructure;

    @Test
    public void createHolderFormStream_happyPath() throws IOException {
        PDDocument template = new PDDocument();
        PDPage page = new PDPage();
        template.addPage(page);
        instance.createHolderFormStream(template);
        Assertions.assertNotNull(pdfStructure, "Holder form stream should not be null");
    }

    @Test
    public void createHolderFormStream_nullTemplate() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> instance.createHolderFormStream(null));
    }

    @Test
    public void createHolderFormStream_emptyDocument() throws IOException {
        PDDocument template = new PDDocument();
        instance.createHolderFormStream(template);
        Assertions.assertNotNull(pdfStructure, "Holder form stream should not be null");
    }
}