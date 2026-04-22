package org.apache.pdfbox.pdfparser;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSObjectKey;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class XrefTrailerResolver_setTrailer_Test {

    private static final Log LOG = LogFactory.getLog(XrefTrailerResolver_setTrailer_Test.class);

    @Test
    public void setTrailer_happyPath() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSDictionary trailer = new COSDictionary();
        instance.setTrailer(trailer);
        Assertions.assertNotNull(instance.curXrefTrailerObj.getDictionaryObject(COSName.getPDFName("Trailer")));
    }

    @Test
    public void setTrailer_noCurXrefTrailerObj() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        COSDictionary trailer = new COSDictionary();
        instance.setTrailer(trailer);
        Assertions.assertTrue(LOG.isWarnEnabled());
    }

    @Test
    public void setTrailer_nullTrailer() throws Exception {
        XrefTrailerResolver instance = new XrefTrailerResolver();
        Assertions.assertThrows(NullPointerException.class, () -> instance.setTrailer(null));
    }
}