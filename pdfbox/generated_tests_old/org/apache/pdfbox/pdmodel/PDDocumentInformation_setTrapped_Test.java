package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PDDocumentInformation_setTrapped_Test {

    private PDDocumentInformation documentInformation;

    @BeforeEach
    void setUp() {
        documentInformation = new PDDocumentInformation();
    }

    @Test
    void testSetTrapped_ValidValueTrue() {
        documentInformation.setTrapped("True");
        assertEquals("True", documentInformation.getTrapped()); // Assuming getTrapped() exists
    }

    @Test
    void testSetTrapped_ValidValueFalse() {
        documentInformation.setTrapped("False");
        assertEquals("False", documentInformation.getTrapped()); // Assuming getTrapped() exists
    }

    @Test
    void testSetTrapped_ValidValueUnknown() {
        documentInformation.setTrapped("Unknown");
        assertEquals("Unknown", documentInformation.getTrapped()); // Assuming getTrapped() exists
    }

    @Test
    void testSetTrapped_InvalidValueThrowsException() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            documentInformation.setTrapped("InvalidValue");
        });
        assertEquals("Valid values for trapped are 'True', 'False', or 'Unknown'", exception.getMessage());
    }

    @Test
    void testSetTrapped_NullValueDoesNotThrowException() {
        assertDoesNotThrow(() -> {
            documentInformation.setTrapped(null);
        });
        assertNull(documentInformation.getTrapped()); // Assuming getTrapped() exists
    }
}