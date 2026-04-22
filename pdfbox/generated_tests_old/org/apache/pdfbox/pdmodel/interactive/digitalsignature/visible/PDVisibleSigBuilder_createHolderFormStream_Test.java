package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.cos.COSDocument;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PDVisibleSigBuilder_createHolderFormStream_Test {

    private PDVisibleSigBuilder visibleSigBuilder;
    private PDDocument mockTemplate;
    private COSDocument mockCOSDocument;

    @BeforeEach
    public void setUp() {
        visibleSigBuilder = new PDVisibleSigBuilder();
        mockTemplate = mock(PDDocument.class);
        mockCOSDocument = mock(COSDocument.class);
        
        // Stub the getDocument method to return a non-null COSDocument
        when(mockTemplate.getDocument()).thenReturn(mockCOSDocument);
    }

    @Test
    public void testCreateHolderFormStream_CreatesHolderFormStream() {
        // Act
        PDStream holderFormStream = visibleSigBuilder.createHolderFormStream(mockTemplate);

        // Assert
        // Check that the holderFormStream is not null, indicating that it was created successfully
        assertNotNull(holderFormStream, "The holder form stream should not be null after creation.");
    }
}