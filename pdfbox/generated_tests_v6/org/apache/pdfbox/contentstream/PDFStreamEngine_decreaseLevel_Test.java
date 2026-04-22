package org.apache.pdfbox.contentstream;

import org.apache.pdfbox.contentstream.PDFStreamEngine;
import org.apache.pdfbox.text.PDFTextStripper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class PDFStreamEngine_decreaseLevel_Test {

    private final PrintStream originalErr = System.err;
    private ByteArrayOutputStream errContent;

    @BeforeEach
    public void setUp() {
        errContent = new ByteArrayOutputStream();
        PrintStream testErr = new PrintStream(errContent);
        System.setErr(testErr);
    }

    @AfterEach
    public void tearDown() {
        System.setErr(originalErr);
    }

    @Test
    public void decreaseLevelWhenLevelIsPositive() throws java.io.IOException {
        PDFStreamEngine instance = new PDFTextStripper();
        
        instance.increaseLevel();
        instance.decreaseLevel();
        
        String capturedOutput = errContent.toString();
        org.junit.jupiter.api.Assertions.assertTrue(capturedOutput.isEmpty());
    }

    @Test
    public void decreaseLevelWhenLevelIsZero() throws java.io.IOException {
        PDFStreamEngine instance = new PDFTextStripper();
        
        instance.decreaseLevel();
        
        String capturedOutput = errContent.toString();
        org.junit.jupiter.api.Assertions.assertTrue(capturedOutput.contains("level is -1"));
    }

    @Test
    public void decreaseLevelWhenLevelIsNegative() throws java.io.IOException {
        PDFStreamEngine instance = new PDFTextStripper();
        
        instance.decreaseLevel();
        instance.decreaseLevel();
        
        String capturedOutput = errContent.toString();
        org.junit.jupiter.api.Assertions.assertTrue(capturedOutput.contains("level is -2"));
    }
}