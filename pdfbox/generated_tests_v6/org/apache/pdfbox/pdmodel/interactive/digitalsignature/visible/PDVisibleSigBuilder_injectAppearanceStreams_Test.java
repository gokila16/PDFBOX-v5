package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.io.IOException;
import java.io.OutputStream;
import java.io.InputStream;
import java.util.List;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDVisibleSignDesigner;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDVisibleSigBuilder_injectAppearanceStreams_Test {

    @Test
    public void injectAppearanceStreams_happyPath() throws IOException {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDStream holderFormStream = new PDStream((OutputStream) null);
        PDStream innerFormStream = new PDStream((OutputStream) null);
        PDStream imageFormStream = new PDStream((OutputStream) null);
        COSName imageFormName = new COSName("test");
        COSName imageName = new COSName("test");
        COSName innerFormName = new COSName("test");
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner((InputStream) null);
        
        instance.injectAppearanceStreams(holderFormStream, innerFormStream, imageFormStream, imageFormName, imageName, innerFormName, properties);
        
        Assertions.assertNotNull(holderFormStream.toByteArray());
        Assertions.assertNotNull(innerFormStream.toByteArray());
        Assertions.assertNotNull(imageFormStream.toByteArray());
    }

    @Test
    public void injectAppearanceStreams_nullHolderFormStream() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDStream innerFormStream = new PDStream((OutputStream) null);
        PDStream imageFormStream = new PDStream((OutputStream) null);
        COSName imageFormName = new COSName("test");
        COSName imageName = new COSName("test");
        COSName innerFormName = new COSName("test");
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner((InputStream) null);
        
        Assertions.assertThrows(NullPointerException.class, () -> 
            instance.injectAppearanceStreams(null, innerFormStream, imageFormStream, imageFormName, imageName, innerFormName, properties)
        );
    }

    @Test
    public void injectAppearanceStreams_nullInnerFormStream() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDStream holderFormStream = new PDStream((OutputStream) null);
        PDStream imageFormStream = new PDStream((OutputStream) null);
        COSName imageFormName = new COSName("test");
        COSName imageName = new COSName("test");
        COSName innerFormName = new COSName("test");
        PDVisibleSignDesigner properties = new PDVisibleSignDesigner((InputStream) null);
        
        Assertions.assertThrows(NullPointerException.class, () -> 
            instance.injectAppearanceStreams(holderFormStream, null, imageFormStream, imageFormName, imageName, innerFormName, properties)
        );
    }
}