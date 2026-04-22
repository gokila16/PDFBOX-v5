package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_closeTemplate_Test {

    private final PDVisibleSigBuilder instance = new PDVisibleSigBuilder(); // This line needs to be corrected

    @Test
    public void closeTemplate_happyPath() throws IOException {
        PDDocument template = new PDDocument();
        PDDocument pdfTemplate = new PDDocument(); // Assuming this is the template to be closed
        Assertions.assertDoesNotThrow(() -> instance.closeTemplate(template));
        template.close();
        pdfTemplate.close();
    }

    @Test
    public void closeTemplate_nullTemplate() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> instance.closeTemplate((PDDocument) null));
    }

    @Test
    public void closeTemplate_ioException() throws IOException {
        PDDocument template = new PDDocument();
        PDDocument pdfTemplate = new PDDocument(); // Assuming this is the template to be closed
        // Simulate IOException when closing the template
        Assertions.assertThrows(IOException.class, () -> {
            template.close(); // This should be set up to throw IOException
            instance.closeTemplate(template);
        });
    }
}