package org.apache.pdfbox.pdmodel.interactive.action;

import java.io.IOException;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

public class PDActionEmbeddedGoTo_setDestination_Test {

    @Test
    public void setDestination_validPageDestination() throws Exception {
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSArray cosArray = new COSArray();
        PDPageDestination d = new PDPageDestination(cosArray); // Use constructor directly
        COSInteger pageNumber = new COSInteger(1L, false);
        cosArray.add(pageNumber);
        instance.setDestination(d);
    }

    @Test
    public void setDestination_invalidDestinationType() throws Exception {
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        PDDestination d = new PDNamedDestination();
        Executable executable = () -> instance.setDestination(d);
        Assertions.assertThrows(IllegalArgumentException.class, executable);
    }

    @Test
    public void setDestination_emptyDestinationArray() throws Exception {
        PDActionEmbeddedGoTo instance = new PDActionEmbeddedGoTo();
        COSArray cosArray = new COSArray();
        PDPageDestination d = new PDPageDestination(cosArray); // Use constructor directly
        Executable executable = () -> instance.setDestination(d);
        Assertions.assertThrows(IllegalArgumentException.class, executable);
    }
}