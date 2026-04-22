package org.apache.pdfbox.pdmodel.fdf;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URL;

public class FDFDocument_save_0_Test {

    @Test
    public void happyPathSaveTest() throws URISyntaxException {
        FDFDocument instance = new FDFDocument();
        URL resource = getClass().getClassLoader().getResource("cweb.pdf");
        Assertions.assertNotNull(resource, "Resource not found");
        File fileName = new File(resource.toURI());
        Assertions.assertDoesNotThrow(() -> instance.save(fileName));
    }

    @Test
    public void emptyFileSaveTest() throws IOException {
        FDFDocument instance = new FDFDocument();
        File fileName = File.createTempFile("empty", ".pdf"); // Temporary empty file for testing
        Assertions.assertThrows(IOException.class, () -> instance.save(fileName));
    }

    @Test
    public void nullFileNameSaveTest() throws Exception {
        FDFDocument instance = new FDFDocument();
        File fileName = null; // Explicitly setting fileName to null
        Assertions.assertThrows(NullPointerException.class, () -> instance.save((File) null));
    }
}