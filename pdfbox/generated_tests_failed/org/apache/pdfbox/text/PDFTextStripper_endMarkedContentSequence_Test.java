package org.apache.pdfbox.text;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Deque;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDMarkedContent;
import org.apache.pdfbox.text.PDFTextStripper;

class PDFTextStripper_endMarkedContentSequence_Test {

    @Test
    void endMarkedContentSequenceWhenStackIsEmpty() throws Exception {
        // Assume PDFTextStripper has a public constructor and a public getActualText() method.
        // Assume actualText is initially null or can be set to null by other means before this test.
        // For this scenario, if the stack is empty, actualText is not touched, so it remains null.
        PDFTextStripper stripper = new PDFTextStripper();
        Assertions.assertEquals(0, stripper.getCurrentMarkedContentsSize(), "Marked content stack should be empty initially");
        Assertions.assertEquals(null, stripper.getActualText(), "actualText should be null initially");

        stripper.endMarkedContentSequence();

        Assertions.assertEquals(null, stripper.getActualText(), "actualText should remain null as no marked content was popped");
        Assertions.assertEquals(0, stripper.getCurrentMarkedContentsSize(), "Marked content stack should remain empty");
    }

    @Test
    void endMarkedContentSequenceWhenTopHasNoActualText() throws Exception {
        // Assume PDFTextStripper has public methods:
        // - beginMarkedContentSequence(COSName tag, COSDictionary properties) to push marked content.
        // - getActualText() to retrieve the internal actualText field.
        // - getCurrentMarkedContentsSize() to check the stack size.
        // Assume COSName and COSDictionary constructors are allowed, and COSDictionary.setString is allowed.
        PDFTextStripper stripper = new PDFTextStripper();
        // Push a marked content that sets stripper.actualText to a non-null value
        stripper.beginMarkedContentSequence(new COSName("tag1"), new COSDictionary().setString(COSName.ACTUAL_TEXT, "previous actual text"));
        // Push another marked content on top that has NO ActualText property
        stripper.beginMarkedContentSequence(new COSName("tag2"), new COSDictionary());
        Assertions.assertEquals("previous actual text", stripper.getActualText(), "actualText should be from the previous marked content before pop");
        Assertions.assertEquals(2, stripper.getCurrentMarkedContentsSize(), "Marked content stack should have two elements");

        stripper.endMarkedContentSequence();

        Assertions.assertEquals("previous actual text", stripper.getActualText(), "actualText should remain unchanged as popped content had no ActualText");
        Assertions.assertEquals(1, stripper.getCurrentMarkedContentsSize(), "Marked content stack should have one element after pop");
    }

    @Test
    void endMarkedContentSequenceWhenTopHasActualText() throws Exception {
        // Assume PDFTextStripper has public methods:
        // - beginMarkedContentSequence(COSName tag, COSDictionary properties) to push marked content.
        // - getActualText() to retrieve the internal actualText field.
        // - getCurrentMarkedContentsSize() to check the stack size.
        // Assume COSName and COSDictionary constructors are allowed, and COSDictionary.setString is allowed.
        PDFTextStripper stripper = new PDFTextStripper();
        // Push a marked content that sets stripper.actualText to a non-null value
        stripper.beginMarkedContentSequence(new COSName("tag1"), new COSDictionary().setString(COSName.ACTUAL_TEXT, "current actual text"));
        Assertions.assertEquals("current actual text", stripper.getActualText(), "actualText should be set by the marked content before pop");
        Assertions.assertEquals(1, stripper.getCurrentMarkedContentsSize(), "Marked content stack should have one element");

        stripper.endMarkedContentSequence();

        Assertions.assertEquals(null, stripper.getActualText(), "actualText should be set to null as popped content had ActualText");
        Assertions.assertEquals(0, stripper.getCurrentMarkedContentsSize(), "Marked content stack should be empty after pop");
    }
}