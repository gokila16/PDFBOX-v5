package org.apache.pdfbox.pdmodel.font.FileSystemFontProvider;

import java.io.File;
import org.apache.fontbox.FontBoxFont;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class FSFontInfo_getFont_Test {

    private final FileSystemFontProvider receiver = new FileSystemFontProvider(); // Replace with actual instance of the class containing getFont()
    private final FontBoxFont expectedFont = null; // Replace with actual expected FontBoxFont instance

    @Test
    public void happyPathTestForPFBFormat() throws Exception {
        File validFontFile = new File(getClass().getClassLoader().getResource("validFont.pfb").toURI());
        FontBoxFont font = receiver.getFont(); // Assuming receiver is an instance of the class containing getFont()
        Assertions.assertNotNull(font);
        Assertions.assertEquals(expectedFont, font); // Assuming expectedFont is defined based on the valid font file.
    }

    @Test
    public void happyPathTestForTTFFormat() throws Exception {
        File validFontFile = new File(getClass().getClassLoader().getResource("validFont.ttf").toURI());
        FontBoxFont font = receiver.getFont(); // Assuming receiver is an instance of the class containing getFont()
        Assertions.assertNotNull(font);
        Assertions.assertEquals(expectedFont, font); // Assuming expectedFont is defined based on the valid font file.
    }

    @Test
    public void errorOpeningFontTest() throws Exception {
        File invalidFontFile = new File(getClass().getClassLoader().getResource("invalidFont.pfb").toURI());
        FontBoxFont font = receiver.getFont(); // Assuming receiver is an instance of the class containing getFont()
        Assertions.assertNull(font);
    }
}