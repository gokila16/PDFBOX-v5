package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.imageio.ImageIO;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDVisibleSignDesigner_zoom_Test {

    @Test
    public void zoomPositivePercent() throws IOException, URISyntaxException {
        InputStream inputStream = new BufferedInputStream(new FileInputStream(new File(getClass().getClassLoader().getResource("path/to/your/test/image.png").toURI())));
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(inputStream);
        instance.zoom(50.0f);
        int expectedWidth = /* expected width after zooming */;
        int expectedHeight = /* expected height after zooming */;
        Assertions.assertEquals(expectedWidth, instance.getImageWidth());
        Assertions.assertEquals(expectedHeight, instance.getImageHeight());
    }

    @Test
    public void zoomNegativePercent() throws IOException, URISyntaxException {
        InputStream inputStream = new BufferedInputStream(new FileInputStream(new File(getClass().getClassLoader().getResource("path/to/your/test/image.png").toURI())));
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner(inputStream);
        instance.zoom(-50.0f);
        int expectedWidth = /* expected width after zooming */;
        int expectedHeight = /* expected height after zooming */;
        Assertions.assertEquals(expectedWidth, instance.getImageWidth());
        Assertions.assertEquals(expectedHeight, instance.getImageHeight());
    }

    @Test
    public void zoomNullInput() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.zoom((Float) null));
    }
}