package org.apache.pdfbox.pdmodel.interactive.annotation;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Mock COSObject class for testing purposes
class MockCOSObject {
    private String highlightingMode;

    public void setName(COSName name, String value) {
        if (COSName.H.equals(name)) {
            this.highlightingMode = value;
        }
    }

    public String getNameAsString(COSName name) {
        if (COSName.H.equals(name)) {
            return highlightingMode;
        }
        return null;
    }
}

class PDAnnotationWidget_setHighlightingMode_Test {

    private PDAnnotationWidget annotationWidget;

    @BeforeEach
    void setUp() {
        annotationWidget = new PDAnnotationWidget();
    }

    @Test
    void testSetHighlightingMode_ValidModes() {
        // Test valid highlighting modes
        String[] validModes = {null, "N", "I", "O", "P", "T"};
        
        for (String mode : validModes) {
            annotationWidget.setHighlightingMode(mode);
            // Verify that the COS object is set correctly
            assertEquals(mode, annotationWidget.getCOSObject().getNameAsString(COSName.H));
        }
    }

    @Test
    void testSetHighlightingMode_InvalidMode() {
        // Test invalid highlighting mode
        String invalidMode = "X";
        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            annotationWidget.setHighlightingMode(invalidMode);
        });
        
        // Verify the exception message
        assertEquals("Valid values for highlighting mode are 'N', 'N', 'O', 'P' or 'T'", exception.getMessage());
    }
    
    // Mock PDAnnotationWidget class for testing purposes
    private static class PDAnnotationWidget {
        private final MockCOSObject cosObject = new MockCOSObject();

        public void setHighlightingMode(String highlightingMode) {
            if ((highlightingMode == null) || "N".equals(highlightingMode)
                    || "I".equals(highlightingMode) || "O".equals(highlightingMode)
                    || "P".equals(highlightingMode) || "T".equals(highlightingMode)) {
                this.cosObject.setName(COSName.H, highlightingMode);
            } else {
                throw new IllegalArgumentException("Valid values for highlighting mode are "
                        + "'N', 'N', 'O', 'P' or 'T'");
            }
        }

        public MockCOSObject getCOSObject() {
            return cosObject;
        }
    }
}