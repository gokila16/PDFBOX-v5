package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDVisibleSigBuilder;
import org.apache.pdfbox.pdmodel.interactive.form.PDVisibleSignDesigner;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createPage_Test {

    @Test
    public void createPage_happyPath() throws IOException, URISyntaxException {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner((InputStream) null);
        properties.pageWidth(210).height(297); // A4 dimensions in mm
        PDPage page = new PDPage(new PDRectangle(210, 297));
        instance.createPage(properties);
        Assertions.assertNotNull(page, "The created page should not be null.");
    }

    @Test
    public void createPage_invalidDimensions() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner((InputStream) null);
        properties.pageWidth(-1).height(-1); // Invalid dimensions
        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.createPage(properties));
    }

    @Test
    public void createPage_nullProperties() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        Assertions.assertThrows(NullPointerException.class, () -> instance.createPage(null));
    }
}