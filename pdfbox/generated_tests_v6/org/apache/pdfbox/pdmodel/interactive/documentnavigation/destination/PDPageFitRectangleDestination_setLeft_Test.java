package org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination;

import org.apache.pdfbox.cos.COSArray;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class PDPageFitRectangleDestination_setLeft_Test {

    private PDPageFitRectangleDestination instance;
    private COSArray array; // Changed to COSArray as per the import

    @BeforeEach
    public void setUp() {
        instance = new PDPageFitRectangleDestination();
        array = new COSArray(); // Initialize the array as needed
    }

    @Test
    public void setLeft_happyPath() throws Exception {
        int x = 5;
        instance.setLeft(x);
        assertEquals(5, array.getInt(2));
    }

    @Test
    public void setLeft_useCurrentXCoordinate() throws Exception {
        int x = -1;
        instance.setLeft(x);
        assertNull(array.get(2));
    }

    @Test
    public void setLeft_nullInput() throws Exception {
        assertThrows(NullPointerException.class, () -> instance.setLeft((Integer) null));
    }
}