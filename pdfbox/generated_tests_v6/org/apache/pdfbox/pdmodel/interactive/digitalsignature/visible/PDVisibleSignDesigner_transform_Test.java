package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.awt.geom.AffineTransform;
import java.io.InputStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSignDesigner_transform_Test {

    @Test
    public void happyPathTransform() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        AffineTransform affineTransform = new AffineTransform();
        instance.transform(affineTransform);
        Assertions.assertNotNull(instance);
        // Removed direct access to private field affineTransform
        Assertions.assertEquals(affineTransform, instance.transform(affineTransform).affineTransform);
    }

    @Test
    public void nullInputTransform() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.transform(null));
    }
}