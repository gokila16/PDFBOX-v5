package org.apache.pdfbox.text;

import java.util.ArrayDeque;
import java.util.Deque;

import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDMarkedContent;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFTextStripper_endMarkedContentSequence_Test {

    private Deque<PDMarkedContent> currentMarkedContents = new ArrayDeque<>();
    private String actualText;

    public void endMarkedContentSequence() {
        PDMarkedContent markedContent = currentMarkedContents.peek();
        if (markedContent != null) {
            currentMarkedContents.pop();
        }
        // super.endMarkedContentSequence(); // Assuming this is part of a superclass
    }

    @Test
    public void happyPathEndMarkedContentSequence() throws Exception {
        PDMarkedContent markedContent = PDMarkedContent.create(COSName.getPDFName("ExampleTag"), new COSDictionary());
        currentMarkedContents.push(markedContent);
        endMarkedContentSequence();
        Assertions.assertTrue(currentMarkedContents.isEmpty());
    }

    @Test
    public void emptyMarkedContentSequence() throws Exception {
        currentMarkedContents = new ArrayDeque<>();
        Assertions.assertDoesNotThrow(() -> endMarkedContentSequence());
    }

    @Test
    public void nullMarkedContent() throws Exception {
        currentMarkedContents = new ArrayDeque<>();
        Assertions.assertDoesNotThrow(() -> endMarkedContentSequence());
    }
}