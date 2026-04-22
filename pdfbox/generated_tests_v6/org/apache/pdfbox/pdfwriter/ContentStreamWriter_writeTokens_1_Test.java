package org.apache.pdfbox.pdfwriter;

import java.io.IOException;
import java.util.List;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ContentStreamWriter_writeTokens_1_Test {

    private final ContentStreamWriter writer = new ContentStreamWriter(new OutputStream() {
        @Override
        public void write(int b) throws IOException {
            // No-op for testing
        }
    });

    @Test
    public void writeTokens_happyPath() throws IOException {
        List<Object> tokens = List.of(new COSName("Token1"), new COSString("Token2"));
        Assertions.assertDoesNotThrow(() -> writer.writeTokens(tokens));
    }

    @Test
    public void writeTokens_emptyList() throws IOException {
        List<Object> tokens = List.of();
        Assertions.assertDoesNotThrow(() -> writer.writeTokens(tokens));
    }

    @Test
    public void writeTokens_nullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> writer.writeTokens((List<?>) null));
    }
}