package org.apache.pdfbox.cos;

import java.util.ArrayList;
import java.util.List;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ArrayClass {
    private List<COSBase> elements = new ArrayList<>();

    public void growToSize(int size, COSBase object) {
        while (size() < size) {
            add(object);
            getUpdateState().update(object);
        }
        getUpdateState().update();
    }

    public int size() {
        return elements.size();
    }

    public void add(COSBase object) {
        elements.add(object);
    }

    public UpdateState getUpdateState() {
        return new UpdateState();
    }

    class UpdateState {
        public void update(COSBase object) {
            // Update logic here
        }

        public void update() {
            // Update logic here
        }
    }
}

class COSBase implements COSObjectable {
    @Override
    public COSBase getCOSObject() {
        return this;
    }
}

public class COSArray_growToSize_Test {

    @Test
    public void growToSizeHappyPath() throws Exception {
        ArrayClass array = new ArrayClass();
        COSBase object = new COSBase();
        array.growToSize(3, object);
        assertEquals(3, array.size(), "Array size should be 3 after growing.");
    }

    @Test
    public void growToSizeNoChange() throws Exception {
        ArrayClass array = new ArrayClass();
        COSBase object = new COSBase();
        for (int i = 0; i < 5; i++) {
            array.add(object);
        }
        array.growToSize(3, object);
        assertEquals(5, array.size(), "Array size should remain 5 when desired size is less than current size.");
    }

    @Test
    public void growToSizeNullObject() throws Exception {
        ArrayClass array = new ArrayClass();
        assertThrows(NullPointerException.class, () -> array.growToSize(2, (COSBase) null));
    }
}