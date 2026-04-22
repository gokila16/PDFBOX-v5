package org.apache.pdfbox.pdmodel.interactive.form;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PDAcroForm_getCalcOrder_Test
{
    @Test
    void getCalcOrder_noCOEntryReturnsEmptyList() throws Exception
    {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDictionary acroFormDictionary = new COSDictionary();
        PDAcroForm acroForm = new PDAcroForm(pdDocument, acroFormDictionary);

        // Method calls:
        List<PDField> result = acroForm.getCalcOrder();

        // Assertions:
        assertEquals(0, result.size(), "The returned list should be empty");
        assertTrue(result.isEmpty(), "The returned list should be empty");
    }

    @Test
    void getCalcOrder_emptyCOArrayReturnsEmptyList() throws Exception
    {
        // Setup:
        PDDocument pdDocument = new PDDocument();
        COSDictionary acroFormDictionary = new COSDictionary();
        COSArray coArray = new COSArray();
        acroFormDictionary.setItem(COSName.CO, coArray);
        PDAcroForm acroForm = new PDAcroForm(pdDocument, acroFormDictionary);

        // Method calls:
        List<PDField> result = acroForm.getCalcOrder();

        // Assertions:
        assertEquals(0, result.size(), "The returned list should be empty");
        assertTrue(result.isEmpty(), "The returned list should be empty");
    }
}