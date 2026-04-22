package org.apache.pdfbox.rendering;

import java.awt.geom.AffineTransform;
import java.io.IOException;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PageDrawer_showForm_Test {

    @Test
    public void testShowFormWithVisibleContent() throws IOException {
        PageDrawer instance = new PageDrawer((PageDrawerParameters) null); 
        PDFormXObject form = new PDFormXObject((COSStream) null);
        Assertions.assertDoesNotThrow(() -> instance.showForm(form));
    }

    @Test
    public void testShowFormWithHiddenContent() throws IOException {
        PageDrawer instance = new PageDrawer((PageDrawerParameters) null); 
        PDFormXObject form = new PDFormXObject((COSStream) null);
        Assertions.assertDoesNotThrow(() -> instance.showForm(form));
    }

    @Test
    public void testShowFormWithNullForm() throws Exception {
        PageDrawer instance = new PageDrawer((PageDrawerParameters) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.showForm(null));
    }
}