package org.apache.pdfbox.pdmodel;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDPageContentStream;

public class PDAbstractContentStream_setStrokingColor_3_Test {

    @Test
    void setStrokingColor_invalidGrayValue_lessThanZero_throwsIllegalArgumentException() {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = null;
        try {
            instance = new PDPageContentStream(_doc_instance, _page_instance);
            final PDAbstractContentStream finalInstance = instance;
            float g = -0.1f;
            Assertions.assertThrows(IllegalArgumentException.class, () -> finalInstance.setStrokingColor(g));
        } catch (IOException e) {
            Assertions.fail("IOException should not occur for this test scenario: " + e.getMessage());
        } finally {
            try {
                if (instance != null) {
                    instance.close();
                }
                _doc_instance.close();
            } catch (IOException e) {
                // Ignore, or log if necessary, as this is cleanup
            }
        }
    }

    @Test
    void setStrokingColor_invalidGrayValue_greaterThanOne_throwsIllegalArgumentException() {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = null;
        try {
            instance = new PDPageContentStream(_doc_instance, _page_instance);
            final PDAbstractContentStream finalInstance = instance;
            float g = 1.1f;
            Assertions.assertThrows(IllegalArgumentException.class, () -> finalInstance.setStrokingColor(g));
        } catch (IOException e) {
            Assertions.fail("IOException should not occur for this test scenario: " + e.getMessage());
        } finally {
            try {
                if (instance != null) {
                    instance.close();
                }
                _doc_instance.close();
            } catch (IOException e) {
                // Ignore, or log if necessary, as this is cleanup
            }
        }
    }

    @Test
    void setStrokingColor_validGrayValue_zero_noException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = null;
        try {
            instance = new PDPageContentStream(_doc_instance, _page_instance);
            final PDAbstractContentStream finalInstance = instance;
            float g = 0.0f;
            Assertions.assertDoesNotThrow(() -> finalInstance.setStrokingColor(g));
        } finally {
            try {
                if (instance != null) {
                    instance.close();
                }
                _doc_instance.close();
            } catch (IOException e) {
                // Ignore, or log if necessary, as this is cleanup
            }
        }
    }

    @Test
    void setStrokingColor_validGrayValue_one_noException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = null;
        try {
            instance = new PDPageContentStream(_doc_instance, _page_instance);
            final PDAbstractContentStream finalInstance = instance;
            float g = 1.0f;
            Assertions.assertDoesNotThrow(() -> finalInstance.setStrokingColor(g));
        } finally {
            try {
                if (instance != null) {
                    instance.close();
                }
                _doc_instance.close();
            } catch (IOException e) {
                // Ignore, or log if necessary, as this is cleanup
            }
        }
    }

    @Test
    void setStrokingColor_validGrayValue_midRange_noException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = null;
        try {
            instance = new PDPageContentStream(_doc_instance, _page_instance);
            final PDAbstractContentStream finalInstance = instance;
            float g = 0.5f;
            Assertions.assertDoesNotThrow(() -> finalInstance.setStrokingColor(g));
        } finally {
            try {
                if (instance != null) {
                    instance.close();
                }
                _doc_instance.close();
            } catch (IOException e) {
                // Ignore, or log if necessary, as this is cleanup
            }
        }
    }
}