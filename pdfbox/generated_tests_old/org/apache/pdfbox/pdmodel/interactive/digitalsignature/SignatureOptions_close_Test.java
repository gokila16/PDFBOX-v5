package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.verify;

class SignatureOptions_close_Test {

    private SignatureOptions signatureOptions;
    private PDVisibleSigProperties visualSignatureMock; // Using PDVisibleSigProperties as a mock
    private SignatureOptions pdfSourceMock; // Using SignatureOptions as a mock

    @BeforeEach
    void setUp() {
        visualSignatureMock = Mockito.mock(PDVisibleSigProperties.class); // Mocking PDVisibleSigProperties
        pdfSourceMock = Mockito.mock(SignatureOptions.class);
        signatureOptions = new SignatureOptions(); // Assuming a default constructor is available
        signatureOptions.setVisualSignature(visualSignatureMock); // Set the mock
    }

    @Test
    void testClose_WhenVisualSignatureIsNotNull_ShouldCloseVisualSignatureAndPdfSource() throws IOException {
        // Act
        signatureOptions.close();

        // Assert
        verify(visualSignatureMock).close(); // Assuming PDVisibleSigProperties has a close method
        verify(pdfSourceMock).close();
    }

    @Test
    void testClose_WhenVisualSignatureIsNull_ShouldOnlyClosePdfSource() throws IOException {
        // Arrange
        signatureOptions.setVisualSignature(null);

        // Act
        signatureOptions.close();

        // Assert
        verify(pdfSourceMock).close();
    }

    @Test
    void testClose_WhenIOExceptionOccurs_ShouldThrowIOException() throws IOException {
        // Arrange
        doThrow(new IOException("Failed to close")).when(pdfSourceMock).close();

        // Act & Assert
        IOException thrown = org.junit.jupiter.api.Assertions.assertThrows(IOException.class, () -> {
            signatureOptions.close();
        });

        // Verify the exception message
        org.junit.jupiter.api.Assertions.assertEquals("Failed to close", thrown.getMessage());
    }
}