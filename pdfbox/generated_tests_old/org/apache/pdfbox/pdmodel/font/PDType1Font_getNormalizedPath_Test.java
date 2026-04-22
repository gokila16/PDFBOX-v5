package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.geom.GeneralPath;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PDType1Font_getNormalizedPath_Test {

    @Test
    void testGetNormalizedPath_ValidCode_ReturnsCorrectPath() throws IOException {
        // Arrange
        PDType1Font font = Mockito.mock(PDType1Font.class);
        PDType1Font.Encoding encoding = Mockito.mock(PDType1Font.Encoding.class); // Mocking the Encoding class
        int validCode = 65; // Assuming 65 corresponds to 'A'
        String expectedPathName = "A_path"; // Expected path name for code 65
        GeneralPath expectedPath = new GeneralPath(); // Create a GeneralPath for the expected path

        // Mocking the behavior of getEncoding() and getPath()
        Mockito.when(font.getEncoding()).thenReturn(encoding); // Return the mocked encoding
        Mockito.when(encoding.getName(validCode)).thenReturn(expectedPathName); // Mocking getName
        Mockito.when(font.getPath(expectedPathName)).thenReturn(expectedPath); // Mocking getPath

        // Act
        GeneralPath actualPath = font.getNormalizedPath(validCode);

        // Assert
        assertEquals(expectedPath, actualPath, "The returned path should match the expected path for the valid code.");
    }

    @Test
    void testGetNormalizedPath_InvalidCode_ReturnsNotDefPath() throws IOException {
        // Arrange
        PDType1Font font = Mockito.mock(PDType1Font.class);
        PDType1Font.Encoding encoding = Mockito.mock(PDType1Font.Encoding.class); // Mocking the Encoding class
        int invalidCode = 999; // Assuming this code does not correspond to any character
        String notDefPathName = ".notdef"; // Expected path name for undefined character
        GeneralPath notDefPath = new GeneralPath(); // Create a GeneralPath for the .notdef path

        // Mocking the behavior of getEncoding() and getPath()
        Mockito.when(font.getEncoding()).thenReturn(encoding); // Return the mocked encoding
        Mockito.when(encoding.getName(invalidCode)).thenReturn(null); // Mocking getName to return null
        Mockito.when(font.getPath(notDefPathName)).thenReturn(notDefPath); // Mocking getPath

        // Act
        GeneralPath actualPath = font.getNormalizedPath(invalidCode);

        // Assert
        assertEquals(notDefPath, actualPath, "The returned path should be the .notdef path for an invalid code.");
    }

    @Test
    void testGetNormalizedPath_ThrowsIOException() {
        // Arrange
        PDType1Font font = Mockito.mock(PDType1Font.class);
        PDType1Font.Encoding encoding = Mockito.mock(PDType1Font.Encoding.class); // Mocking the Encoding class
        int code = 65; // Some valid code
        Mockito.when(font.getEncoding()).thenReturn(encoding); // Return the mocked encoding
        Mockito.when(encoding.getName(code)).thenThrow(new IOException("Encoding error")); // Mocking getName to throw IOException

        // Act & Assert
        assertThrows(IOException.class, () -> font.getNormalizedPath(code), "IOException should be thrown for encoding errors.");
    }
}