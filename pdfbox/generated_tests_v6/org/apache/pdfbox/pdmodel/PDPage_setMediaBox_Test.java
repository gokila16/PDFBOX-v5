package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDPage_setMediaBox_Test {

    @Test
    public void happyPathSetMediaBox() throws Exception {
        PDRectangle mediaBox = new PDRectangle(0, 0, 100, 100);
        PDPage page = new PDPage(); // Assuming PDPage is a valid class in the package
        page.setMediaBox(mediaBox);
        Assertions.assertEquals(mediaBox, page.getMediaBox());
    }

    @Test
    public void edgeCaseSetMediaBoxNull() throws Exception {
        PDPage page = new PDPage(); // Assuming PDPage is a valid class in the package
        Assertions.assertThrows(NullPointerException.class, () -> page.setMediaBox((PDRectangle) null));
    }

    @Test
    public void edgeCaseSetMediaBoxEmpty() throws Exception {
        PDRectangle mediaBox = new PDRectangle(0, 0, 0, 0);
        PDPage page = new PDPage(); // Assuming PDPage is a valid class in the package
        page.setMediaBox(mediaBox);
        Assertions.assertEquals(mediaBox, page.getMediaBox());
    }
}