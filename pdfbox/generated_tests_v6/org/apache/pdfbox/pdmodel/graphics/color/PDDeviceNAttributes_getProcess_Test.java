package org.apache.pdfbox.pdmodel.graphics.color;

import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.common.COSDictionaryMap;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.pdfbox.pdmodel.PDResources;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDDeviceNAttributes_getProcess_Test {

    @Test
    public void getProcessReturnsNonNullProcessWhenProcessDictionaryExists() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        COSDictionary processDictionary = new COSDictionary();
        dictionary.setItem(COSName.PROCESS, processDictionary);
        PDDeviceNAttributes instance = new PDDeviceNAttributes(dictionary);
        PDDeviceNProcess process = instance.getProcess();
        Assertions.assertNotNull(process);
    }

    @Test
    public void getProcessReturnsNullWhenProcessDictionaryIsMissing() throws Exception {
        COSDictionary dictionary = new COSDictionary();
        PDDeviceNAttributes instance = new PDDeviceNAttributes(dictionary);
        PDDeviceNProcess process = instance.getProcess();
        Assertions.assertNull(process);
    }

    @Test
    public void getProcessHandlesNullDictionaryGracefully() throws Exception {
        PDDeviceNAttributes instance = new PDDeviceNAttributes(null);
        Assertions.assertThrows(NullPointerException.class, () -> instance.getProcess());
    }
}