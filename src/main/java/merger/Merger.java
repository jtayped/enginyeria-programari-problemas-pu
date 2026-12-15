package merger;

import java.util.ArrayList;
import java.util.List;

public class Merger {

    public List<Integer> mergeSorted(List<Integer> list1, List<Integer> list2)
            throws IllegalArgumentException {
        checkSortedWithoutRepeats(list1);
        checkSortedWithoutRepeats(list2);

        List<Integer> result = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (i < list1.size() && j < list2.size()) {
            int a = list1.get(i);
            int b = list2.get(j);
            if (a < b) {
                result.add(a);
                i++;
            } else if (b < a) {
                result.add(b);
                j++;
            } else {
                // element comú (només s'afegeix un cop)
                result.add(a);
                i++;
                j++;
            }
        }
        // el que quedi de alguna de les dues llistes ja està ordenat
        result.addAll(list1.subList(i, list1.size()));
        result.addAll(list2.subList(j, list2.size()));
        return result;
    }

    private void checkSortedWithoutRepeats(List<Integer> list) {
        for (int k = 1; k < list.size(); k++) {
            if (list.get(k - 1) >= list.get(k)) {
                throw new IllegalArgumentException("La llista no està ordenada o té repetits");
            }
        }
    }
}
