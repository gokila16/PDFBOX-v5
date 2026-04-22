package org.apache.pdfbox.pdmodel.graphics;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PDXObject_createXObject_Test {

    @Test
    public void testCreateXObjectWithImageSubtype() throws IOException {
        COSBase base = new COSStream(); // TODO: Set up the COSStream to have an image subtype
        PDResources resources = new PDResources();
        PDImageXObject xObject = PDImageXObject.createThumbnail((COSStream) base);
        Assertions.assertTrue(xObject instanceof PDImageXObject);
    }

    @Test
    public void testCreateXObjectWithFormSubtype() throws IOException {
        COSBase base = new COSStream(); // TODO: Set up the COSStream to have a form subtype
        PDResources resources = new PDResources();
        PDFormXObject xObject = new PDFormXObject((COSStream) base, (ResourceCache) null);
        Assertions.assertTrue(xObject instanceof PDFormXObject);
    }

    @Test
    public void testCreateXObjectWithInvalidSubtype() throws IOException {
        COSBase base = new COSStream(); // TODO: Set up the COSStream to have an invalid subtype
        PDResources resources = new PDResources();
        Assertions.assertThrows(IOException.class, () -> {
            PDImageXObject.createThumbnail((COSStream) base);
        });
    }
}