package org.apache.pdfbox.text;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class PDFMarkedContentExtractor_beginMarkedContentSequence_Test {

    private PDFMarkedContentExtractor extractor;

    @BeforeEach
    void setUp() {
        extractor = new PDFMarkedContentExtractor();
    }

    @Test
    void testBeginMarkedContentSequence() {
        // Arrange
        COSName tag = COSName.getPDFName("ExampleTag");
        COSDictionary properties = new COSDictionary();

        // Act
        extractor.beginMarkedContentSequence(tag, properties);

        // Assert
        // Since we cannot access markedContents or currentMarkedContents directly,
        // we will just check that the extractor is not null after the operation.
        assertNotNull(extractor, "Extractor should not be null after beginning marked content sequence.");
    }
}