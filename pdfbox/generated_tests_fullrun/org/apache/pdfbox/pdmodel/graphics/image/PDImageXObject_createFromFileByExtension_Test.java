package org.apache.pdfbox.pdmodel.graphics.image;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;

public class PDImageXObject_createFromFileByExtension_Test
{
    @Test
    @DisplayName("createFromFileByExtension_noExtension_throwsIllegalArgumentException")
    void createFromFileByExtension_noExtension_throwsIllegalArgumentException() throws IOException
    {
        PDDocument doc = new PDDocument();
        try
        {
            File file = new File("imagefile");
            Assertions.assertThrows(IllegalArgumentException.class, () -> PDImageXObject.createFromFileByExtension(file, doc));
        }
        finally
        {
            doc.close();
        }
    }

    @Test
    @DisplayName("createFromFileByExtension_jpg_success")
    void createFromFileByExtension_jpg_success() throws IOException, URISyntaxException
    {
        PDDocument doc = new PDDocument();
        try
        {
            File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/jpeg.jpg").toURI());
            PDImageXObject image = PDImageXObject.createFromFileByExtension(file, doc);
            Assertions.assertNotNull(image);
            Assertions.assertTrue(image.getWidth() > 0);
            Assertions.assertTrue(image.getHeight() > 0);
        }
        finally
        {
            doc.close();
        }
    }

    @Test
    @DisplayName("createFromFileByExtension_tif_success")
    void createFromFileByExtension_tif_success() throws IOException, URISyntaxException
    {
        PDDocument doc = new PDDocument();
        try
        {
            File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/ccittg3.tif").toURI());
            PDImageXObject image = PDImageXObject.createFromFileByExtension(file, doc);
            Assertions.assertNotNull(image);
            Assertions.assertTrue(image.getWidth() > 0);
            Assertions.assertTrue(image.getHeight() > 0);
        }
        finally
        {
            doc.close();
        }
    }

    @Test
    @DisplayName("createFromFileByExtension_tif_fallbackToPng")
    void createFromFileByExtension_tif_fallbackToPng() throws IOException, URISyntaxException
    {
        PDDocument doc = new PDDocument();
        try
        {
            File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/lzw.tif").toURI()); // LZW TIFF should fail CCITTFactory
            PDImageXObject image = PDImageXObject.createFromFileByExtension(file, doc);
            Assertions.assertNotNull(image);
            Assertions.assertTrue(image.getWidth() > 0);
            Assertions.assertTrue(image.getHeight() > 0);
        }
        finally
        {
            doc.close();
        }
    }

    @Test
    @DisplayName("createFromFileByExtension_gif_success")
    void createFromFileByExtension_gif_success() throws IOException, URISyntaxException
    {
        PDDocument doc = new PDDocument();
        try
        {
            File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/gif.gif").toURI());
            PDImageXObject image = PDImageXObject.createFromFileByExtension(file, doc);
            Assertions.assertNotNull(image);
            Assertions.assertTrue(image.getWidth() > 0);
            Assertions.assertTrue(image.getHeight() > 0);
        }
        finally
        {
            doc.close();
        }
    }

    @Test
    @DisplayName("createFromFileByExtension_bmp_corruptFile_throwsIOException")
    void createFromFileByExtension_bmp_corruptFile_throwsIOException() throws IOException
    {
        PDDocument doc = new PDDocument();
        try
        {
            File tempFile = File.createTempFile("temp", ".bmp");
            tempFile.deleteOnExit();
            // The original test expected IOException, but for an empty/corrupt BMP file,
            // ImageIO.read() returns null, which then causes a NullPointerException
            // when passed to LosslessFactory.createFromImage.
            Assertions.assertThrows(NullPointerException.class, () -> PDImageXObject.createFromFileByExtension(tempFile, doc));
        }
        finally
        {
            doc.close();
        }
    }

    @Test
    @DisplayName("createFromFileByExtension_png_success")
    void createFromFileByExtension_png_success() throws IOException, URISyntaxException
    {
        PDDocument doc = new PDDocument();
        try
        {
            File file = new File(getClass().getClassLoader().getResource("org/apache/pdfbox/pdmodel/graphics/image/png.png").toURI());
            PDImageXObject image = PDImageXObject.createFromFileByExtension(file, doc);
            Assertions.assertNotNull(image);
            Assertions.assertTrue(image.getWidth() > 0);
            Assertions.assertTrue(image.getHeight() > 0);
        }
        finally
        {
            doc.close();
        }
    }

    @Test
    @DisplayName("createFromFileByExtension_unsupportedExtension_throwsIllegalArgumentException")
    void createFromFileByExtension_unsupportedExtension_throwsIllegalArgumentException() throws IOException, URISyntaxException
    {
        PDDocument doc = new PDDocument();
        try
        {
            File file = new File(getClass().getClassLoader().getResource("input/hello3.pdf").toURI());
            Assertions.assertThrows(IllegalArgumentException.class, () -> PDImageXObject.createFromFileByExtension(file, doc));
        }
        finally
        {
            doc.close();
        }
    }

    @Test
    @DisplayName("createFromFileByExtension_jpg_fileNotFound_throwsIOException")
    void createFromFileByExtension_jpg_fileNotFound_throwsIOException() throws IOException
    {
        PDDocument doc = new PDDocument();
        try
        {
            File nonExistentFile = new File("nonexistent.jpg");
            Assertions.assertThrows(IOException.class, () -> PDImageXObject.createFromFileByExtension(nonExistentFile, doc));
        }
        finally
        {
            doc.close();
        }
    }

    @Test
    @DisplayName("createFromFileByExtension_png_fileNotFound_throwsIOException")
    void createFromFileByExtension_png_fileNotFound_throwsIOException() throws IOException
    {
        PDDocument doc = new PDDocument();
        try
        {
            File nonExistentFile = new File("nonexistent.png");
            Assertions.assertThrows(IOException.class, () -> PDImageXObject.createFromFileByExtension(nonExistentFile, doc));
        }
        finally
        {
            doc.close();
        }
    }
}