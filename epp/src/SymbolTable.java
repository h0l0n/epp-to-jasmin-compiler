import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SymbolTable {
    private final Map<String, Symbol> _symbols = new HashMap<>();

    /**
     * Define un simbolo dentro de la tabla de simbolos.
     * Devuelve True si se ha anadido correctamente.
     * Devuelve False si el simbolo ya existe.
     * 
     * @param symbol
     * @return True -> exito / False -> ya existia
     */
    public boolean define(Symbol symbol) {
        String name = symbol.name();
        if (_symbols.containsKey(name)) {
            return false;
        }
        _symbols.put(name, symbol);
        return true;
    }

    /**
     * Busca una simbolo ya declarado
     * 
     * @param name
     * @return el simbolo o null
     */
    public Symbol resolve(String name) {
        return _symbols.get(name); // null si no existe
    }

    public int size() {
        return _symbols.size();
    }

    // Opcional, para debug
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<Symbol> symbols = new ArrayList<>(this._symbols.values());
        symbols.sort((a, b) -> Integer.compare(a.pos(), b.pos()));

        symbols.forEach((symbol) -> sb.append(symbol).append("\n"));
        return sb.toString();
    }
}
