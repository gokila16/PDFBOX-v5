package org.apache.pdfbox.pdmodel.graphics.pattern;

import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.ResourceCache;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAbstractPattern_create_Test {

    private static final int TYPE_TILING_PATTERN = 1;
    private static final int TYPE_SHADING_PATTERN = 2;

    @Test
    public void createTilingPatternTest() throws IOException {
        COSDictionary dictionary = new COSDictionary();
        dictionary.setEmbeddedInt(COSName.PATTERN_TYPE, COSName.PATTERN_TYPE, TYPE_TILING_PATTERN);
        ResourceCache resourceCache = (ResourceCache) null; // TODO: parameter could not be resolved
        PDAbstractPattern pattern = PDAbstractPattern.create(dictionary, resourceCache);
        Assertions.assertNotNull(pattern);
        Assertions.assertTrue(pattern instanceof PDTilingPattern);
    }

    @Test
    public void createShadingPatternTest() throws IOException {
        COSDictionary dictionary = new COSDictionary();
        dictionary.setEmbeddedInt(COSName.PATTERN_TYPE, COSName.PATTERN_TYPE, TYPE_SHADING_PATTERN);
        ResourceCache resourceCache = (ResourceCache) null; // TODO: parameter could not be resolved
        PDAbstractPattern pattern = PDAbstractPattern.create(dictionary, resourceCache);
        Assertions.assertNotNull(pattern);
        Assertions.assertTrue(pattern instanceof PDShadingPattern);
    }

    @Test
    public void createUnknownPatternTypeTest() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        dictionary.setEmbeddedInt(COSName.PATTERN_TYPE, COSName.PATTERN_TYPE, -1);
        ResourceCache resourceCache = (ResourceCache) null; // TODO: parameter could not be resolved
        Assertions.assertThrows(IOException.class, () -> PDAbstractPattern.create(dictionary, resourceCache));
    }
}