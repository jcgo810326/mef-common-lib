package pe.gob.mef.common.data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.springframework.data.domain.Sort;

public class SortUtil {
  public static List<Sort.Order> queryToSort(String queryString) {
    if (queryString == null) {
      return Collections.emptyList();
    }
    ArrayList<Sort.Order> orders = new ArrayList<Sort.Order>();
    Arrays.asList(queryString.split(",")).forEach(field -> {
      String nombreField = field;
      if (field.startsWith("-")) {
        nombreField = field.substring(1);
        orders.add(new Sort.Order(Sort.Direction.DESC, nombreField));
      } else {
        orders.add(new Sort.Order(Sort.Direction.ASC, nombreField));
      }
    });
    return orders;
  }

  private SortUtil() {}
}

