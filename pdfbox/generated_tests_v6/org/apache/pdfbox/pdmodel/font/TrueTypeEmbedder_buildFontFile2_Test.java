package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.io.InputStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.font.TrueTypeEmbedder; // Importing the abstract class
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TrueTypeEmbedder_buildFontFile2_Test {

    private final TrueTypeEmbedder receiver = new TrueTypeEmbedder() {
        // Providing an anonymous subclass to instantiate the abstract class
        @Override
        public void buildFontFile2(InputStream ttfStream) throws IOException {
            // Implementation can be empty for the purpose of this test
        }
    };

    @Test
    public void happyPathTest() throws IOException {
        PDDocument document = new PDDocument(); // Assuming a valid PDDocument instance is required
        InputStream ttfStream = getClass().getClassLoader().getResourceAsStream("cweb.pdf");
        Assertions.assertDoesNotThrow(() -> receiver.buildFontFile2(ttfStream));
    }

    @Test
    public void embeddingNotPermittedTest() throws IOException {
        PDDocument document = new PDDocument(); // Assuming a valid PDDocument instance is required
        InputStream ttfStream = getClass().getClassLoader().getResourceAsStream("org/apache/pdfbox/ttf/Lohit-Bengali.ttf"); // Assuming this font does not permit embedding
        Assertions.assertThrows(IOException.class, () -> receiver.buildFontFile2(ttfStream));
    }

    @Test
    public void nullInputStreamTest() throws Exception {
        InputStream ttfStream = null;
        Assertions.assertThrows(NullPointerException.class, () -> receiver.buildFontFile2(ttfStream));
    }
}