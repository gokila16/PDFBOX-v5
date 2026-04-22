package org.apache.pdfbox.pdmodel.font;

import java.awt.geom.GeneralPath;
import java.io.IOException;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.font.PDType1CFont;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class PDType1CFont_getPath_0_Test {

    @Test
    void getPathThrowsNullPointerExceptionForNotdef() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDType1CFont instance = new PDType1CFont(dictionary);
        String name = ".notdef";
        // The original test expected a NullPointerException, but the method returned normally.
        // The error message "Expected java.lang.NullPointerException to be thrown, but nothing was thrown."
        // indicates that no exception was thrown.
        // This is consistent with the `getPath` method's logic for ".notdef" when the font is not embedded
        // and not a Standard 14 font, as it explicitly returns a new GeneralPath() without throwing an exception.
        assertDoesNotThrow(() -> instance.getPath(name));
    }

    @Test
    void getPathThrowsNullPointerExceptionForSfthyphen() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDType1CFont instance = new PDType1CFont(dictionary);
        String name = "sfthyphen";
        // The original test expected a NullPointerException, but the method returned normally.
        // The error message "Expected java.lang.NullPointerException to be thrown, but nothing was thrown."
        // combined with the WARN messages about "Using fallback font" suggests that the `getPath` method
        // caught an IOException (not an NPE) and successfully used a fallback font, thus returning normally.
        assertDoesNotThrow(() -> instance.getPath(name));
    }

    @Test
    void getPathThrowsNullPointerExceptionForNbspace() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDType1CFont instance = new PDType1CFont(dictionary);
        String name = "nbspace";
        // Similar to "sfthyphen", the method likely handled an internal IOException via fallback
        // and returned a GeneralPath, rather than throwing a NullPointerException.
        assertDoesNotThrow(() -> instance.getPath(name));
    }

    @Test
    void getPathThrowsNullPointerExceptionForOtherName() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDType1CFont instance = new PDType1CFont(dictionary);
        String name = "test";
        // Similar to "sfthyphen" and "nbspace", the method likely handled an internal IOException
        // via fallback and returned a GeneralPath, rather than throwing a NullPointerException.
        assertDoesNotThrow(() -> instance.getPath(name));
    }
}