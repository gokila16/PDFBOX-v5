package org.apache.pdfbox.pdmodel.fdf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName; // Importing COSName
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class FDFTemplate_getFields_Test {

    private FDFTemplate fdfTemplate;

    @BeforeEach
    void setUp() {
        // Create a mock FDFTemplate
        fdfTemplate = new FDFTemplate();
        
        // Normally, you would set up the FDFTemplate with fields here.
        // Since we cannot use setCOSArray, we will skip this part.
    }

    @Test
    void testGetFields_ReturnsEmptyListWhenNoFields() {
        // Act
        List<FDFField> fields = fdfTemplate.getFields();

        // Assert
        assertNotNull(fields, "The list of fields should not be null.");
        assertEquals(0, fields.size(), "The list should be empty when there are no fields.");
    }

    @Test
    void testGetFields_ReturnsNullWhenNoFields() {
        // Act
        List<FDFField> fields = fdfTemplate.getFields();

        // Assert
        assertNull(fields, "The list of fields should be null when there are no fields.");
    }
}