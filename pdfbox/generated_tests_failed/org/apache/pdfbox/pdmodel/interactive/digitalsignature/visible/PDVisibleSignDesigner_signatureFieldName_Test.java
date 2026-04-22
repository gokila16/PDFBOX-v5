package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.io.InputStream;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;

public class PDVisibleSignDesigner_signatureFieldName_Test {

    @Test
    void setsSignatureFieldNameAndReturnsThis() throws Exception {
        // Setup
        // The previous error was a NullPointerException because ImageIO.read(InputStream)
        // returned null when given an InputStream to an empty file. This null BufferedImage
        // was then passed to setImage, which tried to call getHeight() on it.
        // To fix this, we directly provide a valid, non-null BufferedImage to the constructor
        // using the constructor PDVisibleSignDesigner(BufferedImage image), bypassing the
        // InputStream path that caused the issue.
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(new BufferedImage(1, 1, BufferedImage.TYPE_INT_RGB));
        String signatureFieldName = "test";

        // Method calls
        PDVisibleSignDesigner result = instance.signatureFieldName(signatureFieldName);

        // Assertions
        Assertions.assertSame(instance, result);
    }
}