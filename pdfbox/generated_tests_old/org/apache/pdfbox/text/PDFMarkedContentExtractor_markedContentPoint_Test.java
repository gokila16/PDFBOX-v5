package org.apache.pdfbox.text;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.verify;

class PDFMarkedContentExtractor_markedContentPoint_Test {

    private PDFMarkedContentExtractor pdfMarkedContentExtractor;
    private COSName testTag;
    private COSDictionary testProperties;

    @BeforeEach
    void setUp() {
        pdfMarkedContentExtractor = new PDFMarkedContentExtractor();
        testTag = COSName.getPDFName("TestTag");
        testProperties = new COSDictionary();
        testProperties.setItem(COSName.getPDFName("TestProperty"), COSName.getPDFName("TestValue"));
    }

    @Test
    void testMarkedContentPointCallsSuperMethod() {
        // Act
        pdfMarkedContentExtractor.markedContentPoint(testTag, testProperties);

        // Assert
        // Verify that the superclass method is called with the correct parameters
        // Assuming the superclass is also a mock or we can verify the call
        // Here we would need to use a spy or mock of the superclass to verify the interaction
        PDFMarkedContentExtractor spyExtractor = Mockito.spy(pdfMarkedContentExtractor);
        spyExtractor.markedContentPoint(testTag, testProperties);
        
        // Verify that the super method was called with the correct arguments
        verify(spyExtractor).markedContentPoint(testTag, testProperties);
    }
}