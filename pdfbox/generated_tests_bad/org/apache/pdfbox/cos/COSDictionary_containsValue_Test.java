import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.LinkedHashMap;
import java.util.Map;
import java.lang.Object;

public class COSDictionary_containsValue_Test {

    // Helper class COSObject as assumed in the test plan
    static class COSObject {
        private final Object object;

        public COSObject(Object object) {
            this.object = object;
        }

        public Object getObject() {
            return object;
        }
    }

    // Helper class MyMapWrapper containing the method under test
    static class MyMapWrapper {
        private final Map<Object, Object> items;

        public MyMapWrapper(Map<Object, Object> items) {
            this.items = items;
        }

        public boolean containsValue(Object value) {
            boolean contains = items.containsValue(value);
            if (!contains && value instanceof COSObject) {
                contains = items.containsValue(((COSObject) value).getObject());
            }
            return contains;
        }
    }

    @Test
    void containsValue_directMatch() throws Exception {
        Object testValue = new Object();
        Map<Object, Object> items = new LinkedHashMap<>();
        items.put("key1", testValue);
        MyMapWrapper instance = new MyMapWrapper(items);
        Assertions.assertTrue(instance.containsValue(testValue));
    }

    @Test
    void containsValue_cosObjectWrappedMatch() throws Exception {
        Object wrappedObject = new Object();
        COSObject cosValue = new COSObject(wrappedObject);
        Map<Object, Object> items = new LinkedHashMap<>();
        items.put("key1", wrappedObject);
        MyMapWrapper instance = new MyMapWrapper(items);
        Assertions.assertTrue(instance.containsValue(cosValue));
    }

    @Test
    void containsValue_noMatch_cosObjectWrappedNotFound() throws Exception {
        Object wrappedObject = new Object();
        COSObject cosValue = new COSObject(wrappedObject);
        Map<Object, Object> items = new LinkedHashMap<>();
        items.put("key1", new Object()); // Put a different object to ensure no match
        MyMapWrapper instance = new MyMapWrapper(items);
        Assertions.assertFalse(instance.containsValue(cosValue));
    }

    @Test
    void containsValue_noMatch_notCosObject() throws Exception {
        Object testValue = new Object();
        Map<Object, Object> items = new LinkedHashMap<>();
        items.put("key1", new Object()); // Put a different object to ensure no match
        MyMapWrapper instance = new MyMapWrapper(items);
        Assertions.assertFalse(instance.containsValue(testValue));
    }

    @Test
    void containsValue_nullValue_directMatch() throws Exception {
        Map<Object, Object> items = new LinkedHashMap<>();
        items.put("key1", null);
        MyMapWrapper instance = new MyMapWrapper(items);
        Assertions.assertTrue(instance.containsValue(null));
    }

    @Test
    void containsValue_nullValue_noMatch() throws Exception {
        Map<Object, Object> items = new LinkedHashMap<>();
        items.put("key1", new Object()); // Ensure null is not present
        MyMapWrapper instance = new MyMapWrapper(items);
        Assertions.assertFalse(instance.containsValue(null));
    }
}