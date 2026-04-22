package org.apache.pdfbox.pdmodel.fixup.processor;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

class AcroFormGenerateAppearancesProcessor_process_Test {

    private PDDocument mockDocument;
    private PDAcroForm mockAcroForm;
    private AcroFormGenerateAppearancesProcessor processor;

    @BeforeEach
    void setUp() throws IOException {
        // Create a mock PDDocument and PDAcroForm
        mockDocument = mock(PDDocument.class);
        mockAcroForm = mock(PDAcroForm.class);
        
        // Set up the processor with the mock document
        processor = new AcroFormGenerateAppearancesProcessor(mockDocument);

        // Mock the behavior of the document to return the mock AcroForm
        when(mockDocument.getDocumentCatalog().getAcroForm()).thenReturn(mockAcroForm);
    }

    @Test
    void testProcess_GeneratesAppearanceStreams() throws IOException {
        // Arrange: Set up the mock to simulate the behavior of refreshing appearances
        doNothing().when(mockAcroForm).refreshAppearances();
        when(mockAcroForm.getFields()).thenReturn(Arrays.asList(new PDField[]{})); // Convert array to List

        // Act: Call the process method
        processor.process();

        // Assert: Verify that refreshAppearances was called
        verify(mockAcroForm, times(1)).refreshAppearances();
        // Assert: Verify that setNeedAppearances was called with false
        verify(mockAcroForm, times(1)).setNeedAppearances(false);
    }

    @Test
    void testProcess_NoAcroForm_DoesNotThrowException() {
        // Arrange: Set up the mock to return null for the AcroForm
        when(mockDocument.getDocumentCatalog().getAcroForm()).thenReturn(null);

        // Act: Call the process method
        processor.process();

        // Assert: No exceptions should be thrown, and we can verify that no interactions occurred
        verify(mockAcroForm, never()).refreshAppearances();
        verify(mockAcroForm, never()).setNeedAppearances(anyBoolean());
    }
}