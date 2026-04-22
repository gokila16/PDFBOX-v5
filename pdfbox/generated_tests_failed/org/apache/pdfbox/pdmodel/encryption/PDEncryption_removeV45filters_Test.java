package org.apache.pdfbox.pdmodel.encryption;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.encryption.PDEncryption;

public class PDEncryption_removeV45filters_Test {

    @Test
    public void shouldRemoveV45filtersWhenPresent() throws Exception {
        // Setup:
        PDEncryption instance = new PDEncryption();
        instance.setCF(COSName.FILTER);
        instance.setStmF(COSName.LENGTH);
        instance.setStrF(COSName.VERSION);
        instance.setFilter(COSName.ENCRYPT);

        // Method calls:
        instance.removeV45filters();

        // Assertions:
        assertEquals(null, instance.getCF());
        assertEquals(null, instance.getStmF());
        assertEquals(null, instance.getStrF());
        assertEquals(COSName.ENCRYPT, instance.getFilter());
    }

    @Test
    public void shouldDoNothingWhenV45filtersAreAlreadyNull() throws Exception {
        // Setup:
        PDEncryption instance = new PDEncryption();
        instance.setFilter(COSName.ENCRYPT);

        // Method calls:
        instance.removeV45filters();

        // Assertions:
        assertEquals(null, instance.getCF());
        assertEquals(null, instance.getStmF());
        assertEquals(null, instance.getStrF());
        assertEquals(COSName.ENCRYPT, instance.getFilter());
    }
}