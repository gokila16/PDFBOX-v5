package org.apache.pdfbox.text;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.apache.pdfbox.pdmodel.graphics.PDXObject;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDMarkedContent;

import java.util.ArrayDeque;
import java.util.Deque;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PDFMarkedContentExtractor_xobject_Test {

    private PDFMarkedContentExtractor pdfMarkedContentExtractor;
    private Deque<PDMarkedContent> currentMarkedContents;

    @BeforeEach
    void setUp() {
        currentMarkedContents = new ArrayDeque<>();
        pdfMarkedContentExtractor = new PDFMarkedContentExtractor(currentMarkedContents); // Assuming constructor injection
    }

    @Test
    void testXObjectAddsToCurrentMarkedContent() {
        // Arrange
        PDMarkedContent markedContent = Mockito.mock(PDMarkedContent.class);
        currentMarkedContents.push(markedContent);
        PDXObject xobject = Mockito.mock(PDXObject.class);

        // Act
        pdfMarkedContentExtractor.xobject(xobject);

        // Assert
        Mockito.verify(markedContent).addXObject(xobject);
    }

    @Test
    void testXObjectDoesNotAddWhenStackIsEmpty() {
        // Arrange
        PDXObject xobject = Mockito.mock(PDXObject.class);

        // Act
        pdfMarkedContentExtractor.xobject(xobject);

        // Assert
        // Since the stack is empty, we cannot verify any interaction with markedContent
        // We can just ensure that no exception is thrown and the method completes
    }
}