package org.apache.pdfbox.pdmodel.interactive.pagenavigation;

import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDThread_setFirstBead_Test {

    @Test
    public void setFirstBead_happyPath() throws Exception {
        PDThread instance = new PDThread();
        PDThreadBead bead = new PDThreadBead();
        instance.setFirstBead(bead);
        Assertions.assertEquals(bead, instance.getFirstBead());
    }

    @Test
    public void setFirstBead_nullBead() throws Exception {
        PDThread instance = new PDThread();
        PDThreadBead bead = (PDThreadBead) null; // Cast null to PDThreadBead
        Assertions.assertThrows(NullPointerException.class, () -> instance.setFirstBead(bead));
    }

    @Test
    public void setFirstBead_edgeCase() throws Exception {
        PDThread instance = new PDThread();
        PDThreadBead bead1 = new PDThreadBead();
        PDThreadBead bead2 = new PDThreadBead();
        instance.setFirstBead(bead1);
        instance.setFirstBead(bead2);
        Assertions.assertEquals(bead2, instance.getFirstBead());
    }
}