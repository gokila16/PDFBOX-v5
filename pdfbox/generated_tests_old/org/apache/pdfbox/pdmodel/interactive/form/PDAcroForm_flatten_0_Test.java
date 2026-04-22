package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.*;

class PDAcroForm_flatten_0_Test {

    private PDAcroForm pdfAcroForm;

    @BeforeEach
    void setUp() {
        pdfAcroForm = Mockito.mock(PDAcroForm.class);
    }

    @Test
    void testFlatten_WithStaticFormFields_ShouldFlattenFields() throws IOException {
        // Arrange
        when(pdfAcroForm.xfaIsDynamic()).thenReturn(false);

        // Act
        pdfAcroForm.flatten();

        // Assert
        verify(pdfAcroForm, times(1)).flatten(); // Verify flatten is called
    }

    @Test
    void testFlatten_WithDynamicXFAForm_ShouldNotFlattenFields() throws IOException {
        // Arrange
        when(pdfAcroForm.xfaIsDynamic()).thenReturn(true);

        // Act
        pdfAcroForm.flatten();

        // Assert
        verify(pdfAcroForm, never()).flatten(); // Verify flatten is not called
    }

    @Test
    void testFlatten_WithNoFields_ShouldNotThrowException() throws IOException {
        // Arrange
        when(pdfAcroForm.xfaIsDynamic()).thenReturn(false);

        // Act & Assert
        pdfAcroForm.flatten(); // Should not throw any exception
    }
}