package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts.FontName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDType1Font_getAverageFontWidth_Test {

    @Test
    public void getAverageFontWidth_happyPath() throws IOException, URISyntaxException {
        PDType1Font instance = new PDType1Font((FontName) null);
        PDType1Font.Standard14AFM standard14AFM = instance.getStandard14AFM();
        float expectedValue = standard14AFM.getAverageCharacterWidth();
        Assertions.assertEquals(expectedValue, instance.getAverageFontWidth());
    }

    @Test
    public void getAverageFontWidth_edgeCase() throws IOException, URISyntaxException {
        PDType1Font instance = new PDType1Font((FontName) null);
        float expectedValue = instance.getAverageFontWidth();
        Assertions.assertEquals(expectedValue, instance.getAverageFontWidth());
    }

    @Test
    public void getAverageFontWidth_nullStandard14AFM() throws IOException, URISyntaxException {
        PDType1Font instance = new PDType1Font((FontName) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getAverageFontWidth());
    }
}