package merger;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MergerTest {

    private Merger merger;

    @BeforeEach
    void setUp() {
        merger = new Merger();
    }

    @Test
    void empty_lists() {
        List<Integer> empty = Collections.emptyList();
        List<Integer> list = Arrays.asList(1, 2, 3);
        assertEquals(empty, merger.mergeSorted(empty, empty));
        assertEquals(list, merger.mergeSorted(empty, list));
        assertEquals(list, merger.mergeSorted(list, empty));
    }

    @Test
    void interleaved_lists() {
        List<Integer> result = merger.mergeSorted(Arrays.asList(1, 4, 7), Arrays.asList(2, 3, 8, 9));
        assertEquals(Arrays.asList(1, 2, 3, 4, 7, 8, 9), result);
    }

    @Test
    void common_elements_appear_once() {
        List<Integer> result = merger.mergeSorted(Arrays.asList(1, 3, 5), Arrays.asList(3, 5, 6));
        assertEquals(Arrays.asList(1, 3, 5, 6), result);
    }

    @Test
    void unsorted_list_throws() {
        List<Integer> sorted = Arrays.asList(4, 5);
        List<Integer> unsorted = Arrays.asList(3, 1, 2);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(unsorted, sorted));
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(sorted, unsorted));
    }

    @Test
    void list_with_repeated_elements_throws() {
        assertThrows(IllegalArgumentException.class,
                () -> merger.mergeSorted(Arrays.asList(1, 2, 2), Arrays.asList(3, 4)));
    }
}
