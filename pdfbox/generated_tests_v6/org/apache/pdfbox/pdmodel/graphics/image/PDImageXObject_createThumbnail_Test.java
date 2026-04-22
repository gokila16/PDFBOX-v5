package org.apache.pdfbox.pdmodel.graphics.image;

import java.io.IOException;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.pdmodel.graphics.PDImageXObject;

public class PDImageXObject_createThumbnail_Test {

    @Test
    public void createThumbnail_happyPath() throws IOException {
        COSStream cosStream = new COSStream(); // TODO: Provide a valid COSStream instance
        PDStream pdStream = new PDStream(cosStream);
        PDImageXObject imageXObject = PDImageXObject.createThumbnail(cosStream);
        Assertions.assertNotNull(imageXObject);
    }

    @Test
    public void createThumbnail_invalidCOSStream() throws IOException {
        COSStream cosStream = new COSStream(); // TODO: Provide an invalid COSStream instance
        PDStream pdStream = new PDStream(cosStream);
        Assertions.assertThrows(IOException.class, () -> PDImageXObject.createThumbnail(cosStream));
    }

    @Test
    public void createThumbnail_nullInput() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> PDImageXObject.createThumbnail((COSStream) null));
    }
}