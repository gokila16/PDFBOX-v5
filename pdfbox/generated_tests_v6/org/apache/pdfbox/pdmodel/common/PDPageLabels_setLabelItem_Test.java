import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.lang.IllegalArgumentException;

class PDPageLabels_setLabelItem_Test {

    private static class PDPageLabelRange {
        // Assuming this class has appropriate equals and hashCode methods implemented
    }

    private static class PDPageLabels {
        Map<Integer, PDPageLabelRange> labels = new HashMap<>();

        public PDPageLabels(PDDocument document) {
            // Constructor implementation
        }

        public void setLabelItem(int startPage, PDPageLabelRange item) {
            if (startPage < 0) {
                throw new IllegalArgumentException("startPage parameter of setLabelItem may not be < 0");
            }
            labels.put(startPage, item);
        }
    }

    @Test
    void testSetLabelItemHappyPath() throws Exception {
        PDPageLabels instance = new PDPageLabels((PDDocument) null);
        int startPage = 0;
        PDPageLabelRange item = new PDPageLabelRange();
        instance.setLabelItem(startPage, item);
        Assertions.assertTrue(instance.labels.containsKey(startPage) && instance.labels.get(startPage).equals(item));
    }

    @Test
    void testSetLabelItemNegativeStartPage() throws Exception {
        PDPageLabels instance = new PDPageLabels((PDDocument) null);
        int startPage = -1;
        PDPageLabelRange item = new PDPageLabelRange();
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> instance.setLabelItem(startPage, item));
        Assertions.assertEquals("startPage parameter of setLabelItem may not be < 0", exception.getMessage());
    }

    @Test
    void testSetLabelItemEdgeCase() throws Exception {
        PDPageLabels instance = new PDPageLabels((PDDocument) null);
        int startPage = Integer.MAX_VALUE;
        PDPageLabelRange item = new PDPageLabelRange();
        instance.setLabelItem(startPage, item);
        Assertions.assertTrue(instance.labels.containsKey(startPage) && instance.labels.get(startPage).equals(item));
    }
}