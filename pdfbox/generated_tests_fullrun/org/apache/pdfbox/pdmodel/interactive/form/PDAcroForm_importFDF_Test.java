package org.apache.pdfbox.pdmodel.interactive.form;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.fdf.FDFCatalog;
import org.apache.pdfbox.pdmodel.fdf.FDFDictionary;
import org.apache.pdfbox.pdmodel.fdf.FDFDocument;
import org.apache.pdfbox.pdmodel.fdf.FDFField;

public class PDAcroForm_importFDF_Test {

    @Test
    void importFDF_nullFDFDocument_throwsNullPointerException() {
        PDDocument pdDoc = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(pdDoc);

        Assertions.assertThrows(NullPointerException.class, () -> acroForm.importFDF((FDFDocument) null));
    }

    @Test
    void importFDF_fdfCatalogIsNull_throwsNullPointerException() {
        PDDocument pdDoc = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(pdDoc);
        
        // Configure fdf such that fdf.getCatalog() returns null.
        FDFDocument fdf = new FDFDocument() {
            @Override
            public FDFCatalog getCatalog() {
                return null;
            }
        };

        Assertions.assertThrows(NullPointerException.class, () -> acroForm.importFDF(fdf));
    }

    @Test
    void importFDF_fdfDictionaryIsNull_throwsNullPointerException() {
        PDDocument pdDoc = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(pdDoc);
        
        // Configure catalog such that catalog.getFDF() returns null.
        FDFCatalog catalog = new FDFCatalog() {
            @Override
            public FDFDictionary getFDF() {
                return null;
            }
        };
        // Configure fdf such that fdf.getCatalog() returns catalog.
        FDFDocument fdf = new FDFDocument() {
            @Override
            public FDFCatalog getCatalog() {
                return catalog;
            }
        };

        Assertions.assertThrows(NullPointerException.class, () -> acroForm.importFDF(fdf));
    }

    @Test
    void importFDF_fdfFieldsIsNull_doesNothing() throws Exception {
        PDDocument pdDoc = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(pdDoc);
        
        // Configure dictionary such that dictionary.getFields() returns null.
        FDFDictionary dictionary = new FDFDictionary() {
            @Override
            public List<FDFField> getFields() {
                return null;
            }
        };
        // Configure catalog such that catalog.getFDF() returns dictionary.
        FDFCatalog catalog = new FDFCatalog() {
            @Override
            public FDFDictionary getFDF() {
                return dictionary;
            }
        };
        // Configure fdf such that fdf.getCatalog() returns catalog.
        FDFDocument fdf = new FDFDocument() {
            @Override
            public FDFCatalog getCatalog() {
                return catalog;
            }
        };

        Assertions.assertDoesNotThrow(() -> acroForm.importFDF(fdf));
    }

    @Test
    void importFDF_fdfFieldsIsEmpty_doesNothing() throws Exception {
        PDDocument pdDoc = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(pdDoc);
        
        List<FDFField> emptyList = new ArrayList<>();
        // Configure dictionary such that dictionary.getFields() returns emptyList.
        FDFDictionary dictionary = new FDFDictionary() {
            @Override
            public List<FDFField> getFields() {
                return emptyList;
            }
        };
        // Configure catalog such that catalog.getFDF() returns dictionary.
        FDFCatalog catalog = new FDFCatalog() {
            @Override
            public FDFDictionary getFDF() {
                return dictionary;
            }
        };
        // Configure fdf such that fdf.getCatalog() returns catalog.
        FDFDocument fdf = new FDFDocument() {
            @Override
            public FDFCatalog getCatalog() {
                return catalog;
            }
        };

        Assertions.assertDoesNotThrow(() -> acroForm.importFDF(fdf));
    }
}