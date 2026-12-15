package dictionary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DictionaryImpl implements Dictionary {

    private final Map<String, List<String>> entries = new HashMap<>();

    @Override
    public void defineWord(String word, String definition) {
        // si la paraula no esta, es crea l'entrada amb llista buida
        entries.computeIfAbsent(word, w -> new ArrayList<>()).add(definition);
    }

    @Override
    public List<String> getDefinitions(String word) throws NotDefinedException {
        if (!entries.containsKey(word)) {
            throw new NotDefinedException("No incluida en diccionario");
        }
        return entries.get(word);
    }
}
