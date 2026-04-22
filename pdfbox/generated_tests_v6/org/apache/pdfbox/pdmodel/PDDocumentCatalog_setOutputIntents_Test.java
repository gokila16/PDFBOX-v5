package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.graphics.color.PDOutputIntent;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDocumentCatalog_setOutputIntents_Test {

    private PDDocumentCatalog root = new PDDocumentCatalog(new PDDocument());

    @Test
    public void setOutputIntents_happyPath() throws Exception {
        List<PDOutputIntent> outputIntents = new ArrayList<>();
        PDOutputIntent intent1 = new PDOutputIntent(new PDDocument(), (InputStream) null); // Provide construction details
        PDOutputIntent intent2 = new PDOutputIntent(new PDDocument(), (InputStream) null); // Provide construction details
        outputIntents.add(intent1);
        outputIntents.add(intent2);
        root.setOutputIntents(outputIntents);
        Assertions.assertEquals(2, root.getItem(COSName.OUTPUT_INTENTS).size());
    }

    @Test
    public void setOutputIntents_emptyList() throws Exception {
        List<PDOutputIntent> outputIntents = new ArrayList<>();
        root.setOutputIntents(outputIntents);
        Assertions.assertTrue(root.getItem(COSName.OUTPUT_INTENTS).isEmpty());
    }

    @Test
    public void setOutputIntents_nullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> root.setOutputIntents(null));
    }
}