package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.pattern.PDAbstractPattern;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDResources_getPattern_Test {

    @Test
    public void getPatternReturnsPatternWhenExists() throws IOException {
        PDResources instance = new PDResources();
        COSName name = new COSName("existingPattern");
        PDAbstractPattern pattern = instance.getPattern(name);
        Assertions.assertNotNull(pattern);
    }

    @Test
    public void getPatternReturnsNullWhenPatternDoesNotExist() throws IOException {
        PDResources instance = new PDResources();
        COSName name = new COSName("nonExistingPattern");
        PDAbstractPattern pattern = instance.getPattern(name);
        Assertions.assertNull(pattern);
    }

    @Test
    public void getPatternThrowsIOExceptionWhenIOExceptionOccurs() throws IOException {
        PDResources instance = new PDResources();
        COSName name = new COSName("patternThatCausesIOException");
        Assertions.assertThrows(IOException.class, () -> instance.getPattern(name));
    }
}