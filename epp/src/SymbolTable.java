import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class SymbolTable {
    /**
     * Representa un ámbito (scope) individual
     */
    private static class Scope {
        private final Map<String, Symbol> symbols = new HashMap<>();
        private final int level; // profundidad del scope (0 = global)

        Scope(int level) {
            this.level = level;
        }

        boolean defineLocal(Symbol symbol) {
            String name = symbol.name();
            if (symbols.containsKey(name)) {
                return false;
            }
            symbols.put(name, symbol);
            return true;
        }

        Symbol resolveLocal(String name) {
            return symbols.get(name);
        }

        int getLevel() {
            return level;
        }

        Map<String, Symbol> getSymbols() {
            return symbols;
        }
    }

    private final Stack<Scope> _scopes = new Stack<>();
    private int _currentLevel = -1;

    /**
     * Constructor: inicializa con el scope global
     */
    public SymbolTable() {
        enterScope(); // scope global (level 0)
    }

    /**
     * Entra en un nuevo ámbito (scope)
     */
    public void enterScope() {
        _currentLevel++;
        _scopes.push(new Scope(_currentLevel));
    }

    /**
     * Sale del ámbito actual
     *
     * @throws IllegalStateException si se intenta salir del scope global
     */
    public void exitScope() {
        if (_scopes.size() <= 1) {
            throw new IllegalStateException("Cannot exit global scope");
        }
        _scopes.pop();
        _currentLevel--;
    }

    /**
     * Define un simbolo en el scope actual.
     * Devuelve True si se ha añadido correctamente.
     * Devuelve False si el simbolo ya existe en el scope actual.
     *
     * @param symbol
     * @return True -> éxito / False -> ya existía en scope actual
     */
    public boolean define(Symbol symbol) {
        if (_scopes.isEmpty()) {
            throw new IllegalStateException("No active scope");
        }
        return _scopes.peek().defineLocal(symbol);
    }

    /**
     * Busca un símbolo en todos los scopes, desde el más interno al más externo.
     *
     * @param name nombre del símbolo a buscar
     * @return el símbolo encontrado o null si no existe
     */
    public Symbol resolve(String name) {
        // Buscar desde el scope actual hacia afuera (de arriba hacia abajo en la pila)
        for (int i = _scopes.size() - 1; i >= 0; i--) {
            Symbol symbol = _scopes.get(i).resolveLocal(name);
            if (symbol != null) {
                return symbol;
            }
        }
        return null; // no encontrado en ningún scope
    }

    /**
     * Busca un símbolo SOLO en el scope actual (útil para detectar redeclaraciones)
     *
     * @param name nombre del símbolo
     * @return el símbolo si existe en el scope actual, null en caso contrario
     */
    public Symbol resolveLocal(String name) {
        if (_scopes.isEmpty()) {
            return null;
        }
        return _scopes.peek().resolveLocal(name);
    }

    /**
     * Verifica si un símbolo está definido en cualquier scope
     *
     * @param name nombre del símbolo
     * @return true si el símbolo está definido, false en caso contrario
     */
    public boolean isDefined(String name) {
        return resolve(name) != null;
    }

    public boolean isDefinedLocal(String name) {
        return resolveLocal(name) != null;
    }

    /**
     * Obtiene el nivel actual de anidamiento de scopes
     *
     * @return nivel actual (0 = global, 1+ = nested)
     */
    public int getCurrentLevel() {
        return _currentLevel;
    }

    /**
     * Retorna el número total de símbolos en TODOS los scopes
     *
     * @return cantidad total de símbolos
     */
    public int size() {
        return _scopes.stream()
                .mapToInt(scope -> scope.getSymbols().size())
                .sum();
    }

    /**
     * Retorna el número de scopes activos actualmente
     *
     * @return cantidad de scopes en la pila
     */
    public int getScopeCount() {
        return _scopes.size();
    }

    // Opcional, para debug: implementado con un LLM
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Symbol Table (").append(_scopes.size()).append(" scopes) ===\n");

        for (int i = _scopes.size() - 1; i >= 0; i--) {
            Scope scope = _scopes.get(i);
            sb.append("Scope level ").append(scope.getLevel())
                    .append(i == _scopes.size() - 1 ? " (current)" : "")
                    .append(":\n");

            List<Symbol> symbols = new ArrayList<>(scope.getSymbols().values());
            symbols.sort((a, b) -> Integer.compare(a.pos(), b.pos()));

            if (symbols.isEmpty()) {
                sb.append("  (empty)\n");
            } else {
                symbols.forEach(symbol -> sb.append("  ").append(symbol).append("\n"));
            }
        }

        return sb.toString();
    }
}
