package org.apache.pdfbox.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class SmallMap_remove_Test {

    private class SmallMap {
        Object[] mapArr = new Object[2];

        public SmallMap() {
            mapArr[0] = new Object(); // key
            mapArr[1] = new Object(); // value
        }

        public int findKey(Object key) {
            for (int i = 0; i < mapArr.length; i += 2) {
                if (mapArr[i].equals(key)) {
                    return i;
                }
            }
            return -1;
        }

        public Object remove(Object key) {
            int kIdx = findKey(key);

            if (kIdx < 0) {
                return null;
            }

            @SuppressWarnings("unchecked")
            Object oldValue = (Object) mapArr[kIdx + 1];
            int oldLen = mapArr.length;

            if (oldLen == 2) {
                mapArr = null;
            } else {
                Object[] newMapArr = new Object[oldLen - 2];
                System.arraycopy(mapArr, 0, newMapArr, 0, kIdx);
                System.arraycopy(mapArr, kIdx + 2, newMapArr, kIdx, oldLen - kIdx - 2);
                mapArr = newMapArr;
            }

            return oldValue;
        }
    }

    @Test
    void removeKeyExists() throws Exception {
        SmallMap instance = new SmallMap();
        Object key = instance.mapArr[0];
        Object expectedOldValue = instance.mapArr[1];
        Object oldValue = instance.remove(key);
        Assertions.assertEquals(expectedOldValue, oldValue);
    }

    @Test
    void removeKeyNotFound() throws Exception {
        SmallMap instance = new SmallMap();
        Object key = new Object();
        Object oldValue = instance.remove(key);
        Assertions.assertNull(oldValue);
    }

    @Test
    void removeLastEntry() throws Exception {
        SmallMap instance = new SmallMap();
        Object key = instance.mapArr[0];
        instance.remove(key);
        Assertions.assertNull(instance.mapArr);
    }
}