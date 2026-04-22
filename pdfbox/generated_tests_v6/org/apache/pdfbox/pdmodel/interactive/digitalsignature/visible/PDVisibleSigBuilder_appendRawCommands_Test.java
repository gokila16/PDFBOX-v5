package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_appendRawCommands_Test {

    @Test
    public void appendRawCommands_happyPath() throws IOException, URISyntaxException {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        String commands = "test";
        File file = new File(getClass().getClassLoader().getResource("input/FC60_Times.pdf").toURI());
        OutputStream os = new java.io.FileOutputStream(file);
        instance.appendRawCommands(os, commands);
        os.close(); // Close the stream after use
        Assertions.assertTrue(file.length() > 0, "Output stream should contain the appended commands.");
    }

    @Test
    public void appendRawCommands_nullCommands() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        File file = new File(getClass().getClassLoader().getResource("input/FC60_Times.pdf").toURI());
        OutputStream os = new java.io.FileOutputStream(file);
        Assertions.assertThrows(NullPointerException.class, () -> instance.appendRawCommands(os, null));
        os.close(); // Close the stream after use
    }

    @Test
    public void appendRawCommands_emptyCommands() throws IOException, URISyntaxException {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        String commands = "";
        File file = new File(getClass().getClassLoader().getResource("input/FC60_Times.pdf").toURI());
        OutputStream os = new java.io.FileOutputStream(file);
        instance.appendRawCommands(os, commands);
        os.close(); // Close the stream after use
        Assertions.assertTrue(file.length() == 0, "Output stream should be empty when no commands are provided.");
    }
}