package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.awt.geom.AffineTransform;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.interactive.form.PDVisibleSignDesigner;

public class PDFTemplateCreator_buildPDF_Test {

    @Test
    public void buildPDF_happyPath() throws IOException, URISyntaxException {
        PDFTemplateCreator instance = new PDFTemplateCreator((PDFTemplateBuilder) null);
        File file = new File(getClass().getClassLoader().getResource("input/FC60_Times.pdf").toURI());
        InputStream inputStream = new java.io.FileInputStream(file);
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner(inputStream);
        InputStream result = instance.buildPDF(properties);
        Assertions.assertNotNull(result);
    }

    @Test
    public void buildPDF_nullProperties() throws Exception {
        PDFTemplateCreator instance = new PDFTemplateCreator((PDFTemplateBuilder) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.buildPDF(null));
    }

    @Test
    public void buildPDF_emptyInputStream() throws Exception {
        PDFTemplateCreator instance = new PDFTemplateCreator((PDFTemplateBuilder) null);
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner(new ByteArrayInputStream(new byte[0]));
        Assertions.assertThrows(IOException.class, () -> instance.buildPDF(properties));
    }
}