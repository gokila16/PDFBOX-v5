import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSString;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class COSDictionaryMap {
    Map<COSName, COSBase> map;
    Collection<COSBase> actuals;

    public COSDictionaryMap(Map<COSName, COSBase> map, COSDictionary dictionary) {
        this.map = map != null ? map : new HashMap<>();
        this.actuals = Collections.emptyList();
    }

    public void clear() {
        map.clear();
        actuals.clear();
    }
}

public class COSDictionaryMap_clear_Test {
    private COSDictionaryMap instance;

    @BeforeEach
    public void setUp() {
        instance = new COSDictionaryMap(new HashMap<>(), null);
    }

    @Test
    public void clearShouldEmptyMaps() throws Exception {
        instance.clear();
        Assertions.assertTrue(instance.map.isEmpty(), "Map should be empty after clear()");
        Assertions.assertTrue(instance.actuals.isEmpty(), "Actuals should be empty after clear()");
    }

    @Test
    public void clearOnEmptyMaps() throws Exception {
        Assertions.assertDoesNotThrow(() -> instance.clear(), "Clear should not throw an exception on empty maps");
    }

    @Test
    public void clearWithNullMap() throws Exception {
        instance = new COSDictionaryMap(null, null);
        Assertions.assertDoesNotThrow(() -> instance.clear(), "Clear should not throw an exception when map is null");
    }
}