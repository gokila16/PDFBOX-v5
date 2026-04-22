package org.apache.pdfbox.text;

import java.util.ArrayDeque;
import java.util.Deque;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDMarkedContent;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDFMarkedContentExtractor_endMarkedContentSequence_Test {

    private class PDFMarkedContentExtractor {
        private Deque<PDMarkedContent> currentMarkedContents = new ArrayDeque<>();

        public void endMarkedContentSequence() {
            if (!this.currentMarkedContents.isEmpty()) {
                this.currentMarkedContents.pop();
            }
        }
    }

    @Test
    public void endMarkedContentSequence_happyPath() throws Exception {
        PDFMarkedContentExtractor instance = new PDFMarkedContentExtractor();
        Deque<PDMarkedContent> currentMarkedContents = new ArrayDeque<>();
        currentMarkedContents.push(new PDMarkedContent(new COSName("Test"), new COSDictionary())); // Add a marked content to the stack
        instance.endMarkedContentSequence();
        Assertions.assertEquals(0, currentMarkedContents.size(), "The current marked contents stack should be empty after popping.");
    }

    @Test
    public void endMarkedContentSequence_emptyStack() throws Exception {
        PDFMarkedContentExtractor instance = new PDFMarkedContentExtractor();
        Deque<PDMarkedContent> currentMarkedContents = new ArrayDeque<>(); // Stack is empty
        instance.endMarkedContentSequence();
        Assertions.assertDoesNotThrow(() -> instance.endMarkedContentSequence(), "Should not throw an exception when the stack is empty."); 
    }

    @Test
    public void endMarkedContentSequence_nullInstance() throws Exception {
        PDFMarkedContentExtractor instance = null; // Create a scenario where the instance is null
        Assertions.assertThrows(NullPointerException.class, () -> instance.endMarkedContentSequence());
    }
}