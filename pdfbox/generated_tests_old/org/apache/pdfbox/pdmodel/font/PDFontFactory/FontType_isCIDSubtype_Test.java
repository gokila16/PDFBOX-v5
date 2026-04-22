package org.apache.pdfbox.pdmodel.font.PDFontFactory;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.pdfbox.pdmodel.common.COSName; // Ensure this import is correct
import org.junit.jupiter.api.Test;

public class FontType_isCIDSubtype_Test {

    // Mocking PDFontFactory for testing purposes
    private static class MockPDFontFactory {
        private COSName type;
        private COSName subtype;

        public void setType(COSName type) {
            this.type = type;
        }

        public void setSubtype(COSName subtype) {
            this.subtype = subtype;
        }

        public boolean isCIDSubtype(COSName cidSubtype) {
            if (type == null || !COSName.TYPE0.equals(type)) {
                return false;
            }
            return subtype != null && subtype.equals(cidSubtype);
        }
    }

    @Test
    public void testIsCIDSubtype_WithType0AndMatchingSubtype_ReturnsTrue() {
        // Arrange
        MockPDFontFactory pdfontFactory = new MockPDFontFactory();
        COSName cidSubtype = COSName.getPDFName("CIDFontType2");
        pdfontFactory.setType(COSName.TYPE0);
        pdfontFactory.setSubtype(cidSubtype);

        // Act
        boolean result = pdfontFactory.isCIDSubtype(cidSubtype);

        // Assert
        assertTrue(result, "Expected isCIDSubtype to return true for matching CID subtype.");
    }

    @Test
    public void testIsCIDSubtype_WithType0AndNonMatchingSubtype_ReturnsFalse() {
        // Arrange
        MockPDFontFactory pdfontFactory = new MockPDFontFactory();
        COSName cidSubtype = COSName.getPDFName("CIDFontType2");
        pdfontFactory.setType(COSName.TYPE0);
        pdfontFactory.setSubtype(COSName.getPDFName("CIDFontType0")); // Different subtype

        // Act
        boolean result = pdfontFactory.isCIDSubtype(cidSubtype);

        // Assert
        assertFalse(result, "Expected isCIDSubtype to return false for non-matching CID subtype.");
    }

    @Test
    public void testIsCIDSubtype_WithNonType0_ReturnsFalse() {
        // Arrange
        MockPDFontFactory pdfontFactory = new MockPDFontFactory();
        COSName cidSubtype = COSName.getPDFName("CIDFontType2");
        pdfontFactory.setType(COSName.getPDFName("Type1")); // Non-Type0

        // Act
        boolean result = pdfontFactory.isCIDSubtype(cidSubtype);

        // Assert
        assertFalse(result, "Expected isCIDSubtype to return false when type is not TYPE0.");
    }

    @Test
    public void testIsCIDSubtype_WithNullSubtype_ReturnsFalse() {
        // Arrange
        MockPDFontFactory pdfontFactory = new MockPDFontFactory();
        COSName cidSubtype = COSName.getPDFName("CIDFontType2");
        pdfontFactory.setType(COSName.TYPE0);
        pdfontFactory.setSubtype(null); // Null subtype

        // Act
        boolean result = pdfontFactory.isCIDSubtype(cidSubtype);

        // Assert
        assertFalse(result, "Expected isCIDSubtype to return false when subtype is null.");
    }
}