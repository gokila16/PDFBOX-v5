package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.awt.geom.GeneralPath;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.fontbox.cff.CFFCharset;
import org.apache.fontbox.cff.CFFEncoding;
import org.apache.fontbox.cff.CFFFDArray;
import org.apache.fontbox.cff.CFFFDSelect;
import org.apache.fontbox.cff.CFFFont;
import org.apache.fontbox.type1.CFFType1Font;
import org.apache.fontbox.type1.FontBoxFont;
import org.apache.fontbox.type1.Type2CharString;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.cos.COSDictionary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDCIDFontType0_hasGlyph_Test
{
    // Custom mock classes to control internal behavior without Mockito

    // Mock for Type2CharString to control getGID()
    static class MockType2CharString extends Type2CharString
    {
        private int gid;

        MockType2CharString(int gid)
        {
            // Type2CharString constructor requires several parameters, provide minimal valid ones
            super(null, null, null, null);
            this.gid = gid;
        }

        @Override
        public int getGID()
        {
            return gid;
        }
    }

    // Mock for FontBoxFont to control hasGlyph()
    static class MockFontBoxFont extends FontBoxFont
    {
        private boolean hasGlyphResult;
        private String expectedGlyphName;

        MockFontBoxFont(boolean hasGlyphResult, String expectedGlyphName)
        {
            this.hasGlyphResult = hasGlyphResult;
            this.expectedGlyphName = expectedGlyphName;
        }

        @Override
        public boolean hasGlyph(String glyphName) throws IOException
        {
            // In a real test, one might assert glyphName matches expectedGlyphName
            return hasGlyphResult;
        }

        // Minimal implementations for abstract methods of FontBoxFont
        @Override public String getName() { return "MockFontBoxFont"; }
        @Override public BoundingBox getFontBBox() { return null; }
        @Override public float getAdvanceWidth(int code) { return 0; }
        @Override public float getWidth(int code) { return 0; }
        @Override public float getXUID(int code) { return 0; }
        @Override public float getAverageFontWidth() { return
 0; }
        @Override public GeneralPath getPath(String glyphName) { return null; }
        @Override public boolean isEmbedded() { return false; } // Default for FontBoxFont
        @Override public String getPostScriptName() { return "MockFontBoxFont"; }
        @Override public String getFamilyName() { return "MockFamily"; }
        @Override public String getSubFamilyName() { return "MockSubFamily"; }
        @Override public List<String> getCharStringsDict() { return null; }
        @Override public Map<String, Integer> getCharString2CID() { return null; }
        @Override public Map<Integer, String> getCID2CharString() { return null; }
        @Override public String getGlyphName(int code) { return expectedGlyphName; } // Use the expected glyph name
    }

    // Mock for CFFFont (needed for CFFType1Font constructor)
    static class MockCFFFont extends CFFFont {
        MockCFFFont() {
            super();
            setName("MockCFFFont");
            setTopDict(new CFFFont.CFFTopDict());
            getTopDict().setCharset(new CFFCharset());
            getTopDict().setEncoding(new CFFEncoding());
            getTopDict().setFDArray(new CFFFDArray());
            getTopDict().setFDSelect(new CFFFDSelect());
        }
    }

    // Mock for CFFType1Font to control getType2CharString(cid)
    static class MockCFFType1Font extends CFFType1Font
    {
        private Map<Integer, Type2CharString> cffCharStrings = new HashMap<>();

        MockCFFType1Font() throws IOException
        {
            super(new MockCFFFont()); // CFFType1Font requires a CFFFont
        }

        public void setType2CharString(int cid, Type2CharString charString)
        {
            cffCharStrings.put(cid, charString);
        }

        @Override
        public Type2CharString getType2CharString(int cid) throws IOException
        {
            return cffCharStrings.get(cid);
        }
    }

    // Mock for PDCIDFontType0 to control internal state and overridden methods
    static class MockPDCIDFontType0 extends PDCIDFontType0
    {
        private Map<Integer, Integer> codeToCidMap = new HashMap<>();
        private Map<Integer, Type2CharString> charStrings = new HashMap<>();
        private Map<Integer, String> glyphNames = new HashMap<>();
        private boolean embeddedState;
        // t1Font is a protected field in PDCIDFontType0, we can set it directly in the mock.

        MockPDCIDFontType0(COSDictionary fontDictionary, PDType0Font parent) throws IOException
        {
            super(fontDictionary, parent);
        }

        // Override protected methods to control behavior
        @Override
        protected int codeToCID(int code) throws IOException
        {
            return codeToCidMap.getOrDefault(code, code); // Default to code if not mapped
        }

        @Override
        protected Type2CharString getType2CharString(int cid) throws IOException
        {
            return charStrings.get(cid);
        }

        @Override
        protected String getGlyphName(int code) throws IOException
        {
            return glyphNames.getOrDefault(code, "glyph" + code);
        }

        // Setters for internal state
        public void setCodeToCidMap(Map<Integer, Integer> codeToCidMap)
        {
            this.codeToCidMap = codeToCidMap;
        }

        public void setCharStrings(Map<Integer, Type2CharString> charStrings)
        {
            this.charStrings = charStrings;
        }

        public void setGlyphNames(Map<Integer, String> glyphNames)
        {
            this.glyphNames = glyphNames;
        }

        public void setEmbedded(boolean embedded)
        {
            this.embeddedState = embedded;
        }

        // Override isEmbedded getter to use our state
        @Override
        public boolean isEmbedded()
        {
            return embeddedState;
        }

        // Setter for the protected t1Font field
        public void setInternalT1Font(FontBoxFont t1Font)
        {
            this.t1Font = t1Font;
        }
    }

    // Common test data
    private final int TEST_CODE = 100;
    private final int TEST_CID = 200;
    private final String TEST_GLYPH_NAME = "testGlyph";

    // 1. hasGlyphReturnsTrueWhenCharStringExistsAndGIDIsNonZero
    @Test
    public void hasGlyphReturnsTrueWhenCharStringExistsAndGIDIsNonZero() throws IOException
    {
        // Setup:
        MockPDCIDFontType0 instance = new MockPDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        // - codeToCID(code) maps to a CID for which getType2CharString(CID) returns a Type2CharString object.
        // - The returned Type2CharString has a getGID() value that is not 0.
        Map<Integer, Integer> codeToCidMap = new HashMap<>();
        codeToCidMap.put(TEST_CODE, TEST_CID);
        instance.setCodeToCidMap(codeToCidMap);

        Map<Integer, Type2CharString> charStrings = new HashMap<>();
        charStrings.put(TEST_CID, new MockType2CharString(1)); // GID is non-zero
        instance.setCharStrings(charStrings);

        // Method calls:
        boolean result = instance.hasGlyph(TEST_CODE);

        // Assertions:
        Assertions.assertTrue(result);
    }

    // 2. hasGlyphReturnsFalseWhenCharStringExistsAndGIDIsZero
    @Test
    public void hasGlyphReturnsFalseWhenCharStringExistsAndGIDIsZero() throws IOException
    {
        // Setup:
        MockPDCIDFontType0 instance = new MockPDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        // - codeToCID(code) maps to a CID for which getType2CharString(CID) returns a Type2CharString object.
        // - The returned Type2CharString has a getGID() value of 0.
        Map<Integer, Integer> codeToCidMap = new HashMap<>();
        codeToCidMap.put(TEST_CODE, TEST_CID);
        instance.setCodeToCidMap(codeToCidMap);

        Map<Integer, Type2CharString> charStrings = new HashMap<>();
        charStrings.put(TEST_CID, new MockType2CharString(0)); // GID is zero
        instance.setCharStrings(charStrings);

        // Method calls:
        boolean result = instance.hasGlyph(TEST_CODE);

        // Assertions:
        Assertions.assertFalse(result);
    }

    // 3. hasGlyphReturnsTrueWhenEmbeddedCFFType1FontAndGIDIsNonZero
    @Test
    public void hasGlyphReturnsTrueWhenEmbeddedCFFType1FontAndGIDIsNonZero() throws IOException
    {
        // Setup:
        MockPDCIDFontType0 instance = new MockPDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        // - getType2CharString(any_cid) returns null.
        instance.setCharStrings(new HashMap<>()); // Ensure no charstring from PDCIDFontType0 itself

        // - isEmbedded is true.
        instance.setEmbedded(true);

        // - t1Font is an instance of CFFType1Font.
        MockCFFType1Font mockCFFType1Font = new MockCFFType1Font();
        instance.setInternalT1Font(mockCFFType1Font);

        // - codeToCID(code) maps to a CID for which ((CFFType1Font)t1Font).getType2CharString(CID) returns a Type2CharString object.
        Map<Integer, Integer> codeToCidMap = new HashMap<>();
        codeToCidMap.put(TEST_CODE, TEST_CID);
        instance.setCodeToCidMap(codeToCidMap);

        // - The returned Type2CharString has a getGID() value that is not 0.
        mockCFFType1Font.setType2CharString(TEST_CID, new MockType2CharString(1)); // GID is non-zero

        // Method calls:
        boolean result = instance.hasGlyph(TEST_CODE);

        // Assertions:
        Assertions.assertTrue(result);
    }

    // 4. hasGlyphReturnsFalseWhenEmbeddedCFFType1FontAndGIDIsZero
    @Test
    public void hasGlyphReturnsFalseWhenEmbeddedCFFType1FontAndGIDIsZero() throws IOException
    {
        // Setup:
        MockPDCIDFontType0 instance = new MockPDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        // - getType2CharString(any_cid) returns null.
        instance.setCharStrings(new HashMap<>());

        // - isEmbedded is true.
        instance.setEmbedded(true);

        // - t1Font is an instance of CFFType1Font.
        MockCFFType1Font mockCFFType1Font = new MockCFFType1Font();
        instance.setInternalT1Font(mockCFFType1Font);

        // - codeToCID(code) maps to a CID for which ((CFFType1Font)t1Font).getType2CharString(CID) returns a Type2CharString object.
        Map<Integer, Integer> codeToCidMap = new HashMap<>();
        codeToCidMap.put(TEST_CODE, TEST_CID);
        instance.setCodeToCidMap(codeToCidMap);

        // - The returned Type2CharString has a getGID() value of 0.
        mockCFFType1Font.setType2CharString(TEST_CID, new MockType2CharString(0)); // GID is zero

        // Method calls:
        boolean result = instance.hasGlyph(TEST_CODE);

        // Assertions:
        Assertions.assertFalse(result);
    }

    // 5. hasGlyphReturnsTrueWhenNotEmbeddedOrNotCFFType1FontAndT1FontHasGlyph
    @Test
    public void hasGlyphReturnsTrueWhenNotEmbeddedOrNotCFFType1FontAndT1FontHasGlyph() throws IOException
    {
        // Setup:
        MockPDCIDFontType0 instance = new MockPDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        // - getType2CharString(any_cid) returns null.
        instance.setCharStrings(new HashMap<>());

        // - (isEmbedded is false OR t1Font is not an instance of CFFType1Font).
        // Let's make isEmbedded false.
        instance.setEmbedded(false);

        // - t1Font is a non-null FontBoxFont (or subclass, but not CFFType1Font).
        // Use MockFontBoxFont directly, which is not a CFFType1Font.
        MockFontBoxFont mockFontBoxFont = new MockFontBoxFont(true, TEST_GLYPH_NAME); // hasGlyph returns true
        instance.setInternalT1Font(mockFontBoxFont);

        // - getGlyphName(code) returns a valid glyph name.
        Map<Integer, String> glyphNames = new HashMap<>();
        glyphNames.put(TEST_CODE, TEST_GLYPH_NAME);
        instance.setGlyphNames(glyphNames);

        // - t1Font.hasGlyph(glyphName) returns true. (Configured in MockFontBoxFont)

        // Method calls:
        boolean result = instance.hasGlyph(TEST_CODE);

        // Assertions:
        Assertions.assertTrue(result);
    }

    // 6. hasGlyphReturnsFalseWhenNotEmbeddedOrNotCFFType1FontAndT1FontDoesNotHaveGlyph
    @Test
    public void hasGlyphReturnsFalseWhenNotEmbeddedOrNotCFFType1FontAndT1FontDoesNotHaveGlyph() throws IOException
    {
        // Setup:
        MockPDCIDFontType0 instance = new MockPDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        // - getType2CharString(any_cid) returns null.
        instance.setCharStrings(new HashMap<>());

        // - (isEmbedded is false OR t1Font is not an instance of CFFType1Font).
        // Let's make isEmbedded false.
        instance.setEmbedded(false);

        // - t1Font is a non-null FontBoxFont (or subclass, but not CFFType1Font).
        // Use MockFontBoxFont directly, which is not a CFFType1Font.
        MockFontBoxFont mockFontBoxFont = new MockFontBoxFont(false, TEST_GLYPH_NAME); // hasGlyph returns false
        instance.setInternalT1Font(mockFontBoxFont);

        // - getGlyphName(code) returns a valid glyph name.
        Map<Integer, String> glyphNames = new HashMap<>();
        glyphNames.put(TEST_CODE, TEST_GLYPH_NAME);
        instance.setGlyphNames(glyphNames);

        // - t1Font.hasGlyph(glyphName) returns false. (Configured in MockFontBoxFont)

        // Method calls:
        boolean result = instance.hasGlyph(TEST_CODE);

        // Assertions:
        Assertions.assertFalse(result);
    }

    // 7. hasGlyphThrowsNPEWhenT1FontIsNullAndOtherConditionsNotMet
    @Test
    public void hasGlyphThrowsNPEWhenT1FontIsNullAndOtherConditionsNotMet() throws IOException
    {
        // Setup:
        MockPDCIDFontType0 instance = new MockPDCIDFontType0((COSDictionary) null, (PDType0Font) null);
        // - getType2CharString(any_cid) returns null.
        instance.setCharStrings(new HashMap<>());

        // - (isEmbedded is false OR t1Font is not an instance of CFFType1Font).
        // Let's make isEmbedded false.
        instance.setEmbedded(false);

        // - t1Font is null.
        instance.setInternalT1Font(null); // Explicitly set t1Font to null

        // Method calls:
        // Assertions:
        Assertions.assertThrows(NullPointerException.class, () -> instance.hasGlyph(TEST_CODE));
    }
}