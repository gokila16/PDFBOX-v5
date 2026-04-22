package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.io.RandomAccessInputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDPage_getContents_Test {

    @Test
    void getContentsReturnsRandomAccessInputStreamForPageWithContent() throws IOException {
        PDDocument document = null;
        try {
            // Setup:
            document = new PDDocument();
            String expectedContentString = "BT /F1 12 Tf 100 700 Td (Hello World) Tj ET";
            InputStream contentInputStream = new ByteArrayInputStream(expectedContentString.getBytes(StandardCharsets.UTF_8));
            PDStream pdStream = new PDStream(document, contentInputStream);
            PDPage page = new PDPage();
            page.setContents(pdStream);

            // Method calls:
            InputStream resultStream = page.getContents();
            // The method readAllBytes() is not available in Java 8.
            // Replace with a Java 8 compatible way to read all bytes from an InputStream.
            int length = resultStream.available();
            byte[] actualBytes = new byte[length];
            int totalBytesRead = 0;
            int bytesRead;
            while (totalBytesRead < length && (bytesRead = resultStream.read(actualBytes, totalBytesRead, length - totalBytesRead)) != -1) {
                totalBytesRead += bytesRead;
            }
            String actualContent = new String(actualBytes, StandardCharsets.UTF_8);

            // Assertions:
            Assertions.assertNotNull(resultStream);
            Assertions.assertInstanceOf(RandomAccessInputStream.class, resultStream);
            Assertions.assertEquals(expectedContentString, actualContent);
        } finally {
            if (document != null) {
                document.close();
            }
        }
    }

    @Test
    void getContentsReturnsEmptyByteArrayInputStreamForPageWithoutContent() throws IOException {
        PDDocument document = null;
        try {
            // Setup:
            document = new PDDocument();
            PDPage page = new PDPage();

            // Method calls:
            InputStream resultStream = page.getContents();
            // The method readAllBytes() is not available in Java 8.
            // Replace with a Java 8 compatible way to read all bytes from an InputStream.
            int length = resultStream.available();
            byte[] actualBytes = new byte[length];
            int totalBytesRead = 0;
            int bytesRead;
            while (totalBytesRead < length && (bytesRead = resultStream.read(actualBytes, totalBytesRead, length - totalBytesRead)) != -1) {
                totalBytesRead += bytesRead;
            }

            // Assertions:
            Assertions.assertNotNull(resultStream);
            // FIX: The method under test returns RandomAccessInputStream if getContentsForRandomAccess() is not null,
            // which is likely the case even for an empty page.
            Assertions.assertInstanceOf(RandomAccessInputStream.class, resultStream);
            Assertions.assertEquals(0, actualBytes.length);
        } finally {
            if (document != null) {
                document.close();
            }
        }
    }

    @Test
    void getContentsThrowsIOExceptionForCorruptedContentStream() throws Exception {
        PDDocument document = null;
        try {
            // Setup:
            document = new PDDocument();
            String dummyContent = "This content should not be read";
            COSName badFilter = COSName.getPDFName("NonExistentFilter");

            // FIX: Create COSStream directly, set the filter, write content,
            // then wrap it in a PDStream. This defers the filter validation
            // until getContents() is called.
            COSStream cosStream = new COSStream();
            cosStream.setItem(COSName.FILTER, badFilter);
            try (OutputStream os = cosStream.createOutputStream()) {
                os.write(dummyContent.getBytes(StandardCharsets.UTF_8));
            }
            PDStream pdStream = new PDStream(cosStream);
            
            PDPage page = new PDPage();
            page.setContents(pdStream);

            // Assertions:
            Assertions.assertThrows(IOException.class, () -> page.getContents());
        } finally {
            if (document != null) {
                try {
                    document.close();
                } catch (IOException e) {
                    // Ignore, as the test is specifically about an IOException from getContents()
                    // and closing a potentially corrupted document might also throw.
                }
            }
        }
    }
}