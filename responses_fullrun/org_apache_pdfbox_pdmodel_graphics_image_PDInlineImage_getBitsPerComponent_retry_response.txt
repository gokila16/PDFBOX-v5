package org.apache.pdfbox.pdmodel.graphics.image;

import java.util.Collections;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDResources; // Added import for PDResources
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PDInlineImage_getBitsPerComponent_Test {

    @Test
    void getBitsPerComponent_isStencilTrue_returnsOne() throws Exception {
        // Setup
        COSDictionary parameters = new COSDictionary();
        List<COSName> filters = Collections.emptyList();
        // The constructor expects byte[] for inline data, not an InputStream
        // The third argument expects PDResources, not List<COSName>
        PDInlineImage pdInlineImage = new PDInlineImage(parameters, new byte[0], new PDResources());
        pdInlineImage.setStencil(true);

        // Method calls
        int actual = pdInlineImage.getBitsPerComponent();

        // Assertions
        assertEquals(1, actual);
    }

    @Test
    void getBitsPerComponent_isStencilFalse_bpcPresent_returnsBpcValue() throws Exception {
        // Setup
        COSDictionary parameters = new COSDictionary();
        parameters.setInt(COSName.BPC, 8);
        List<COSName> filters = Collections.emptyList();
        // The constructor expects byte[] for inline data, not an InputStream
        // The third argument expects PDResources, not List<COSName>
        PDInlineImage pdInlineImage = new PDInlineImage(parameters, new byte[0], new PDResources());
        pdInlineImage.setStencil(false);

        // Method calls
        int actual = pdInlineImage.getBitsPerComponent();

        // Assertions
        assertEquals(8, actual);
    }

    @Test
    void getBitsPerComponent_isStencilFalse_bitsPerComponentPresent_returnsBitsPerComponentValue() throws Exception {
        // Setup
        COSDictionary parameters = new COSDictionary();
        parameters.setInt(COSName.BITS_PER_COMPONENT, 4);
        List<COSName> filters = Collections.emptyList();
        // The constructor expects byte[] for inline data, not an InputStream
        // The third argument expects PDResources, not List<COSName>
        PDInlineImage pdInlineImage = new PDInlineImage(parameters, new byte[0], new PDResources());
        pdInlineImage.setStencil(false);

        // Method calls
        int actual = pdInlineImage.getBitsPerComponent();

        // Assertions
        assertEquals(4, actual);
    }

    @Test
    void getBitsPerComponent_isStencilFalse_noBpcOrBitsPerComponent_returnsDefaultNegativeOne() throws Exception {
        // Setup
        COSDictionary parameters = new COSDictionary();
        List<COSName> filters = Collections.emptyList();
        // The constructor expects byte[] for inline data, not an InputStream
        // The third argument expects PDResources, not List<COSName>
        PDInlineImage pdInlineImage = new PDInlineImage(parameters, new byte[0], new PDResources());
        pdInlineImage.setStencil(false);

        // Method calls
        int actual = pdInlineImage.getBitsPerComponent();

        // Assertions
        assertEquals(-1, actual);
    }
}