package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDTerminalField;
import org.apache.pdfbox.pdmodel.interactive.form.PDNonTerminalField;

public class PDAcroForm_refreshAppearances_1_Test {

    @Test
    void refreshAppearancesWithEmptyList() throws IOException {
        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);
        List<PDField> fields = new ArrayList<>();
        acroForm.refreshAppearances(fields);
        document.close();
        Assertions.assertDoesNotThrow(() -> acroForm.refreshAppearances(fields));
    }

    @Test
    void refreshAppearancesWithNonTerminalFields() throws IOException {
        PDDocument document = new PDDocument();
        PDAcroForm acroForm = new PDAcroForm(document);
        PDNonTerminalField nonTerminalField1 = new PDNonTerminalField(acroForm);
        PDNonTerminalField nonTerminalField2 = new PDNonTerminalField(acroForm);
        List<PDField> fields = new ArrayList<>();
        fields.add(nonTerminalField1);
        fields.add(nonTerminalField2);
        acroForm.refreshAppearances(fields);
        document.close();
        Assertions.assertDoesNotThrow(() -> acroForm.refreshAppearances(fields));
    }
}