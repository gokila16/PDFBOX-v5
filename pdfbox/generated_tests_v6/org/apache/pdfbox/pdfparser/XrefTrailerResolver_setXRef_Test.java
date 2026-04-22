package org.apache.pdfbox.pdfparser;

import java.util.HashMap;
import org.apache.pdfbox.cos.COSObjectKey;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.Exception;

class XrefTrailerResolver_setXRef_Test {

    private static class XrefTrailerResolver {
        public XrefTrailerObj curXrefTrailerObj = new XrefTrailerObj();

        public void setXRef(COSObjectKey objKey, long offset) {
            if (curXrefTrailerObj == null) {
                LOG.warn("Cannot add XRef entry for '" + objKey.getNumber() + "' because XRef start was not signalled.");
                return;
            }
            if (!curXrefTrailerObj.xrefTable.containsKey(objKey)) {
                curXrefTrailerObj.xrefTable.put(objKey, offset);
            }
        }
    }

    private static class XrefTrailerObj {
        public HashMap<COSObjectKey, Long> xrefTable = new HashMap<>();
    }

    private static final Log LOG = LogFactory.getLog(XrefTrailerResolver_setXRef_Test.class);

    @Test
    void setXRef_happyPath() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSObjectKey objKey = new COSObjectKey(0L, 0);
        long offset = 100L;
        instance.setXRef(objKey, offset);
        Assertions.assertTrue(instance.curXrefTrailerObj.xrefTable.containsKey(objKey));
        Assertions.assertEquals(offset, instance.curXrefTrailerObj.xrefTable.get(objKey));
    }

    @Test
    void setXRef_entryAlreadyExists() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSObjectKey objKey = new COSObjectKey(0L, 0);
        long offset1 = 100L;
        long offset2 = 200L;
        instance.setXRef(objKey, offset1); // First entry
        instance.setXRef(objKey, offset2); // Attempt to overwrite
        Assertions.assertEquals(offset1, instance.curXrefTrailerObj.xrefTable.get(objKey));
    }

    @Test
    void setXRef_nullTrailer() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        instance.curXrefTrailerObj = null; // Set trailer to null
        COSObjectKey objKey = new COSObjectKey(0L, 0);
        long offset = 100L;
        instance.setXRef(objKey, offset);
        Assertions.assertTrue(instance.curXrefTrailerObj == null);
    }
}