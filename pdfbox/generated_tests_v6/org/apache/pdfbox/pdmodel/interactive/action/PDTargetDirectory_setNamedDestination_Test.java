package org.apache.pdfbox.pdmodel.interactive.action;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDNamedDestination;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDTargetDirectory_setNamedDestination_Test {

    @Test
    public void testSetNamedDestinationWithValidDestination() throws Exception {
        PDTargetDirectory instance = new PDTargetDirectory(); // This line needs a valid import
        PDNamedDestination dest = new PDNamedDestination();
        instance.setNamedDestination(dest);
        Assertions.assertNotNull(dest.getNamedDestination());
    }

    @Test
    public void testSetNamedDestinationWithNull() throws Exception {
        PDTargetDirectory instance = new PDTargetDirectory(); // This line needs a valid import
        PDNamedDestination dest = new PDNamedDestination();
        instance.setNamedDestination(dest);
        Assertions.assertThrows(NullPointerException.class, () -> instance.setNamedDestination((PDNamedDestination) null));
    }

    @Test
    public void testSetNamedDestinationWithAnotherValidDestination() throws Exception {
        PDTargetDirectory instance = new PDTargetDirectory(); // This line needs a valid import
        PDNamedDestination dest1 = new PDNamedDestination();
        PDNamedDestination dest2 = new PDNamedDestination();
        instance.setNamedDestination(dest1);
        instance.setNamedDestination(dest2);
        Assertions.assertNotEquals(dest1.getNamedDestination(), dest2.getNamedDestination());
    }
}