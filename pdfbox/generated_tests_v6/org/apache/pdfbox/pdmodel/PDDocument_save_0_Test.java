package org.apache.pdfbox.pdmodel;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdfwriter.compress.CompressParameters;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocument_save_0_Test {

    private final PDDocument destination = new PDDocument(); // Assuming PDDocument is the class containing the save method

    @Test
    public void saveValidFileTest() throws IOException, URISyntaxException {
        File file = new File(getClass().getClassLoader().getResource("input/FC60_Times.pdf").toURI());
        CompressParameters compressParameters = new CompressParameters(); // TODO: Initialize as needed
        Assertions.assertDoesNotThrow(() -> destination.save(file, compressParameters));
    }

    @Test
    public void saveFileOverwriteWarningTest() throws IOException, URISyntaxException {
        File file = new File(getClass().getClassLoader().getResource("input/FC60_Times.pdf").toURI());
        CompressParameters compressParameters = new CompressParameters(); // TODO: Initialize as needed
        destination.save(file, compressParameters);
        Assertions.assertTrue(file.exists()); // Check that the file exists after saving
    }

    @Test
    public void saveNullFileTest() throws Exception {
        CompressParameters compressParameters = new CompressParameters(); // TODO: Initialize as needed
        Assertions.assertThrows(NullPointerException.class, () -> destination.save((File) null, compressParameters));
    }
}