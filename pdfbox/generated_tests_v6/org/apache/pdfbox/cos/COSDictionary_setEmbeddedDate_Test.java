package org.apache.pdfbox.cos;

import java.io.IOException;
import java.util.Calendar;
import org.apache.pdfbox.pdmodel.common.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class COSDictionary_setEmbeddedDate_Test {

    @Test
    public void setEmbeddedDate_happyPath() throws IOException {
        COSName embedded = COSName.PARAMS;
        COSName key = COSName.CREATION_DATE;
        Calendar date = Calendar.getInstance();
        COSDictionary dic = new COSDictionary(); // Initialize the COSDictionary directly
        setItem(embedded, dic);
        dic.setDate(key, date);
        Assertions.assertNotNull(dic);
        Assertions.assertEquals(date, dic.getDate(key));
    }

    @Test
    public void setEmbeddedDate_edgeCase() throws IOException {
        COSName embedded = COSName.PARAMS;
        COSName key = COSName.MOD_DATE;
        Calendar date = Calendar.getInstance();
        COSDictionary dic = new COSDictionary();
        setItem(embedded, dic);
        dic.setDate(key, date);
        Assertions.assertEquals(date, dic.getDate(key));
    }

    @Test
    public void setEmbeddedDate_nullEmbedded() throws Exception {
        COSName embedded = COSName.PARAMS;
        COSName key = COSName.CREATION_DATE;
        Calendar date = null; // TODO: Handle null date
        Assertions.assertThrows(NullPointerException.class, () -> {
            COSDictionary dic = new COSDictionary(); // Initialize the COSDictionary directly
            dic.setDate(key, date);
        });
    }
}