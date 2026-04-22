package org.apache.pdfbox.pdmodel;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;
import org.apache.pdfbox.pdmodel.common.PDStream;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class PDPage_getContentStreams_Test {

    @Test
    void happyPathSingleStream() throws IOException {
        COSStream singleStream = new COSStream(); // TODO: Initialize with valid data
        COSArray contentsArray = new COSArray();
        contentsArray.add(singleStream);
        PDPage page = new PDPage(); // TODO: Initialize with valid data
        page.getCOSObject().setItem(COSName.CONTENTS, contentsArray);
        
        Iterator<PDStream> iterator = page.getContentStreams();
        Assertions.assertTrue(iterator.hasNext());
        Assertions.assertEquals(singleStream, iterator.next().getCOSObject());
    }

    @Test
    void happyPathMultipleStreams() throws IOException {
        COSStream stream1 = new COSStream(); // TODO: Initialize with valid data
        COSStream stream2 = new COSStream(); // TODO: Initialize with valid data
        COSArray contentsArray = new COSArray();
        contentsArray.add(stream1);
        contentsArray.add(stream2);
        PDPage page = new PDPage(); // TODO: Initialize with valid data
        page.getCOSObject().setItem(COSName.CONTENTS, contentsArray);
        
        Iterator<PDStream> iterator = page.getContentStreams();
        Assertions.assertTrue(iterator.hasNext());
        Assertions.assertEquals(stream1, iterator.next().getCOSObject());
        Assertions.assertTrue(iterator.hasNext());
        Assertions.assertEquals(stream2, iterator.next().getCOSObject());
        Assertions.assertFalse(iterator.hasNext());
    }

    @Test
    void edgeCaseNoContentStreams() throws IOException {
        PDPage page = new PDPage(); // TODO: Initialize with valid data
        page.getCOSObject().setItem(COSName.CONTENTS, new COSArray());
        
        Iterator<PDStream> iterator = page.getContentStreams();
        Assertions.assertFalse(iterator.hasNext());
    }
}