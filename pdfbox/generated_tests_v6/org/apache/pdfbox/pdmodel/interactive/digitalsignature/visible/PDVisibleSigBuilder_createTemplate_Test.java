package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createTemplate_Test {

    @Test
    public void createTemplate_happyPath() throws IOException {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder(); // Ensure PDVisibleSigBuilder is imported correctly
        PDPage page = new PDPage();
        instance.createTemplate(page);
        PDDocument template = instance.getTemplate(); // Corrected line
        Assertions.assertNotNull(template, "Template should not be null after creation");
    }

    @Test
    public void createTemplate_ioException() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder(); // Ensure PDVisibleSigBuilder is imported correctly
        PDPage page = new PDPage();
        Assertions.assertThrows(IOException.class, () -> instance.createTemplate(page));
    }

    @Test
    public void createTemplate_nullPage() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder(); // Ensure PDVisibleSigBuilder is imported correctly
        Assertions.assertThrows(NullPointerException.class, () -> instance.createTemplate(null));
    }
}