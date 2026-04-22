package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.fdf.FDFField;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTerminalField_getWidgets_Test
{
    @Test
    void testWithEmptyWidgetsList() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDTerminalField instance = new PDTextField(_form_instance);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        instance.setWidgets(widgets);
        COSDictionary fdfDict = new COSDictionary();
        FDFField fdfField = new FDFField(fdfDict);

        // Method calls:
        // Assertions:
        Assertions.assertDoesNotThrow(() -> instance.importFDF(fdfField)); // Ensures no exceptions for empty list
        _doc_instance.close();
    }

    @Test
    void testWithFNotNull() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDTerminalField instance = new PDTextField(_form_instance);
        COSDictionary widgetDict = new COSDictionary();
        PDAnnotationWidget widget = new PDAnnotationWidget(widgetDict);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(widget);
        instance.setWidgets(widgets);
        COSDictionary fdfDict = new COSDictionary();
        fdfDict.setInt(COSName.F, 123); // Value for fdfField.getWidgetFieldFlags()
        FDFField fdfField = new FDFField(fdfDict);

        // Method calls:
        instance.importFDF(fdfField);

        // Assertions:
        Assertions.assertEquals(123, widgetDict.getInt(COSName.F));
        Assertions.assertNull(widgetDict.getItem(COSName.SET_F)); // Ensure setF logic was skipped
        Assertions.assertNull(widgetDict.getItem(COSName.CLR_F)); // Ensure clrF logic was skipped
        _doc_instance.close();
    }

    @Test
    void testWithFNullSetFNotNullClrFNull() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDTerminalField instance = new PDTextField(_form_instance);
        COSDictionary widgetDict = new COSDictionary();
        widgetDict.setInt(COSName.F, 10); // Initial flags (binary 1010)
        PDAnnotationWidget widget = new PDAnnotationWidget(widgetDict);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(widget);
        instance.setWidgets(widgets);
        COSDictionary fdfDict = new COSDictionary();
        fdfDict.setInt(COSName.SET_F, 5); // Value for fdfField.getSetWidgetFieldFlags() (binary 0101)
        FDFField fdfField = new FDFField(fdfDict);

        // Method calls:
        instance.importFDF(fdfField);

        // Assertions:
        Assertions.assertEquals(15, widgetDict.getInt(COSName.F)); // 10 | 5 = 15
        _doc_instance.close();
    }

    @Test
    void testWithFNullSetFNullClrFNotNull() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDTerminalField instance = new PDTextField(_form_instance);
        COSDictionary widgetDict = new COSDictionary();
        widgetDict.setInt(COSName.F, 15); // Initial flags (binary 1111)
        PDAnnotationWidget widget = new PDAnnotationWidget(widgetDict);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(widget);
        instance.setWidgets(widgets);
        COSDictionary fdfDict = new COSDictionary();
        fdfDict.setInt(COSName.CLR_F, 2); // Value for fdfField.getClearWidgetFieldFlags() (binary 0010)
        FDFField fdfField = new FDFField(fdfDict);

        // Method calls:
        instance.importFDF(fdfField);

        // Assertions:
        // Initial: 15 (1111)
        // clrF = 2 (0010)
        // ~clrF (int) = -3 (...1101)
        // Result: 15 & (-3) = 13 (1101)
        Assertions.assertEquals(13, widgetDict.getInt(COSName.F));
        _doc_instance.close();
    }

    @Test
    void testWithFNullSetFNotNullClrFNotNull() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDTerminalField instance = new PDTextField(_form_instance);
        COSDictionary widgetDict = new COSDictionary();
        widgetDict.setInt(COSName.F, 10); // Initial flags (binary 1010)
        PDAnnotationWidget widget = new PDAnnotationWidget(widgetDict);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(widget);
        instance.setWidgets(widgets);
        COSDictionary fdfDict = new COSDictionary();
        fdfDict.setInt(COSName.SET_F, 5); // Value for fdfField.getSetWidgetFieldFlags() (binary 0101)
        fdfDict.setInt(COSName.CLR_F, 2); // Value for fdfField.getClearWidgetFieldFlags() (binary 0010)
        FDFField fdfField = new FDFField(fdfDict);

        // Method calls:
        instance.importFDF(fdfField);

        // Assertions:
        // Initial: 10 (1010)
        // After setF (10 | 5): 15 (1111)
        // clrF = 2 (0010)
        // ~clrF (int) = -3 (...1101)
        // After clrF (15 & -3): 13 (1101)
        Assertions.assertEquals(13, widgetDict.getInt(COSName.F));
        _doc_instance.close();
    }

    @Test
    void testWithFNullSetFNullClrFNull() throws IOException
    {
        // Setup:
        PDDocument _doc_instance = new PDDocument();
        PDAcroForm _form_instance = new PDAcroForm(_doc_instance);
        PDTerminalField instance = new PDTextField(_form_instance);
        COSDictionary widgetDict = new COSDictionary();
        widgetDict.setInt(COSName.F, 10); // Initial flags
        PDAnnotationWidget widget = new PDAnnotationWidget(widgetDict);
        List<PDAnnotationWidget> widgets = new ArrayList<>();
        widgets.add(widget);
        instance.setWidgets(widgets);
        COSDictionary fdfDict = new COSDictionary(); // No /F, /SetF, /ClrF entries
        FDFField fdfField = new FDFField(fdfDict);

        // Method calls:
        instance.importFDF(fdfField);

        // Assertions:
        Assertions.assertEquals(10, widgetDict.getInt(COSName.F));
        _doc_instance.close();
    }
}