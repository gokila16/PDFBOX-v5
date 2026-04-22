package org.apache.pdfbox.pdmodel;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.apache.pdfbox.contentstream.PDAbstractContentStream;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDStream;

public class PDAbstractContentStream_addComment_Test {

    @Test
    public void addComment_validComment_writesCorrectly() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        String comment = "This is a test comment";

        instance.addComment(comment);
        instance.close();

        PDStream contents = _page_instance.getContents();
        ByteArrayOutputStream actualOutput = new ByteArrayOutputStream();
        contents.createInputStream().transferTo(actualOutput);
        Assertions.assertEquals("%This is a test comment\n", actualOutput.toString(StandardCharsets.US_ASCII));
        _doc_instance.close();
    }

    @Test
    public void addComment_emptyComment_writesCorrectly() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        String comment = "";

        instance.addComment(comment);
        instance.close();

        PDStream contents = _page_instance.getContents();
        ByteArrayOutputStream actualOutput = new ByteArrayOutputStream();
        contents.createInputStream().transferTo(actualOutput);
        Assertions.assertEquals("%\n", actualOutput.toString(StandardCharsets.US_ASCII));
        _doc_instance.close();
    }

    @Test
    public void addComment_commentWithOnlySpaces_writesCorrectly() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        String comment = "   ";

        instance.addComment(comment);
        instance.close();

        PDStream contents = _page_instance.getContents();
        ByteArrayOutputStream actualOutput = new ByteArrayOutputStream
();
        contents.createInputStream().transferTo(actualOutput);
        Assertions.assertEquals("%   \n", actualOutput.toString(StandardCharsets.US_ASCII));
        _doc_instance.close();
    }

    @Test
    public void addComment_commentWithNewline_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        String comment = "Comment with\nnewline";

        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.addComment(comment));
        instance.close();
        _doc_instance.close();
    }

    @Test
    public void addComment_commentWithCarriageReturn_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        String comment = "Comment with\rreturn";

        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.addComment(comment));
        instance.close();
        _doc_instance.close();
    }

    @Test
    public void addComment_commentWithCRLF_throwsIllegalArgumentException() throws IOException {
        PDDocument _doc_instance = new PDDocument();
        PDPage _page_instance = new PDPage();
        _doc_instance.addPage(_page_instance);
        PDAbstractContentStream instance = new PDPageContentStream(_doc_instance, _page_instance);
        String comment = "Comment with\r\nCRLF";

        Assertions.assertThrows(IllegalArgumentException.class, () -> instance.addComment(comment));
        instance.close();
        _doc_instance.close();
    }
}