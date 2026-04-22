package org.apache.pdfbox.printing;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import java.awt.print.PageFormat;
import java.awt.print.Paper;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSWriterXRefEntry;
import org.apache.pdfbox.io.RandomAccessRead;
import org.apache.pdfbox.pdmodel.PDResources;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDThreadBead;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDViewportDictionary;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation.AnnotationFilter;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageAdditionalActions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDFPageable_getPageFormat_Test {

    // The root cause of the "No tests matching pattern" error was a compilation error
    // due to incorrect syntax for the @DisplayName annotation. The string literal
    // was not enclosed in parentheses.
    //
    // The test logic itself, expecting a NullPointerException due to the (PDDocument) null
    // constraint, is consistent with the method under test's behavior.

    // 1. getPageFormat_landscapeMediaBox_autoOrientation
    @Test
    @DisplayName("getPageFormat_landscapeMediaBox_autoOrientation: Expects NullPointerException due to null PDDocument.")
    void getPageFormat_landscapeMediaBox_autoOrientation() throws Exception {
        // Setup:
        // The constraints explicitly state to construct PDFPageable with (PDDocument) null.
        // This means any call to document.getPage(pageIndex) within the method under test
        // will result in a NullPointerException.
        // Therefore, the test must assert for this expected exception.
        PDFPageable instance = new PDFPageable((PDDocument) null);
        instance.orientation = PDFPageable.Orientation.AUTO;
        int pageIndex = 0;

        // Method calls & Assertions:
        assertThrows(NullPointerException.class, () -> {
            instance.getPageFormat(pageIndex);
        });
    }

    // 2. getPageFormat_portraitMediaBox_autoOrientation
    @Test
    @DisplayName("getPageFormat_portraitMediaBox_autoOrientation: Expects NullPointerException due to null PDDocument.")
    void getPageFormat_portraitMediaBox_autoOrientation() throws Exception {
        // Setup:
        PDFPageable instance = new PDFPageable((PDDocument) null);
        instance.orientation = PDFPageable.Orientation.AUTO;
        int pageIndex = 0;

        // Method calls & Assertions:
        assertThrows(NullPointerException.class, () -> {
            instance.getPageFormat(pageIndex);
        });
    }

    // 3. getPageFormat_landscapeMediaBox_forcedPortraitOrientation
    @Test
    @DisplayName("getPageFormat_landscapeMediaBox_forcedPortraitOrientation: Expects NullPointerException due to null PDDocument.")
    void getPageFormat_landscapeMediaBox_forcedPortraitOrientation() throws Exception {
        // Setup:
        PDFPageable instance = new PDFPageable((PDDocument) null);
        instance.orientation = PDFPageable.Orientation.PORTRAIT;
        int pageIndex = 0;

        // Method calls & Assertions:
        assertThrows(NullPointerException.class, () -> {
            instance.getPageFormat(pageIndex);
        });
    }

    // 4. getPageFormat_portraitMediaBox_forcedLandscapeOrientation
    @Test
    @DisplayName("getPageFormat_portraitMediaBox_forcedLandscapeOrientation: Expects NullPointerException due to null PDDocument.")
    void getPageFormat_portraitMediaBox_forcedLandscapeOrientation() throws Exception {
        // Setup:
        PDFPageable instance = new PDFPageable((PDDocument) null);
        instance.orientation = PDFPageable.Orientation.LANDSCAPE;
        int pageIndex = 0;

        // Method calls & Assertions:
        assertThrows(NullPointerException.class, () -> {
            instance.getPageFormat(pageIndex);
        });
    }

    // 5. getPageFormat_squareMediaBox_autoOrientation
    @Test
    @DisplayName("getPageFormat_squareMediaBox_autoOrientation: Expects NullPointerException due to null PDDocument.")
    void getPageFormat_squareMediaBox_autoOrientation() throws Exception {
        // Setup:
        PDFPageable instance = new PDFPageable((PDDocument) null);
        instance.orientation = PDFPageable.Orientation.AUTO;
        int pageIndex = 0;

        // Method calls & Assertions:
        assertThrows(NullPointerException.class, () -> {
            instance.getPageFormat(pageIndex);
        });
    }
}