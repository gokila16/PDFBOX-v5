package org.apache.pdfbox.pdmodel.interactive.digitalsignature.visible;

import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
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

public class PDVisibleSigBuilder_createInnerForm_Test {

    private static final Log LOG = LogFactory.getLog(PDVisibleSigBuilder_createInnerForm_Test.class);
    private PDVisibleSigBuilder pdfStructure;

    @BeforeEach
    public void setUp() {
        pdfStructure = new PDVisibleSigBuilder();
    }

    @Test
    public void createInnerForm_happyPath() throws Exception {
        PDResources innerFormResources = new PDResources();
        PDStream innerFormStream = new PDStream((PDDocument) null);
        PDRectangle bbox = new PDRectangle();

        PDFormXObject innerForm = new PDFormXObject(innerFormStream);
        innerForm.setBBox(bbox);
        pdfStructure.createInnerForm(innerFormResources, innerFormStream, bbox);

        Assertions.assertNotNull(innerForm.getResources());
    }

    @Test
    public void createInnerForm_nullInnerFormResources() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDStream innerFormStream = new PDStream((PDDocument) null);
        PDRectangle bbox = new PDRectangle();

        Assertions.assertThrows(NullPointerException.class, () -> instance.createInnerForm(null, innerFormStream, bbox));
    }

    @Test
    public void createInnerForm_nullInnerFormStream() throws Exception {
        PDVisibleSigBuilder instance = new PDVisibleSigBuilder();
        PDResources innerFormResources = new PDResources();
        PDRectangle bbox = new PDRectangle();

        Assertions.assertThrows(NullPointerException.class, () -> instance.createInnerForm(innerFormResources, null, bbox));
    }
}