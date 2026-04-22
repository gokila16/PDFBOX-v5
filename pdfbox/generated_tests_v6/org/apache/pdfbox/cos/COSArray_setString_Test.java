package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class COSArray_setString_Test {

    @Test
    void setString_validString_setsStringInArray() throws Exception {
        COSArray arr = new COSArray();
        arr.setString(0, "testString");
        assertEquals("testString", ((COSString) arr.get(0)).getString());
    }

    @Test
    void setString_nullString_setsNullInArray() throws Exception {
        COSArray arr = new COSArray();
        arr.setString(0, (String) null);
        assertNull(arr.get(0));
    }

    @Test
    void setString_outOfBoundsIndex_throwsIndexOutOfBoundsException() {
        COSArray arr = new COSArray();
        assertThrows(IndexOutOfBoundsException.class, () -> arr.setString(5, "outOfBoundsString"));
    }
}