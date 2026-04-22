package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.fontbox.cff.CFFCIDFont;
import org.apache.fontbox.cff.CFFCharset; // Required for helper classes
import org.apache.pdfbox.cos.COSDictionary; // Required for PDCIDFontType0 constructor
import org.apache.pdfbox.pdmodel.font.PDType0Font; // Required for PDCIDFontType0 constructor

public class PDCIDFontType0_codeToGID_Test {

    // Helper for Test 2: Custom CFFCharset
    // This static nested class is used to control the behavior of getGIDForCID()
    // without using a mocking framework, as required by the test plan.
    // It is defined as a nested class to adhere to the "single file" output
    // and the rule about the file containing exactly one type (PDCIDFontType0_codeToGID_Test).
    static class TestCFFCharset extends CFFCharset {
        public TestCFFCharset() {
            super(0); // CFFCharset has a protected constructor CFFCharset(int format)
        }

        @Override
        public int getGIDForCID(int cid) {
            // Implements the assumption: returns 'cid + 100'
            return cid + 100;
        }
    }

    // Helper for Test 2: Custom CFFCIDFont
    // This static nested class is used to return our custom TestCFFCharset,
    // allowing control over the getGIDForCID() method.
    static class TestCFFCIDFont extends CFFCIDFont {
        private final TestCFFCharset testCharset = new TestCFFCharset();

        public TestCFFCIDFont(String name) {
            super(name); // CFFCIDFont has a constructor CFFCIDFont(String name)
        }

        @Override
        public CFFCharset getCharset() {
            return testCharset;
        }
    }

    // Helper for Test 2: Custom PDCIDFontType0
    // This static nested class allows us to inject a custom CFFCIDFont
    // into the protected 'cffFont' field of the superclass (PDCIDFont),
    // which is necessary to cover the 'if (cidFont != null)' branch without mocking.
    static class TestPDCIDFontType0 extends PDCIDFontType0 {
        public TestPDCIDFontType0(COSDictionary fontDictionary, PDType0Font parent) {
            super(fontDictionary, parent);
        }

        // Expose a way to set the protected cffFont field from PDCIDFont (superclass of PDCIDFontType0)
        public void setCFFCIDFont(CFFCIDFont customCidFont
) {
            this.cffFont = customCidFont; // 'cffFont' is the protected field in PDCIDFont
        }

        // Override codeToCID to ensure it returns the input 'code' as per the plan's assumption.
        // This method is protected in PDCIDFont.
        @Override
        protected int codeToCID(int code) {
            return code;
        }
    }

    @Test
    public void codeToGID_cidFontIsNull_returnsCID() throws Exception {
        // Scenario: Verifies that when cidFont is null, the method returns the CID value directly.
        // Covers branches: Branch 1 (not-taken path)

        // Setup:
        // Using the helper class TestPDCIDFontType0.
        // Assumption: After the given constructor call, instance.cidFont is null.
        // Assumption: The internal codeToCID(code) method returns the input 'code'.
        TestPDCIDFontType0 instance = new TestPDCIDFontType0((COSDictionary)null, (PDType0Font)null);
        int code = 123;

        // Method calls:
        int actualGID = instance.codeToGID(code);

        // Assertions:
        Assertions.assertEquals(123, actualGID);
    }

    @Test
    public void codeToGID_cidFontIsNotNull_returnsGIDFromCharset() throws Exception {
        // Scenario: Verifies that when cidFont is not null, the method returns the GID obtained
        // from cidFont.getCharset().getGIDForCID(cid).
        // Covers branches: Branch 1 (taken path)

        // Setup:
        // Using the helper class TestPDCIDFontType0 to inject a custom CFFCIDFont.
        // This is necessary because the plan states:
        // "This state cannot be achieved directly with the provided receiver construction and strict rules"
        // and "Do NOT use Mockito or any mocking framework."
        TestPDCIDFontType0 instance = new TestPDCIDFontType0((COSDictionary)null, (PDType0Font)null);

        // Create and inject the custom CFFCIDFont that returns code + 100
        TestCFFCIDFont customCidFont = new TestCFFCIDFont("TestFont");
        instance.setCFFCIDFont(customCidFont); // Inject the custom CFFCIDFont

        // Assumption: The internal codeToCID(code) method returns the input 'code'.
        // This is handled by TestPDCIDFontType0's override.
        // Assumption: When cidFont.getCharset().getGIDForCID(cid) is called with 'code',
        // it returns 'code + 100'. This is handled by TestCFFCharset's override.
        int code = 456;

        // Method calls:
        int actualGID = instance.codeToGID(code);

        // Assertions:
        Assertions.assertEquals(456 + 100, actualGID);
    }
}