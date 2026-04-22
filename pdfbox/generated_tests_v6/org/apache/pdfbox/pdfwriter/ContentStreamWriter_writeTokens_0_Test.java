package org.apache.pdfbox.pdfwriter;

import java.io.IOException;
import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ContentStreamWriter_writeTokens_0_Test {

    @Test
    void happyPathWriteTokensTest() throws IOException {
        OutputStream outputStream = new ByteArrayOutputStream();
        org.apache.pdfbox.pdfwriter.Writer writer = new org.apache.pdfbox.pdfwriter.Writer(outputStream); // Assuming Writer is the class containing writeTokens
        List<Object> tokens = List.of("Token1", "Token2", "Token3");
        writer.writeTokens(tokens.toArray());
        Assertions.assertEquals("Token1Token2Token3\n", outputStream.toString(StandardCharsets.US_ASCII));
    }

    @Test
    void emptyTokensTest() throws IOException {
        OutputStream outputStream = new ByteArrayOutputStream();
        org.apache.pdfbox.pdfwriter.Writer writer = new org.apache.pdfbox.pdfwriter.Writer(outputStream); // Assuming Writer is the class containing writeTokens
        writer.writeTokens();
        Assertions.assertEquals("\n", outputStream.toString(StandardCharsets.US_ASCII));
    }

    @Test
    void exceptionOnIOExceptionTest() throws Exception {
        OutputStream outputStream = new OutputStream() {
            @Override
            public void write(int b) throws IOException {
                throw new IOException("Forced IOException");
            }
        };
        org.apache.pdfbox.pdfwriter.Writer writer = new org.apache.pdfbox.pdfwriter.Writer(outputStream); // Assuming Writer is the class containing writeTokens
        List<Object> tokens = List.of("Token1");
        Assertions.assertThrows(IOException.class, () -> writer.writeTokens(tokens.toArray()));
    }
}