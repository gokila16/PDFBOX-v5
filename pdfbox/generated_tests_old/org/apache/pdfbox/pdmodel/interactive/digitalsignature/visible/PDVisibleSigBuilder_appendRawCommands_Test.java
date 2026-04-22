package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDVisibleSigBuilder_appendRawCommands_Test {

    @Test
    public void testAppendRawCommands_WritesCommandsToOutputStream() throws IOException {
        // Arrange
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        String commandsToAppend = "This is a test command.";

        PDVisibleSigBuilder visibleSigBuilder = new PDVisibleSigBuilder();

        // Act
        visibleSigBuilder.appendRawCommands(outputStream, commandsToAppend);

        // Assert
        String result = outputStream.toString("UTF-8"); // Use String instead of Charset
        assertEquals(commandsToAppend, result, "The commands written to the output stream do not match the expected commands.");
    }
}