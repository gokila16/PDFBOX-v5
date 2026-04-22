package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URISyntaxException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSignDesigner_signatureImage_Test {

    @Test
    public void signatureImage_happyPath() throws IOException, URISyntaxException {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        String path = getClass().getClassLoader().getResource("validImage.png").toURI().toString();
        instance.signatureImage(path);
        Assertions.assertNotNull(instance);
    }

    @Test
    public void signatureImage_invalidPath() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        String path = "invalidPathToImage.png";
        Assertions.assertThrows(IOException.class, () -> instance.signatureImage(path));
    }

    @Test
    public void signatureImage_nullPath() throws Exception {
        PDVisibleSignDesigner instance = new PDVisibleSignDesigner((InputStream) null);
        String path = (String) null;
        Assertions.assertThrows(NullPointerException.class, () -> instance.signatureImage(path));
    }
}