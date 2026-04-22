package org.apache.pdfbox.filter;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.apache.pdfbox.cos.COSName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class Filter {
    // Assuming Filter has a default constructor
}

class FilterFactory {
    private Map<COSName, Filter> filters;

    public FilterFactory() {
        filters = new HashMap<>();
    }

    public Filter getFilter(COSName filterName) throws IOException {
        Filter filter = filters.get(filterName);
        if (filter == null) {
            throw new IOException("Invalid filter: " + filterName);
        }
        return filter;
    }

    public void addFilter(COSName name, Filter filter) {
        filters.put(name, filter);
    }
}

public class FilterFactory_getFilter_Test {
    private final FilterFactory receiver = new FilterFactory();

    @Test
    public void getFilter_validFilterName_returnsFilter() throws IOException {
        Filter expectedFilter = new Filter(); // Assuming Filter has a default constructor
        COSName filterName = new COSName("test"); // Using constructor directly
        receiver.addFilter(filterName, expectedFilter);

        Filter result = receiver.getFilter(filterName);
        Assertions.assertEquals(expectedFilter, result);
    }

    @Test
    public void getFilter_invalidFilterName_throwsIOException() throws IOException {
        COSName filterName = new COSName("invalid"); // Using constructor directly
        Assertions.assertThrows(IOException.class, () -> receiver.getFilter(filterName));
    }
}