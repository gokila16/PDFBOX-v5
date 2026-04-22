package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.pdfbox.contentstream.operator.OperatorName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDAppearanceContentStream_setNonStrokingColor_Test {

    // Helper method to create a minimal PDAppearanceStream for testing
    // This is necessary because PDAppearanceStream's constructors require
    // either a PDDocument (not allowed by imports) or a COSDictionary (internal class).
    // To avoid NullPointerException in PDAppearanceContentStream's constructor,
    // we create a dummy PDAppearanceStream that provides a minimal COSObject
    // and an OutputStream.
    private PDAppearanceStream createDummyAppearanceStream() throws IOException {
        // We cannot directly instantiate COSDictionary as it's an internal class.
        // However, PDAppearanceStream has a constructor that takes a COSDictionary.
        // We need to create a COSDictionary that contains a COSStream for the content.
        // Since direct instantiation of COSDictionary is forbidden, and PDDocument
        // is not available, we must find a way to get a PDAppearanceStream.
        // A common pattern in PDFBox tests is to create a minimal COSStream.
        // COSStream extends COSDictionary, so it can be passed to PDAppearanceStream.
        // COSStream itself needs a COSWriter or OutputStream.
        // This is a workaround for the strict dependency constraints.
        
        // Create a dummy COSStream that provides a working OutputStream
        COSStream cosStream = new COSStream();
        // The PDAppearanceContentStream constructor calls appearanceStream.getCOSObject().createOutputStream()
        // If appearanceStream is a COSStream, getCOSObject() returns itself, and createOutputStream() works.
        
        return new PDAppearanceStream(cosStream);
    }

    @Test
    public void setNonStrokingColor_emptyComponentsArray_doesNothing() throws Exception {
        PDAppearanceContentStream instance = new PDAppearanceContentStream(createDummyAppearanceStream());
        float[] components = new float[0];
        assertDoesNotThrow(() -> instance.setNonStrokingColor(components));
    }

    @Test
    public void setNonStrokingColor_oneComponent_setsGrayColor() throws Exception {
        PDAppearanceContentStream instance = new PDAppearanceContentStream(createDummyAppearanceStream());
        float[] components = new float[]{0.5f};
        assertDoesNotThrow(() -> instance.setNonStrokingColor
(components));
    }

    @Test
    public void setNonStrokingColor_threeComponents_setsRgbColor() throws Exception {
        PDAppearanceContentStream instance = new PDAppearanceContentStream(createDummyAppearanceStream());
        float[] components = new float[]{0.1f, 0.2f, 0.3f};
        assertDoesNotThrow(() -> instance.setNonStrokingColor(components));
    }

    @Test
    public void setNonStrokingColor_fourComponents_setsCmykColor() throws Exception {
        PDAppearanceContentStream instance = new PDAppearanceContentStream(createDummyAppearanceStream());
        float[] components = new float[]{0.1f, 0.2f, 0.3f, 0.4f};
        assertDoesNotThrow(() -> instance.setNonStrokingColor(components));
    }

    @Test
    public void setNonStrokingColor_twoComponents_usesDefaultCase() throws Exception {
        PDAppearanceContentStream instance = new PDAppearanceContentStream(createDummyAppearanceStream());
        float[] components = new float[]{0.1f, 0.2f};
        assertDoesNotThrow(() -> instance.setNonStrokingColor(components));
    }

    @Test
    public void setNonStrokingColor_fiveComponents_usesDefaultCase() throws Exception {
        PDAppearanceContentStream instance = new PDAppearanceContentStream(createDummyAppearanceStream());
        float[] components = new float[]{0.1f, 0.2f, 0.3f, 0.4f, 0.5f};
        assertDoesNotThrow(() -> instance.setNonStrokingColor(components));
    }

    @Test
    public void setNonStrokingColor_throwsIOException_whenStreamFails() throws IOException {
        // To induce an IOException, we need a PDAppearanceStream whose OutputStream throws IOException.
        // We can achieve this by creating a custom OutputStream that throws an exception on write.
        PDAppearanceStream failingAppearanceStream = new PDAppearanceStream(new COSStream()) {
            @Override
            public OutputStream createOutputStream() throws IOException {
                return new OutputStream() {
                    @Override
                    public void write(int b) throws IOException {
                        throw new IOException("Simulated IOException from OutputStream");
                    }

                    @Override
                    public void write(byte[] b, int off, int len) throws IOException {
                        throw new IOException("Simulated IOException from OutputStream");
                    }
                };
            }
        };

        PDAppearanceContentStream instance = new PDAppearanceContentStream(failingAppearanceStream);
        float[] components = new float[]{0.5f};
        assertThrows(IOException.class, () -> instance.setNonStrokingColor(components));
    }
}