package org.apache.pdfbox.pdmodel.font;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDResources;

public class PDType3CharProc_getResources_Test {

    @Test
    void getResourcesReturnsPDResourcesWhenCharStreamContainsResources() throws Exception {
        // Setup:
        COSDictionary innerResourcesDict = new COSDictionary();
        COSStream charStream = new COSStream();
        charStream.setItem(COSName.RESOURCES, innerResourcesDict);
        PDType3CharProc instance = new PDType3CharProc(/* PDType3Font */null, charStream);

        // Method calls:
        PDResources result = instance.getResources();

        // Assertions:
        Assertions.assertNotNull(result);
        Assertions.assertInstanceOf(PDResources.class, result);
    }

    @Test
    void getResourcesThrowsNullPointerExceptionWhenCharStreamDoesNotContainResourcesAndFontIsNull() throws Exception {
        // Setup:
        COSStream charStream = new COSStream();
        PDType3CharProc instance = new PDType3CharProc(/* PDType3Font */null, charStream);

        // Method calls:
        Executable executable = () -> instance.getResources();

        // Assertions:
        Assertions.assertThrows(NullPointerException.class, executable);
    }
}