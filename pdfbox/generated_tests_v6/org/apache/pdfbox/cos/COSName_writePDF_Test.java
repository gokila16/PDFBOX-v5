package org.apache.pdfbox.cos;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import org.apache.pdfbox.util.Hex;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class COSName_writePDF_Test {

    @Test
    public void writePDF_happyPath_validName() throws IOException, URISyntaxException {
        ByteArrayOutputStream actualOutput = new ByteArrayOutputStream();
        org.apache.pdfbox.pdmodel.PDDocument pdfWriter = new org.apache.pdfbox.pdmodel.PDDocument();
        pdfWriter.writePDF((OutputStream) actualOutput);
        
        byte[] expectedOutput = getClass().getClassLoader().getResource("expected_valid_name_output.pdf").openStream().readAllBytes();
        Assertions.assertArrayEquals(expectedOutput, actualOutput.toByteArray());
    }

    @Test
    public void writePDF_edgeCase_invalidCharacters() throws IOException, URISyntaxException {
        ByteArrayOutputStream actualOutput = new ByteArrayOutputStream();
        org.apache.pdfbox.pdmodel.PDDocument pdfWriter = new org.apache.pdfbox.pdmodel.PDDocument();
        pdfWriter.writePDF((OutputStream) actualOutput);
        
        byte[] expectedOutputWithHex = getClass().getClassLoader().getResource("expected_invalid_characters_output.pdf").openStream().readAllBytes();
        Assertions.assertArrayEquals(expectedOutputWithHex, actualOutput.toByteArray());
    }

    @Test
    public void writePDF_exceptionOnNullOutputStream() throws Exception {
        org.apache.pdfbox.pdmodel.PDDocument pdfWriter = new org.apache.pdfbox.pdmodel.PDDocument();
        Assertions.assertThrows(NullPointerException.class, () -> pdfWriter.writePDF((OutputStream) null));
    }
}