package org.apache.pdfbox.pdmodel.interactive.annotation;

import java.io.IOException;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.PDAppearanceEntry;
import org.apache.pdfbox.pdmodel.graphics.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.graphics.PDAppearanceDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAnnotation_getNormalAppearanceStream_Test {

    @Test
    public void happyPathTest() throws IOException {
        PDAppearanceEntry mockAppearanceEntry = new PDAppearanceEntry() {
            @Override
            public PDAppearanceStream getAppearanceStream() {
                return new PDAppearanceStream(null);
            }
        };
        
        PDAppearanceDictionary mockAppearanceDictionary = new PDAppearanceDictionary() {
            @Override
            public PDAppearanceEntry getNormalAppearance() {
                return mockAppearanceEntry;
            }
        };
        
        PDAnnotation classUnderTest = new PDAnnotation(mockAppearanceDictionary);
        
        PDAppearanceStream appearanceStream = classUnderTest.getNormalAppearanceStream();
        
        Assertions.assertNotNull(appearanceStream);
    }

    @Test
    public void nullAppearanceDictionaryTest() throws IOException {
        PDAnnotation classUnderTest = new PDAnnotation((PDAppearanceDictionary) null);
        
        PDAppearanceStream appearanceStream = classUnderTest.getNormalAppearanceStream();
        
        Assertions.assertNull(appearanceStream);
    }

    @Test
    public void nullNormalAppearanceTest() throws IOException {
        PDAppearanceDictionary mockAppearanceDictionary = new PDAppearanceDictionary() {
            @Override
            public PDAppearanceEntry getNormalAppearance() {
                return null;
            }
        };
        
        PDAnnotation classUnderTest = new PDAnnotation(mockAppearanceDictionary);
        
        PDAppearanceStream appearanceStream = classUnderTest.getNormalAppearanceStream();
        
        Assertions.assertNull(appearanceStream);
    }
}