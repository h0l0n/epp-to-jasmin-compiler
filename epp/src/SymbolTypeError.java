/**
 * Error cuando el tipo calculado o derivado para un símbolo no es correcto.
 */
public record SymbolTypeError(int line, int col, Symbol symbol) implements EppSemanticError {

    @Override
    public String message() {
        return "Type error for symbol '" + symbol.name() + "': inferred type " + symbol.type();
    }
}
