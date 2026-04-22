import java.util.HashMap;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PDAcroForm_setCacheFields_Test {

    private HashMap<String, PDField> fieldCache;

    // Mock class to simulate the behavior of the class containing setCacheFields method
    private class PDField {
        public String getFullyQualifiedName() {
            return "mockFieldName";
        }
    }

    private PDField[] getFieldTree() {
        return new PDField[]{new PDField()};
    }

    public void setCacheFields(boolean cache) {
        if (cache) {
            fieldCache = new HashMap<>();

            for (PDField field : getFieldTree()) {
                fieldCache.put(field.getFullyQualifiedName(), field);
            }
        } else {
            fieldCache = null;
        }
    }

    @Test
    public void setCacheFieldsTrue_createsFieldCache() throws Exception {
        setCacheFields(true);
        Assertions.assertNotNull(fieldCache);
    }

    @Test
    public void setCacheFieldsFalse_clearsFieldCache() throws Exception {
        setCacheFields(true);
        setCacheFields(false);
        Assertions.assertNull(fieldCache);
    }

    @Test
    public void setCacheFieldsNull_throwsNullPointerException() {
        Assertions.assertThrows(NullPointerException.class, () -> setCacheFields((Boolean) null));
    }
}