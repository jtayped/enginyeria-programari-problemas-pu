package dictionary;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DictionaryImplTest {

    private Dictionary dictionary;

    @BeforeEach
    void setUp() {
        dictionary = new DictionaryImpl();
    }

    @Test
    void empty_dictionary_throws_not_defined() {
        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("casa"));
    }

    @Test
    void word_with_one_definition() throws NotDefinedException {
        dictionary.defineWord("casa", "edifici per viure");
        assertEquals(Arrays.asList("edifici per viure"), dictionary.getDefinitions("casa"));
    }

    @Test
    void word_with_several_definitions_keeps_all_in_order() throws NotDefinedException {
        dictionary.defineWord("banc", "seient llarg");
        dictionary.defineWord("banc", "entitat financera");
        List<String> expected = Arrays.asList("seient llarg", "entitat financera");
        assertEquals(expected, dictionary.getDefinitions("banc"));
    }

    @Test
    void definitions_of_different_words_do_not_mix() throws NotDefinedException {
        dictionary.defineWord("casa", "edifici per viure");
        dictionary.defineWord("gat", "animal domèstic");
        assertEquals(Arrays.asList("edifici per viure"), dictionary.getDefinitions("casa"));
        assertEquals(Arrays.asList("animal domèstic"), dictionary.getDefinitions("gat"));
    }

    @Test
    void word_not_defined_throws_even_if_others_are() {
        dictionary.defineWord("casa", "edifici per viure");
        assertThrows(NotDefinedException.class, () -> dictionary.getDefinitions("gos"));
    }
}
