package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSObject_setToNull_Test {

    private COSObject instance;

    public COSObject_setToNull_Test() {
        instance = new COSObject(new COSBase() {}, (COSObjectKey) null); // Adjusted constructor call
    }

    @Test
    public void testSetToNullWithBaseObject() throws Exception {
        instance.setBaseObject(new Object()); // Assuming setBaseObject is a method to set a non-null value
        instance.setToNull();
        Assertions.assertEquals(COSNull.NULL, instance.getBaseObject(), "Base object should be set to COSNull.NULL");
    }

    @Test
    public void testSetToNullWithNullBaseObject() throws Exception {
        instance.setBaseObject(null);
        Assertions.assertDoesNotThrow(() -> instance.setToNull(), "setToNull() should not throw an exception when baseObject is null");
    }

    @Test
    public void testSetToNullRemovesParser() throws Exception {
        instance.setParser(new Object()); // Assuming setParser is a method to set a non-null value
        instance.setToNull();
        Assertions.assertNull(instance.getParser(), "Parser should be set to null after calling setToNull()");
    }
}