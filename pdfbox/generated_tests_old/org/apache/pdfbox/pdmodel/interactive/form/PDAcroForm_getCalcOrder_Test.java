package org.apache.pdfbox.pdmodel.interactive.form;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

public class PDAcroForm_getCalcOrder_Test {

    private PDAcroForm acroForm;

    @BeforeEach
    public void setUp() throws IOException {
        PDDocument document = new PDDocument();
        acroForm = new PDAcroForm(document);
    }

    @Test
    public void testGetCalcOrder_WithNoCalculationOrder() {
        // Arrange: No calculation order set
        // Act: Call getCalcOrder
        List<PDField> calcOrder = acroForm.getCalcOrder();

        // Assert: Should return an empty list
        assertTrue(calcOrder.isEmpty(), "Expected an empty list when no calculation order is set.");
    }

    @Test
    public void testGetCalcOrder_WithCalculationOrder() throws IOException {
        // Arrange: Create fields and set a calculation order
        COSDictionary field1Dict = new COSDictionary();
        field1Dict.setItem(COSName.T, COSName.getPDFName("Field1"));
        PDTextField field1 = new PDTextField(acroForm, field1Dict, null);

        COSDictionary field2Dict = new COSDictionary();
        field2Dict.setItem(COSName.T, COSName.getPDFName("Field2"));
        PDTextField field2 = new PDTextField(acroForm, field2Dict, null);

        acroForm.getFieldTree().add(field1);
        acroForm.getFieldTree().add(field2);

        COSArray calcOrderArray = new COSArray();
        calcOrderArray.add(field1.getCOSObject());
        calcOrderArray.add(field2.getCOSObject());
        acroForm.getCOSObject().setItem(COSName.CO, calcOrderArray);

        // Act: Call getCalcOrder
        List<PDField> calcOrder = acroForm.getCalcOrder();

        // Assert: Should return the fields in the order specified
        assertEquals(2, calcOrder.size(), "Expected two fields in the calculation order.");
        assertEquals(field1, calcOrder.get(0), "First field in calculation order should be Field1.");
        assertEquals(field2, calcOrder.get(1), "Second field in calculation order should be Field2.");
    }
}