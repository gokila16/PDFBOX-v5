package org.apache.pdfbox.util.filetypedetector;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class FileTypeDetector_detectFileType_Test {

    @Test
    public void detectFileType_validPdfFile() throws IOException, URISyntaxException {
        BufferedInputStream inputStream = new BufferedInputStream(getClass().getClassLoader().getResourceAsStream("cweb.pdf"));
        FileType fileType = FileTypeDetector.detectFileType(inputStream);
        Assertions.assertNotNull(fileType);
    }

    @Test
    public void detectFileType_streamEndsUnexpectedly() throws IOException {
        BufferedInputStream inputStream = new BufferedInputStream(new ByteArrayInputStream(new byte[0])); // empty stream
        Assertions.assertThrows(IOException.class, () -> FileTypeDetector.detectFileType(inputStream));
    }

    @Test
    public void detectFileType_streamDoesNotSupportMark() throws IOException {
        InputStream inputStream = new InputStream() { 
            @Override
            public int read() throws IOException {
                return -1; // End of stream
            }
        };
        Assertions.assertThrows(IOException.class, () -> FileTypeDetector.detectFileType(new BufferedInputStream(inputStream)));
    }
}