package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;

class PDVisibleSigBuilder_createInnerFormResource_Test {

    private PDVisibleSigBuilder visibleSigBuilder;
    private PDFStructure pdfStructure;
    private PDResources innerFormResources;

    @BeforeEach
    void setUp() {
        // Mocking PDFStructure and PDResources
        pdfStructure = Mockito.mock(PDFStructure.class);
        innerFormResources = Mockito.mock(PDResources.class);
        visibleSigBuilder = new PDVisibleSigBuilder(pdfStructure);
        
        // Mocking the behavior of getInnerFormResources
        Mockito.when(pdfStructure.getInnerFormResources()).thenReturn(innerFormResources);
    }

    @Test
    void testCreateInnerFormResource() {
        // Act
        visibleSigBuilder.createInnerFormResource();

        // Assert
        assertNotNull(innerFormResources, "Inner form resources should not be null after creation");
        verify(pdfStructure).setInnerFormResources(innerFormResources);
    }
}