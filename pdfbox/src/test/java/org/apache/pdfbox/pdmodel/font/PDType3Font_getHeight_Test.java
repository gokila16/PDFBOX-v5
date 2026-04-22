package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDFontDescriptor;
import org.apache.pdfbox.pdmodel.font.PDType3Font;

public class PDType3Font_getHeight_Test {

    @Test
    public void getHeight_fontDescriptorIsNull_returnsZero() throws Exception {
        // Scenario: Verifies that if getFontDescriptor() returns null, the method returns 0.
        // Covers branches: Branch 1 (taken: desc == null)
        // Setup:
        PDType3Font instance = new PDType3Font((COSDictionary) null) {
            @Override
            protected PDFontDescriptor getFontDescriptor() {
                return null;
            }
        };
        int code = 0;
        // Method calls:
        float result = instance.getHeight(code);
        // Assertions:
        assertEquals(0f, result, 0.001f);
    }

    @Test
    public void getHeight_bboxHeightNonZero_returnsHalfBboxHeight() throws Exception {
        // Scenario: Verifies that if getFontBoundingBox() returns a PDRectangle with a non-zero height, the method returns half of that height.
        // Covers branches: Branch 1 (not taken: desc != null), Branch 2 (taken: bbox != null), Branch 3 (not taken: bbox.getHeight() / 2 != 0)
        // Setup:
        PDRectangle mockBBox = new PDRectangle() {
            @Override
            public float getHeight() {
                return 100f;
            }
        };
        PDFontDescriptor mockDesc = new PDFontDescriptor() {
            @Override
            public PDRectangle getFontBoundingBox() {
                return mockBBox;
            }
            @Override public float getCapHeight() { return 0f; } // Default to 0 to ensure this path is taken
            @Override public float getXHeight() { return 0f; } // Default to 0
            // getAscent() and getDescent() are not allowed to be mocked/called per rules.
            // Their actual implementation will be called, assumed to return 0 for this test.
        };
        PDType3Font instance = new PDType3Font((COSDictionary) null) {
            @Override
            protected PDFontDescriptor getFontDescriptor() {
                return mockDesc;
            }
        };
        int code = 0;
        // Method calls:
        float result = instance.getHeight(code);
        // Assertions:
        assertEquals(50f, result, 0.001f);
    }

    @Test
    public void getHeight_bboxHeightZero_capHeightNonZero_returnsCapHeight() throws Exception {
        // Scenario: Verifies that if getFontBoundingBox() returns a PDRectangle with zero height, but getCapHeight() returns a non-zero value, the method returns getCapHeight().
        // Covers branches: Branch 1 (not taken: desc != null), Branch 2 (taken: bbox != null), Branch 3 (taken: bbox.getHeight() / 2 == 0), Branch 4 (not taken: desc.getCapHeight() != 0)
        // Setup:
        PDRectangle mockBBox = new PDRectangle() {
            @Override
            public float getHeight() {
                return 0f;
            }
        };
        PDFontDescriptor mockDesc = new PDFontDescriptor() {
            @Override
            public PDRectangle getFontBoundingBox() {
                return mockBBox;
            }
            @Override
            public float getCapHeight() {
                return 70f;
            }
            @Override public float getXHeight() { return 0f; }
            // getAscent() and getDescent() are not allowed to be mocked/called per rules.
            // Their actual implementation will be called, assumed to return 0 for this test.
        };
        PDType3Font instance = new PDType3Font((COSDictionary) null) {
            @Override
            protected PDFontDescriptor getFontDescriptor() {
                return mockDesc;
            }
        };
        int code = 0;
        // Method calls:
        float result = instance.getHeight(code);
        // Assertions:
        assertEquals(70f, result, 0.001f);
    }

    @Test
    public void getHeight_bboxCapHeightZero_xHeightPositive_returnsXHeightMinusDescent() throws Exception {
        // Scenario: Verifies that if getFontBoundingBox() and getCapHeight() return zero, but getXHeight() returns a positive value, the method returns getXHeight() (assuming getAscent() and getDescent() return 0).
        // Covers branches: Branch 1 (not taken: desc != null), Branch 2 (taken: bbox != null), Branch 3 (taken: bbox.getHeight() / 2 == 0), Branch 4 (taken: desc.getCapHeight() == 0), Branch 5 (taken: desc.getAscent() == 0 - assumed), Branch 6 (taken: retval > 0)
        // Setup:
        PDRectangle mockBBox = new PDRectangle() {
            @Override
            public float getHeight() {
                return 0f;
            }
        };
        PDFontDescriptor mockDesc = new PDFontDescriptor() {
            @Override
            public PDRectangle getFontBoundingBox() {
                return mockBBox;
            }
            @Override
            public float getCapHeight() {
                return 0f;
            }
            @Override
            public float getXHeight() {
                return 50f;
            }
            // getAscent() and getDescent() are not allowed to be mocked/called per rules.
            // Their actual implementation will be called, assumed to return 0 for this test.
        };
        PDType3Font instance = new PDType3Font((COSDictionary) null) {
            @Override
            protected PDFontDescriptor getFontDescriptor() {
                return mockDesc;
            }
        };
        int code = 0;
        // Method calls:
        float result = instance.getHeight(code);
        // Assertions:
        assertEquals(50f, result, 0.001f); // Assumes getDescent() returns 0
    }

    @Test
    public void getHeight_allHeightsZero_returnsZero() throws Exception {
        // Scenario: Verifies that if getFontBoundingBox(), getCapHeight(), and getXHeight() all return zero (or getXHeight() is non-positive), the method returns 0. This covers cases where bbox is null or has zero height.
        // Covers branches: Branch 1 (not taken: desc != null), Branch 2 (taken: bbox != null), Branch 3 (taken: bbox.getHeight() / 2 == 0), Branch 4 (taken: desc.getCapHeight() == 0), Branch 5 (taken: desc.getAscent() == 0 - assumed), Branch 6 (not taken: retval > 0), Branch 7 (final return 0)
        // Setup:
        PDRectangle mockBBox = new PDRectangle() {
            @Override
            public float getHeight() {
                return 0f;
            }
        };
        PDFontDescriptor mockDesc = new PDFontDescriptor() {
            @Override
            public PDRectangle getFontBoundingBox() {
                return mockBBox;
            }
            @Override
            public float getCapHeight() {
                return 0f;
            }
            @Override
            public float getXHeight() {
                return 0f; // Non-positive xHeight
            }
            // getAscent() and getDescent() are not allowed to be mocked/called per rules.
            // Their actual implementation will be called, assumed to return 0 for this test.
        };
        PDType3Font instance = new PDType3Font((COSDictionary) null) {
            @Override
            protected PDFontDescriptor getFontDescriptor() {
                return mockDesc;
            }
        };
        int code = 0;
        // Method calls:
        float result = instance.getHeight(code);
        // Assertions:
        assertEquals(0f, result, 0.001f);
    }

    @Test
    public void getHeight_fontDescriptorNotNull_bboxIsNull_allOtherHeightsZero_returnsZero() throws Exception {
        // Scenario: Verifies that if getFontDescriptor() is not null, but getFontBoundingBox() returns null, and all subsequent height methods (getCapHeight(), getXHeight()) return zero, the method returns 0.
        // Covers branches: Branch 1 (not taken: desc != null), Branch 2 (not taken: bbox == null), Branch 3 (taken: retval from bbox is 0), Branch 4 (taken: desc.getCapHeight() == 0), Branch 5 (taken: desc.getAscent() == 0 - assumed), Branch 6 (not taken: retval > 0), Branch 7 (final return 0)
        // Setup:
        PDFontDescriptor mockDesc = new PDFontDescriptor() {
            @Override
            public PDRectangle getFontBoundingBox() {
                return null; // Explicitly null bbox
            }
            @Override
            public float getCapHeight() {
                return 0f;
            }
            @Override
            public float getXHeight() {
                return 0f;
            }
            // getAscent() and getDescent() are not allowed to be mocked/called per rules.
            // Their actual implementation will be called, assumed to return 0 for this test.
        };
        PDType3Font instance = new PDType3Font((COSDictionary) null) {
            @Override
            protected PDFontDescriptor getFontDescriptor() {
                return mockDesc;
            }
        };
        int code = 0;
        // Method calls:
        float result = instance.getHeight(code);
        // Assertions:
        assertEquals(0f, result, 0.001f);
    }
}