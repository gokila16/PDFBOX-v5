package org.apache.pdfbox.pdmodel.fdf;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class FDFDictionary_getEmbeddedFDFs_Test {

    @Test
    public void testGetEmbeddedFDFs_withNoEmbeddedFDFs() throws IOException {
        // Arrange
        FDFDictionary fdfDictionary = new FDFDictionary();

        // Act
        List<PDFileSpecification> embeddedFDFs = fdfDictionary.getEmbeddedFDFs();

        // Assert
        assertNotNull(embeddedFDFs, "The list of embedded FDFs should not be null.");
        assertEquals(0, embeddedFDFs.size(), "The number of embedded FDFs should be 0.");
    }

    @Test
    public void testGetEmbeddedFDFs_withNullEmbeddedArray() throws IOException {
        // Arrange
        FDFDictionary fdfDictionary = new FDFDictionary();
        fdfDictionary.setCOSArray(COSName.EMBEDDED_FDFS, null);

        // Act
        List<PDFileSpecification> embeddedFDFs = fdfDictionary.getEmbeddedFDFs();

        // Assert
        assertNotNull(embeddedFDFs, "The list of embedded FDFs should not be null.");
        assertEquals(0, embeddedFDFs.size(), "The number of embedded FDFs should be 0.");
    }

    @Test
    public void testGetEmbeddedFDFs_withEmptyEmbeddedArray() throws IOException {
        // Arrange
        FDFDictionary fdfDictionary = new FDFDictionary();
        fdfDictionary.setCOSArray(COSName.EMBEDDED_FDFS, new COSArray());

        // Act
        List<PDFileSpecification> embeddedFDFs = fdfDictionary.getEmbeddedFDFs();

        // Assert
        assertNotNull(embeddedFDFs, "The list of embedded FDFs should not be null.");
        assertEquals(0, embeddedFDFs.size(), "The number of embedded FDFs should be 0.");
    }
}