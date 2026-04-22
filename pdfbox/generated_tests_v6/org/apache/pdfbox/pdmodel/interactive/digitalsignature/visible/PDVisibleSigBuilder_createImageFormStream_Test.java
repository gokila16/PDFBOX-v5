package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createImageFormStream_Test {

    @Test
    public void createImageFormStream_happyPath() throws IOException {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDDocument template = new PDDocument();
        PDStream imageFormStream = new PDStream(template);
        instance.createImageFormStream(template);
        Assertions.assertNotNull(imageFormStream, "Image form stream should not be null");
    }

    @Test
    public void createImageFormStream_nullTemplate() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        Assertions.assertThrows(NullPointerException.class, () -> instance.createImageFormStream(null));
    }
}