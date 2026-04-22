package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Test;

class MockCOSObjectable implements COSObjectable {
    @Override
    public COSBase getCOSObject() {
        return null; // Adjusted to return null as COSBase is not defined
    }
}

public class COSArray_set_1_Test {
    private final COSArray instance = new COSArray();
    private final int index = 0;
    private final COSObjectable expectedObject = new MockCOSObjectable();

    @Test
    public void setValidObjectAtIndex() throws Exception {
        COSObjectable object = new MockCOSObjectable();
        instance.set(index, object);
        assertEquals(expectedObject.getCOSObject(), instance.get(index).getCOSObject());
    }

    @Test
    public void setNullObjectAtIndex() throws Exception {
        instance.set(index, (COSObjectable) null);
        assertEquals(null, instance.get(index));
    }

    @Test
    public void setObjectAtNegativeIndex() throws Exception {
        COSObjectable object = new MockCOSObjectable();
        assertThrows(IndexOutOfBoundsException.class, () -> instance.set(-1, object));
    }
}