package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.awt.geom.AffineTransform;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.graphics.image.LosslessFactory;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.pdmodel.interactive.digitalsignature.PDSignature;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDSignatureField;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDVisibleSigBuilder_createHolderForm_Test {

    private static final Log LOG = LogFactory.getLog(PDVisibleSigBuilder_createHolderForm_Test.class);
    private PDVisibleSigBuilder instance;
    private PDVisibleSigBuilder pdfStructure;

    @BeforeEach
    public void setUp() {
        instance = new PDVisibleSigBuilder();
        pdfStructure = new PDVisibleSigBuilder(); // Assuming pdfStructure is an instance of PDVisibleSigBuilder
    }

    @Test
    public void createHolderForm_happyPath() throws Exception {
        PDResources holderFormResources = new PDResources();
        PDStream holderFormStream = new PDStream((PDDocument) null);
        PDRectangle bbox = new PDRectangle();
        
        instance.createHolderForm(holderFormResources, holderFormStream, bbox);
        
        assertNotNull(instance.getHolderForm(), "Holder form should not be null after creation");
    }

    @Test
    public void createHolderForm_nullResources() throws Exception {
        PDStream holderFormStream = new PDStream((PDDocument) null);
        PDRectangle bbox = new PDRectangle();
        
        assertThrows(NullPointerException.class, () -> instance.createHolderForm(null, holderFormStream, bbox));
    }

    @Test
    public void createHolderForm_nullStream() throws Exception {
        PDResources holderFormResources = new PDResources();
        PDRectangle bbox = new PDRectangle();
        
        assertThrows(NullPointerException.class, () -> instance.createHolderForm(holderFormResources, null, bbox));
    }
}