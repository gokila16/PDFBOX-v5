package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDType1CFont_getHeight_Test {

    @Test
    void getHeightWithNullCFFFont() throws IOException {
        // Scenario: Verify that 0 is returned when `cffFont` is null and the glyph height is not cached.
        // Covers branches: Branch 1 (true), Branch 2 (true)
        // Setup:
        PDType1CFont instance = new PDType1CFont(new COSDictionary());
        int code = 0;
        // Method calls:
        float height = instance.getHeight(code);
        // Assertions:
        Assertions.assertEquals(0.0f, height, 0.001f);
    }

    @Test
    void getHeightWithValidCFFFontFirstCall() throws IOException {
        // Scenario: Verify that the height is retrieved from `cffFont` and cached when `cffFont` is valid and the glyph height is not cached.
        // Covers branches: Branch 1 (true), Branch 2 (false)
        // Setup:
        // Assume 'cff_font.otf' is a valid CFF font resource where glyph 'A' (code 65) has a height of 1000.0f.
        COSDictionary fontDict = new COSDictionary();
        PDDocument document = new PDDocument();
        PDStream fontStream = new PDStream(document);
        InputStream is = getClass().getResource("/org/apache/pdfbox/resources/fonts/cff_font.otf").openStream();
        OutputStream os = fontStream.createOutputStream();
        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = is.read(buffer)) != -1) {
            os.write(buffer, 0, bytesRead);
        }
        os.close();
        is.close();
        fontDict.setItem(COSName.FONT_FILE3, fontStream);
        fontDict.setItem(COSName.SUBTYPE, COSName.getPDFName("CFF"));
        fontDict.setItem(COSName.BASE_FONT, COSName.getPDFName("TestCFFFont"));
        PDType1CFont instance = new PDType1CFont(fontDict);
        int code = 65; // Assuming codeToName(65) returns "A"
        // Method calls:
        float height = instance.getHeight(code);
        // Assertions:
        Assertions.assertEquals(1000.0f, height, 0.001f);
        document.close();
    }

    @Test
    void getHeightWithValidCFFFontSubsequentCall() throws IOException {
        // Scenario: Verify that the cached height is returned on subsequent calls for the same glyph.
        // Covers branches: Branch 1 (false)
        // Setup:
        // Assume 'cff_font.otf' is a valid CFF font resource where glyph 'A' (code 65) has a height of 1000.0f.
        COSDictionary fontDict = new COSDictionary();
        PDDocument document = new PDDocument();
        PDStream fontStream = new PDStream(document);
        InputStream is = getClass().getResource("/org/apache/pdfbox/resources/fonts/cff_font.otf").openStream();
        OutputStream os = fontStream.createOutputStream();
        byte[] buffer = new byte[4096];
        int bytesRead;
        while ((bytesRead = is.read(buffer)) != -1) {
            os.write(buffer, 0, bytesRead);
        }
        os.close();
        is.close();
        fontDict.setItem(COSName.FONT_FILE3, fontStream);
        fontDict.setItem(COSName.SUBTYPE, COSName.getPDFName("CFF"));
        fontDict.setItem(COSName.BASE_FONT, COSName.getPDFName("TestCFFFont"));
        PDType1CFont instance = new PDType1CFont(fontDict);
        int code = 65; // Assuming codeToName(65) returns "A"
        // First call to populate the cache
        instance.getHeight(code);
        // Method calls:
        float height = instance.getHeight(code); // Subsequent call
        // Assertions:
        Assertions.assertEquals(1000.0f, height, 0.001f);
        document.close();
    }
}