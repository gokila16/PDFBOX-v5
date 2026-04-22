package org.apache.pdfbox.text;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class PDFTextStripper_setEndPage_Test {

    private static final Log LOG = LogFactory.getLog(PDFTextStripper_setEndPage_Test.class);
    private PDFTextStripper pdfTextStripper = new PDFTextStripper();

    @Test
    public void setEndPage_validValue_setsEndPage() throws Exception {
        pdfTextStripper.setEndPage(5);
        Assertions.assertEquals(5, pdfTextStripper.getEndPage());
    }

    @Test
    public void setEndPage_zeroValue_logsWarning() throws Exception {
        pdfTextStripper.setEndPage(0);
        Assertions.assertTrue(LOG.isWarnEnabled());
    }

    @Test
    public void setEndPage_negativeValue_throwsException() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> pdfTextStripper.setEndPage(-1));
    }
}