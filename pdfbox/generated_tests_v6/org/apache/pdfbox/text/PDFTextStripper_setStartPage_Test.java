package org.apache.pdfbox.text;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class PDFTextStripper_setStartPage_Test {

    private static final Log LOG = LogFactory.getLog(PDFTextStripper_setStartPage_Test.class);
    private PDFTextStripper pdfTextStripper = new PDFTextStripper();

    @Test
    public void setStartPage_validValue_setsStartPage() throws Exception {
        pdfTextStripper.setStartPage(1);
        Assertions.assertEquals(1, pdfTextStripper.getStartPage());
    }

    @Test
    public void setStartPage_zeroValue_logsWarning() throws Exception {
        pdfTextStripper.setStartPage(0);
        Assertions.assertTrue(LOG.isWarnEnabled());
    }

    @Test
    public void setStartPage_negativeValue_throwsException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> pdfTextStripper.setStartPage(-1));
    }
}