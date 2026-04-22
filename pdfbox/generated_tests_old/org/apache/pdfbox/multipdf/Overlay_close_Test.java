package org.apache.pdfbox.multipdf;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Overlay_close_Test {

    private Overlay overlay; // Assuming Overlay is the class containing the close method
    private PDDocument mockDocument1;
    private PDDocument mockDocument2;

    @BeforeEach
    void setUp() {
        overlay = new Overlay();
        mockDocument1 = mock(PDDocument.class);
        mockDocument2 = mock(PDDocument.class);
        
        // Assuming Overlay has a method to set the overlays
        overlay.setDefaultOverlay(mock(PDDocument.class));
        overlay.setFirstPageOverlay(mock(PDDocument.class));
        overlay.setLastPageOverlay(mock(PDDocument.class));
        overlay.setAllPagesOverlay(mock(PDDocument.class));
        overlay.setOddPageOverlay(mock(PDDocument.class));
        overlay.setEvenPageOverlay(mock(PDDocument.class));
        
        // Initialize the openDocumentsSet with mock documents
        Set<PDDocument> openDocumentsSet = new HashSet<>();
        openDocumentsSet.add(mockDocument1);
        openDocumentsSet.add(mockDocument2);
        overlay.setOpenDocumentsSet(openDocumentsSet);
    }

    @Test
    void testClose_ShouldCloseAllOverlaysAndDocuments() throws IOException {
        // Act
        overlay.close();

        // Assert
        verify(overlay.getDefaultOverlay()).close();
        verify(overlay.getFirstPageOverlay()).close();
        verify(overlay.getLastPageOverlay()).close();
        verify(overlay.getAllPagesOverlay()).close();
        verify(overlay.getOddPageOverlay()).close();
        verify(overlay.getEvenPageOverlay()).close();
        verify(mockDocument1).close();
        verify(mockDocument2).close();
        
        // Verify that the openDocumentsSet is cleared
        assertTrue(overlay.getOpenDocumentsSet().isEmpty(), "The openDocumentsSet should be empty after close() is called.");
        
        // Assuming specificPageOverlayLayoutPageMap is a field in Overlay
        assertTrue(overlay.getSpecificPageOverlayLayoutPageMap().isEmpty(), "The specificPageOverlayLayoutPageMap should be empty after close() is called.");
    }
}