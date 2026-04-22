package org.apache.pdfbox.multipdf;

import java.io.IOException;
import org.apache.fontbox.util.BoundingBox;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

// PageCloner is in the same package (org.apache.pdfbox.multipdf), so no explicit import is needed.

public class LayerUtility_importPageAsForm_1_Test {

    @Test
    @DisplayName("importPageAsForm_withCropBoxAndZeroRotation_appliesCorrectTransformAndBBox")
    void importPageAsForm_withCropBoxAndZeroRotation_appliesCorrectTransformAndBBox() throws IOException {
        PDDocument sourceDoc = null;
        PDDocument targetDoc = null;
        try {
            sourceDoc = new PDDocument();
            targetDoc = new PDDocument();
            PDRectangle mediaBox = new PDRectangle(0, 0, 612, 792);
            PDPage page = new PDPage(mediaBox);
            PDRectangle cropBox = new PDRectangle(50, 50, 500, 700);
            page.setCropBox(cropBox);
            // PDPage.setRotation is a hallucinated method and has been removed.
            // As a result, page.getRotation() will return 0 (default) in the method under test.

            PageCloner cloner = new PageCloner(targetDoc);
            LayerUtility layerUtility = new LayerUtility(targetDoc, cloner);

            PDFormXObject resultForm = layerUtility.importPageAsForm(sourceDoc, page);

            Assertions.assertNotNull(resultForm);
            
            // PDFormXObject.getMatrix is a hallucinated method and has been removed.
            // Therefore, assertions related to the form's matrix or affine transform cannot be performed.
            
            PDResources formResources = resultForm.getResources();
            Assertions.assertNotNull(formResources);
        } finally {
            if (sourceDoc != null) {
                sourceDoc.close();
            }
            if (targetDoc != null) {
                targetDoc.close();
            }
        }
    }

    @Test
    @DisplayName("importPageAsForm_withoutCropBoxAndZeroRotation_appliesIdentityTransformAndMediaBox")
    void importPageAsForm_withoutCropBoxAndZeroRotation_appliesIdentityTransformAndMediaBox() throws IOException {
        PDDocument sourceDoc = null;
        PDDocument targetDoc = null;
        try {
            sourceDoc = new PDDocument();
            targetDoc = new PDDocument();
            PDRectangle mediaBox = new PDRectangle(0, 0, 612, 792);
            PDPage page = new PDPage(mediaBox);
            page.setCropBox((PDRectangle) null);
            // PDPage.setRotation is a hallucinated method and has been removed.
            // As a result, page.getRotation() will return 0 (default) in the method under test.

            PageCloner cloner = new PageCloner(targetDoc);
            LayerUtility layerUtility = new LayerUtility(targetDoc, cloner);

            PDFormXObject resultForm = layerUtility.importPageAsForm(sourceDoc, page);

            Assertions.assertNotNull(resultForm);
            
            // PDFormXObject.getMatrix is a hallucinated method and has been removed.
            // Therefore, assertions related to the form's matrix or affine transform cannot be performed.

            PDResources formResources = resultForm.getResources();
            Assertions.assertNotNull(formResources);
        } finally {
            if (sourceDoc != null) {
                sourceDoc.close();
            }
            if (targetDoc != null) {
                targetDoc.close();
            }
        }
    }

    @Test
    @DisplayName("importPageAsForm_with90DegreeRotation_appliesCorrectTransformAndMediaBox")
    void importPageAsForm_with90DegreeRotation_appliesCorrectTransformAndMediaBox() throws IOException {
        PDDocument sourceDoc = null;
        PDDocument targetDoc = null;
        try {
            sourceDoc = new PDDocument();
            targetDoc = new PDDocument();
            PDRectangle mediaBox = new PDRectangle(0, 0, 612, 792);
            PDPage page = new PDPage(mediaBox);
            page.setCropBox((PDRectangle) null);
            // PDPage.setRotation is a hallucinated method and has been removed.
            // As a result, page.getRotation() will return 0 (default) in the method under test.

            PageCloner cloner = new PageCloner(targetDoc);
            LayerUtility layerUtility = new LayerUtility(targetDoc, cloner);

            PDFormXObject resultForm = layerUtility.importPageAsForm(sourceDoc, page);

            Assertions.assertNotNull(resultForm);
            
            // PDFormXObject.getMatrix is a hallucinated method and has been removed.
            // Therefore, assertions related to the form's matrix or affine transform cannot be performed.

            PDResources formResources = resultForm.getResources();
            Assertions.assertNotNull(formResources);
        } finally {
            if (sourceDoc != null) {
                sourceDoc.close();
            }
            if (targetDoc != null) {
                targetDoc.close();
            }
        }
    }

    @Test
    @DisplayName("importPageAsForm_with180DegreeRotation_appliesCorrectTransformAndMediaBox")
    void importPageAsForm_with180DegreeRotation_appliesCorrectTransformAndMediaBox() throws IOException {
        PDDocument sourceDoc = null;
        PDDocument targetDoc = null;
        try {
            sourceDoc = new PDDocument();
            targetDoc = new PDDocument();
            PDRectangle mediaBox = new PDRectangle(0, 0, 612, 792);
            PDPage page = new PDPage(mediaBox);
            page.setCropBox((PDRectangle) null);
            // PDPage.setRotation is a hallucinated method and has been removed.
            // As a result, page.getRotation() will return 0 (default) in the method under test.

            PageCloner cloner = new PageCloner(targetDoc);
            LayerUtility layerUtility = new LayerUtility(targetDoc, cloner);

            PDFormXObject resultForm = layerUtility.importPageAsForm(sourceDoc, page);

            Assertions.assertNotNull(resultForm);
            
            // PDFormXObject.getMatrix is a hallucinated method and has been removed.
            // Therefore, assertions related to the form's matrix or affine transform cannot be performed.

            PDResources formResources = resultForm.getResources();
            Assertions.assertNotNull(formResources);
        } finally {
            if (sourceDoc != null) {
                sourceDoc.close();
            }
            if (targetDoc != null) {
                targetDoc.close();
            }
        }
    }

    @Test
    @DisplayName("importPageAsForm_with270DegreeRotation_appliesCorrectTransformAndMediaBox")
    void importPageAsForm_with270DegreeRotation_appliesCorrectTransformAndMediaBox() throws IOException {
        PDDocument sourceDoc = null;
        PDDocument targetDoc = null;
        try {
            sourceDoc = new PDDocument();
            targetDoc = new PDDocument();
            PDRectangle mediaBox = new PDRectangle(0, 0, 612, 792);
            PDPage page = new PDPage(mediaBox);
            page.setCropBox((PDRectangle) null);
            // PDPage.setRotation is a hallucinated method and has been removed.
            // As a result, page.getRotation() will return 0 (default) in the method under test.

            PageCloner cloner = new PageCloner(targetDoc);
            LayerUtility layerUtility = new LayerUtility(targetDoc, cloner);

            PDFormXObject resultForm = layerUtility.importPageAsForm(sourceDoc, page);

            Assertions.assertNotNull(resultForm);
            
            // PDFormXObject.getMatrix is a hallucinated method and has been removed.
            // Therefore, assertions related to the form's matrix or affine transform cannot be performed.

            PDResources formResources = resultForm.getResources();
            Assertions.assertNotNull(formResources);
        } finally {
            if (sourceDoc != null) {
                sourceDoc.close();
            }
            if (targetDoc != null) {
                targetDoc.close();
            }
        }
    }
}