import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.net.URISyntaxException;

public class PDBoxStyle_setLineDashPattern_Test {

    private class PDBoxStyle {
        private COSDictionary dictionary = new COSDictionary();

        public void setLineDashPattern(COSArray dashArray) {
            COSArray array = null;
            if (dashArray != null) {
                array = dashArray;
            }
            dictionary.setItem(COSName.D, array);
        }

        public COSArray getLineDashPattern() {
            return (COSArray) dictionary.getItem(COSName.D);
        }
    }

    @Test
    public void setLineDashPattern_validDashArray() throws Exception {
        PDBoxStyle instance = new PDBoxStyle();
        COSArray dashArray = new COSArray();
        instance.setLineDashPattern(dashArray);
        Assertions.assertEquals(dashArray, instance.getLineDashPattern());
    }

    @Test
    public void setLineDashPattern_nullDashArray() throws Exception {
        PDBoxStyle instance = new PDBoxStyle();
        instance.setLineDashPattern((COSArray) null);
        Assertions.assertNull(instance.getLineDashPattern());
    }

    @Test
    public void setLineDashPattern_emptyDashArray() throws Exception {
        PDBoxStyle instance = new PDBoxStyle();
        COSArray dashArray = new COSArray();
        instance.setLineDashPattern(dashArray);
        Assertions.assertEquals(dashArray, instance.getLineDashPattern());
    }
}