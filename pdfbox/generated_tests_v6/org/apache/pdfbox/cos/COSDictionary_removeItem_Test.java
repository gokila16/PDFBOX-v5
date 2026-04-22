package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.LinkedHashMap;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_removeItem_Test {

    private LinkedHashMap<COSObjectable, Object> items = new LinkedHashMap<>();

    public void removeItem(COSObjectable key) {
        items.remove(key);
        getUpdateState().update();
    }

    private UpdateState getUpdateState() {
        return new UpdateState();
    }

    private class UpdateState {
        public void update() {
            // Update logic here
        }
    }

    @Test
    public void removeItem_happyPath() throws Exception {
        COSObjectable key = new COSObjectable() {
            @Override
            public void writePDF(OutputStream output) throws IOException {
                // Implementation not needed for this test
            }
        };
        items.put(key, new Object());
        removeItem(key);
        Assertions.assertFalse(items.containsKey(key), "The item should be removed from the dictionary.");
    }

    @Test
    public void removeItem_nonExistentKey() throws Exception {
        COSObjectable nonExistentKey = new COSObjectable() {
            @Override
            public void writePDF(OutputStream output) throws IOException {
                // Implementation not needed for this test
            }
        };
        removeItem(nonExistentKey);
        Assertions.assertTrue(items.isEmpty(), "The dictionary should remain empty when removing a non-existent key.");
    }

    @Test
    public void removeItem_nullKey() throws Exception {
        Assertions.assertThrows(NullPointerException.class, () -> removeItem((COSObjectable) null));
    }
}