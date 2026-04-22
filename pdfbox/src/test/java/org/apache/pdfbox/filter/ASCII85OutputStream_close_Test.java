package com.example.ascii85.test;

import com.example.ascii85.ASCII85OutputStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ASCII85OutputStreamTest {

    @Test
    void testEncodeMan() throws IOException {
        String input = "Man";
        String expectedOutput = "<~9jqo^~>"; 

        ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
        try (ASCII85OutputStream ascii85Out = new ASCII85OutputStream(byteOut)) {
            ascii85Out.write(input.getBytes(StandardCharsets.US_ASCII));
        }

        String actualOutput = byteOut.toString(StandardCharsets.US_ASCII);
        Assertions.assertEquals(expectedOutput, actualOutput);
    }

    @Test
    void testEncodeEmptyString() throws IOException {
        String input = "";
        String expectedOutput = "<~~>";

        ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
        try (ASCII85OutputStream ascii85Out = new ASCII85OutputStream(byteOut)) {
            ascii85Out.write(input.getBytes(StandardCharsets.US_ASCII));
        }

        String actualOutput = byteOut.toString(StandardCharsets.US_ASCII);
        Assertions.assertEquals(expectedOutput, actualOutput);
    }

    @Test
    void testEncodeHelloWorld() throws IOException {
        String input = "Hello, world!";
        String expectedOutput = "<~F)s.E+@;!+E,W5l?b~>";

        ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
        try (ASCII85OutputStream ascii85Out = new ASCII85OutputStream(byteOut)) {
            ascii85Out.write(input.getBytes(StandardCharsets.US_ASCII));
        }

        String actualOutput = byteOut.toString(StandardCharsets.US_ASCII);
        Assertions.assertEquals(expectedOutput, actualOutput);
    }

    @Test
    void testEncodeFourNullBytes() throws IOException {
        byte[] input = {0, 0, 0, 0};
        String expectedOutput = "<~!!!!!~>"; // Assuming no 'z' compression

        ByteArrayOutputStream byteOut = new ByteArrayOutputStream();
        try (ASCII85OutputStream ascii85Out = new ASCII85OutputStream(byteOut)) {
            ascii85Out.write(input);
        }

        String actualOutput = byteOut.toString(StandardCharsets.US_ASCII);
        Assertions.assertEquals(expectedOutput, actualOutput);
    }
}