package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDVisibleSigProperties_buildSignature_Test {

    @Test
    public void happyPathBuildSignature() throws IOException, URISyntaxException {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        PDVisibleSignDesigner designer = new PDVisibleSignDesigner(); // Corrected line
        PDVisibleSigBuilder builder = new PDVisibleSigBuilder();
        PDFTemplateCreator creator = new PDFTemplateCreator(builder);
        InputStream pdfStream = creator.buildPDF(designer); // Corrected line
        instance.setVisibleSignature(pdfStream);
        Assertions.assertNotNull(pdfStream);
    }

    @Test
    public void ioExceptionDuringBuildPDF() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        PDVisibleSignDesigner designer = new PDVisibleSignDesigner(); // Corrected line
        PDVisibleSigBuilder builder = new PDVisibleSigBuilder();
        PDFTemplateCreator creator = new PDFTemplateCreator(builder);
        Assertions.assertThrows(IOException.class, () -> creator.buildPDF(designer)); // Corrected line
    }

    @Test
    public void nullPdVisibleSignature() throws Exception {
        PDVisibleSigProperties instance = new PDVisibleSigProperties();
        PDVisibleSignDesigner designer = new PDVisibleSignDesigner(); // Corrected line
        PDVisibleSigBuilder builder = new PDVisibleSigBuilder();
        PDFTemplateCreator creator = new PDFTemplateCreator(builder);
        Assertions.assertThrows(NullPointerException.class, () -> creator.buildPDF(null)); // Corrected line
    }
}