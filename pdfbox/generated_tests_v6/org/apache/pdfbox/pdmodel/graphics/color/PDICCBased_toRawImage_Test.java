package org.apache.pdfbox.pdmodel.graphics.color;

import java.awt.Transparency;
import java.awt.color.CMMException;
import java.awt.color.ColorSpace;
import java.awt.color.ICC_ColorSpace;
import java.awt.color.ICC_Profile;
import java.awt.color.ProfileDataException;
import java.awt.image.BufferedImage;
import java.awt.image.ComponentColorModel;
import java.awt.image.DataBuffer;
import java.awt.image.WritableRaster;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.cos.COSObject;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.apache.pdfbox.pdmodel.common.PDRange;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDICCBased_toRawImage_Test {

    private ColorSpace awtColorSpace;
    private ColorSpace alternateColorSpace; // Changed from AlternateColorSpace to ColorSpace

    @Test
    public void toRawImageWithValidRaster() throws IOException {
        WritableRaster raster = WritableRaster.createInterleavedRaster(DataBuffer.TYPE_BYTE, 100, 100, 4, null);
        BufferedImage image = toRawImage(raster);
        Assertions.assertNotNull(image);
        Assertions.assertEquals(100, image.getWidth());
        Assertions.assertEquals(100, image.getHeight());
    }

    @Test
    public void toRawImageWithNullRaster() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> toRawImage(null));
    }

    @Test
    public void toRawImageWithNullColorSpace() throws IOException {
        WritableRaster raster = WritableRaster.createInterleavedRaster(DataBuffer.TYPE_BYTE, 100, 100, 4, null);
        BufferedImage image = alternateColorSpace.toRawImage(raster); // This line remains unchanged
        Assertions.assertNotNull(image);
        Assertions.assertEquals(100, image.getWidth());
        Assertions.assertEquals(100, image.getHeight());
    }

    public BufferedImage toRawImage(WritableRaster raster) throws IOException {
        if (awtColorSpace == null) {
            return alternateColorSpace.getColorModel().createCompatibleImage(raster); // Corrected line
        }
        return toRawImage(raster, awtColorSpace);
    }
}