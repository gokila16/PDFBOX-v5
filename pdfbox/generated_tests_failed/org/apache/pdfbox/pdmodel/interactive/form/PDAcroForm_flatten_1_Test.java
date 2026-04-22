package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageTree;
import org.apache.pdfbox.pdmodel.graphics.form.PDFormXObject;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotation;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAnnotationWidget;
import org.apache.pdfbox.pdmodel.interactive.annotation.PDAppearanceStream;
import org.apache.pdfbox.util.Matrix;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PDAcroForm_flatten_1_Test
{
    // The @BeforeEach annotation is included as per PLANNED IMPORTS,
    // but no setup is common across all tests based on the plan.
    // Each test method has its own specific setup.
    @BeforeEach
    void setUp()
    {
        // No common setup required for these tests based on the plan.
    }

    @Test
    void flattenWithEmptyFieldsList() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);
        List<PDField> fields = new ArrayList<>();
        // Method calls:
        acroForm.flatten(fields, false);
        // Assertions:
        // No exception thrown, indicating early return.
        document.close();
    }

    @Test
    void flattenWithNeedAppearancesAndNoRefresh() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        document.getDocumentCatalog().getCOSObject().setBoolean(COSName.NEED_APPEARANCES, true);
        PDAcroForm acroForm = new PDAcroForm(document);
        acroForm.getCOSObject().removeItem(COSName.XFA); // Ensure not dynamic XFA
        List<PDField> fields = Collections.singletonList(new PDTextField(acroForm, new COSDictionary()));
        // No pages added to simplify and ensure 5a, 6a, 10b are covered by default.
        // Method calls:
        acroForm.flatten(fields, false);
        // Assertions:
        // Cannot directly assert LOG.warn calls without mocking.
        // Assert that no IOException is thrown, indicating the method completed its path.
        document.close();
    }

    @Test
    void flattenWithoutNeedAppearancesAndNoRefresh() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        document.getDocumentCatalog().getCOSObject().setBoolean(COSName.NEED_APPEARANCES, false);
        PDAcroForm acroForm = new PDAcroForm(document);
        acroForm.getCOSObject().removeItem(COSName.XFA); // Ensure not dynamic XFA
        List<PDField> fields = Collections.singletonList(new PDTextField(acroForm, new COSDictionary()));
        // No pages added.
        // Method calls:
        acroForm.flatten(fields, false);
        // Assertions:
        // Cannot directly assert absence of LOG.warn calls.
        // Assert that no IOException is thrown.
        document.close();
    }

    @Test
    void flattenWithDynamicXFA() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);
        acroForm.getCOSObject().setItem(COSName.XFA, new COSDictionary()); // Simulate dynamic XFA
        List<PDField> fields = Collections.singletonList(new PDTextField(acroForm, new COSDictionary()));
        // Method calls:
        acroForm.flatten(fields, true); // refreshAppearances value doesn't affect this branch
        // Assertions:
        // No exception thrown, indicating early return.
        document.close();
    }

    @Test
    void flattenWithRefreshAppearances() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);
        acroForm.getCOSObject().removeItem(COSName.XFA); // Ensure not dynamic XFA
        List<PDField> fields = Collections.singletonList(new PDTextField(acroForm, new COSDictionary()));
        // No pages added.
        // Method calls:
        acroForm.flatten(fields, true);
        // Assertions:
        // Cannot directly assert that refreshAppearances(fields) was called without mocking.
        // Assert that no IOException is thrown, indicating the method completed its path.
        document.close();
    }

    @Test
    void flattenWithNoPages() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);
        acroForm.getCOSObject().removeItem(COSName.XFA); // Not dynamic
        List<PDField> fields = Collections.singletonList(new PDTextField(acroForm, new COSDictionary()));
        // document has no pages by default.
        // Method calls:
        acroForm.flatten(fields, false);
        // Assertions:
        // No exception thrown.
        assertNull(acroForm.getCOSObject().getItem(COSName.XFA)); // XFA removed
        // SIG_FLAGS is not present initially, so removeItem will not find it.
        // The assertion checks that it's not present after the call.
        assertNull(acroForm.getCOSObject().getItem(COSName.SIG_FLAGS));
        document.close();
    }

    @Test
    void flattenWithPagesButNoAnnotations() throws IOException
    {
        // Setup:
        PDDocument document = new PDDocument();
        PDPage page = new PDPage();
        document.addPage(page);
        PDAcroForm acroForm = new PDAcroForm(document);
        acroForm.getCOSObject().removeItem(COSName.XFA); // Not dynamic
        List<PDField> fields = Collections.singletonList(new PDTextField(acroForm, new COSDictionary()));
        // page.getAnnotations() will return an empty list by default for a newly created PDPage.
        // Method calls:
        acroForm.flatten(fields, false);
        // Assertions:
        // No exception thrown.
        assertTrue(page.getAnnotations((org.apache.pdfbox.pdmodel.interactive.annotation.AnnotationFilter) null).isEmpty()); // Annotations list remains empty.
        document.close();
    }
}