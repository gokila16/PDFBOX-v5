package org.apache.pdfbox.pdmodel.common;

import java.io.IOException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.common.PDPageLabels;

public class PDPageLabels_getLabelsByPageIndices_Test {

    @Test
    public void happyPathTest() throws IOException {
        PDPageLabels instance = new PDPageLabels((PDDocument) null);
        String[] result = instance.getLabelsByPageIndices();
        Assertions.assertArrayEquals(new String[]{"Label1", "Label2", "Label3"}, result);
    }

    @Test
    public void edgeCaseTest() throws IOException {
        PDPageLabels instance = new PDPageLabels((PDDocument) null);
        String[] result = instance.getLabelsByPageIndices();
        Assertions.assertArrayEquals(new String[]{}, result);
    }

    @Test
    public void nullDocumentTest() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> new PDPageLabels((PDDocument) null));
    }
}