package org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;

public class PDStructureElement_appendKid_0_Test {

    @Test
    void appendKid_negativeMcid_throwsIllegalArgumentException() {
        PDStructureElement receiver = new PDStructureElement(new COSDictionary());
        assertThrows(IllegalArgumentException.class, () -> receiver.appendKid(-1));
    }

    @Test
    void appendKid_zeroMcid_addsCosIntegerToKids() throws Exception {
        PDStructureElement receiver = new PDStructureElement(new COSDictionary());
        receiver.appendKid(0);
        COSArray kids = (COSArray) receiver.getKids();
        assertEquals(1, kids.size());
        COSBase addedKid = kids.get(0);
        assertTrue(addedKid instanceof COSInteger);
        COSInteger cosInteger = (COSInteger) addedKid;
        assertEquals(0, cosInteger.intValue());
    }

    @Test
    void appendKid_positiveMcid_addsCosIntegerToKids() throws Exception {
        PDStructureElement receiver = new PDStructureElement(new COSDictionary());
        receiver.appendKid(123);
        COSArray kids = (COSArray) receiver.getKids();
        assertEquals(1, kids.size());
        COSBase addedKid = kids.get(0);
        assertTrue(addedKid instanceof COSInteger);
        COSInteger cosInteger = (COSInteger) addedKid;
        assertEquals(123, cosInteger.intValue());
    }
}