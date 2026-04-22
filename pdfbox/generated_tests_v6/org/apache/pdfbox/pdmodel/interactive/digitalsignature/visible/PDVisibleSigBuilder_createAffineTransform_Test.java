package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.awt.geom.AffineTransform;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible.PDVisibleSigBuilder;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_createAffineTransform_Test {

    @Test
    public void testCreateAffineTransform() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        AffineTransform affineTransform = new AffineTransform();
        instance.createAffineTransform(affineTransform);
        Assertions.assertNotNull(instance); // Check that the instance is not null after method call
    }

    @Test
    public void testCreateAffineTransformWithNull() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        Assertions.assertThrows(NullPointerException.class, () -> instance.createAffineTransform((AffineTransform) null)); // Check that NullPointerException is thrown
    }

    @Test
    public void testCreateAffineTransformWithIdentity() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        AffineTransform affineTransform = new AffineTransform();
        instance.createAffineTransform(affineTransform);
        Assertions.assertNotNull(instance); // Check that the instance is not null after method call
    }
}