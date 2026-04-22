package org.apache.pdfbox.pdmodel.fdf;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class FDFDocument_save_0_Test
{
    @Test
    void savesDocumentToFileSuccessfully(@TempDir Path tempDir) throws IOException
    {
        FDFDocument instance = new FDFDocument();
        File outputFile = tempDir.resolve("output.fdf").toFile();

        instance.save(outputFile);

        Assertions.assertTrue(outputFile.exists());
        Assertions.assertTrue(outputFile.length() > 0);
    }

    @Test
    void throwsIOExceptionWhenFileNameIsDirectory(@TempDir Path tempDir) throws IOException
    {
        FDFDocument instance = new FDFDocument();
        File directoryFile = tempDir.resolve("output_directory").toFile();
        Files.createDirectory(directoryFile.toPath());

        Assertions.assertThrows(IOException.class, () -> instance.save(directoryFile));
    }

    @Test
    void throwsNullPointerExceptionWhenFileNameIsNull()
    {
        FDFDocument instance = new FDFDocument();

        Assertions.assertThrows(NullPointerException.class, () -> instance.save((File) null));
    }
}