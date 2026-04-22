package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.apache.pdfbox.pdmodel.PDResources;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PDVisibleSigBuilder_createHolderFormResources_Test {

    private PDVisibleSigBuilder pdfVisibleSigBuilder;
    private PDFStructure pdfStructure;

    // Mock PDFStructure class for testing
    static class PDFStructure {
        private PDResources holderFormResources;

        public PDResources getHolderFormResources() {
            return holderFormResources;
        }

        public void setHolderFormResources(PDResources holderFormResources) {
            this.holderFormResources = holderFormResources;
        }
    }

    @BeforeEach
    void setUp() {
        pdfStructure = mock(PDFStructure.class);
        pdfVisibleSigBuilder = new PDVisibleSigBuilder(); // No arguments constructor
    }

    @Test
    void testCreateHolderFormResources() {
        // Arrange
        PDResources mockResources = mock(PDResources.class);
        when(pdfStructure.getHolderFormResources()).thenReturn(mockResources);

        // Act
        pdfVisibleSigBuilder.createHolderFormResources();

        // Assert
        PDResources holderFormResources = pdfStructure.getHolderFormResources();
        assertNotNull(holderFormResources, "Holder form resources should not be null after creation");
        verify(pdfStructure).setHolderFormResources(holderFormResources);
    }
}