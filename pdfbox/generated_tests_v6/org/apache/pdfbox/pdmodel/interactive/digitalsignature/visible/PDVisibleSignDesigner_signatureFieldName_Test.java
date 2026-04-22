package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDVisibleSignDesigner_signatureFieldName_Test {

    @Test
    public void happyPath_signatureFieldName() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        PDVisibleSignDesigner result = instance.signatureFieldName("test");
        Assertions.assertNotNull(result);
    }

    @Test
    public void edgeCase_emptySignatureFieldName() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        PDVisibleSignDesigner result = instance.signatureFieldName("");
        Assertions.assertNotNull(result);
    }

    @Test
    public void expectedException_nullSignatureFieldName() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.signatureFieldName((String) null));
    }
}